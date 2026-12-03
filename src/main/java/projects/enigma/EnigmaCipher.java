package projects.enigma;

public class EnigmaCipher {

    // Внутрішній клас для моделювання ротора
    static class Rotor {
        private String wiring;
        private char notch;
        private int position;

        public Rotor(String wiring, char notch, char startPosition) {
            this.wiring = wiring;
            this.notch = notch;
            this.position = startPosition - 'A';
        }

        public boolean step() {
            boolean turnover = (position == notch - 'A');
            position = (position + 1) % 26;
            return turnover;
        }

        public int forward(int input) {
            int shiftInput = (input + position) % 26;
            char transformedChar = wiring.charAt(shiftInput);
            return (transformedChar - 'A' - position + 26) % 26;
        }

        public int backward(int input) {
            int shiftInput = (input + position) % 26;
            char targetChar = (char) ('A' + shiftInput);
            int index = wiring.indexOf(targetChar);
            return (index - position + 26) % 26;
        }

        public boolean isAtNotch() {
            return position == notch - 'A';
        }
    }

    // Внутрішній клас для рефлектора
    static class Reflector {
        private String wiring;

        public Reflector(String wiring) {
            this.wiring = wiring;
        }

        public int reflect(int input) {
            return wiring.charAt(input) - 'A';
        }
    }

    // Стандартні конфігурації роторів та рефлекторів Enigma I / M3
    public static final String ROTOR_I   = "EKMFLGDQVZNTOWYHXUSPAIBRCJ"; // Notch = Q
    public static final String ROTOR_II  = "AJDKSIRUXBLHWTMCQGZNPYFVOE"; // Notch = E
    public static final String ROTOR_III = "BDFHJLCPRTXVZNYEIWGAKMUSQO"; // Notch = V
    public static final String REFLECTOR_B = "YRUHQSLDPXNGOKMIEBFZCWVJAT";

    private Rotor leftRotor;
    private Rotor middleRotor;
    private Rotor rightRotor;
    private Reflector reflector;

    public EnigmaCipher(Rotor left, Rotor middle, Rotor right, Reflector reflector) {
        this.leftRotor = left;
        this.middleRotor = middle;
        this.rightRotor = right;
        this.reflector = reflector;
    }

    // Механізм обертання роторів (з урахуванням подвійного кроку / double stepping)
    private void rotate() {
        if (middleRotor.isAtNotch()) {
            middleRotor.step();
            leftRotor.step();
        } else if (rightRotor.isAtNotch()) {
            middleRotor.step();
        }
        rightRotor.step();
    }

    // Обробка одного символу
    public char processChar(char c) {
        if (c < 'A' || c > 'Z') {
            return c; // Ігноруємо пробіли та інші символи
        }

        rotate();

        int signal = c - 'A';

        // Прямий хід через ротори (справа наліво)
        signal = rightRotor.forward(signal);
        signal = middleRotor.forward(signal);
        signal = leftRotor.forward(signal);

        // Відбиття від рефлектора
        signal = reflector.reflect(signal);

        // Зворотний хід через ротори (зліва направо)
        signal = leftRotor.backward(signal);
        signal = middleRotor.backward(signal);
        signal = rightRotor.backward(signal);

        return (char) ('A' + signal);
    }

    // Розшифрування/Шифрування всього рядка
    public String decrypt(String text) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toUpperCase().toCharArray()) {
            result.append(processChar(c));
        }
        return result.toString();
    }

    public static void main(String[] args) {
        // Конфігурація: Ротори I, II, III та Рефлектор B
        // Початкові позиції роторів: 'A', 'A', 'A'
        Rotor r1 = new Rotor(ROTOR_I, 'Q', 'A');
        Rotor r2 = new Rotor(ROTOR_II, 'E', 'A');
        Rotor r3 = new Rotor(ROTOR_III, 'V', 'A');
        Reflector ref = new Reflector(REFLECTOR_B);

        EnigmaCipher enigma = new EnigmaCipher(r1, r2, r3, ref);

        // Приклад зашифрованого повідомлення
        String cipherText = "FTZMG";

        String decryptedText = enigma.decrypt(cipherText);
        System.out.println("Зашифрований текст: " + cipherText);
        System.out.println("Розшифрований текст: " + decryptedText);
    }
}