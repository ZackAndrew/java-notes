package projects.enigma;

public class EnigmaSolver {
    public static void main(String[] args) {
        String cipherText = "HENYRBMDOGILPABNP";
        System.out.println("Починаємо перебір позицій для тексту: " + cipherText);

        // Перебір усіх 17 576 комбінацій (від AAA до ZZZ)
        for (char r1 = 'A'; r1 <= 'Z'; r1++) {
            for (char r2 = 'A'; r2 <= 'Z'; r2++) {
                for (char r3 = 'A'; r3 <= 'Z'; r3++) {

                    // Використовуємо класи з попередньої реалізації Енігми
                    EnigmaCipher.Rotor rotor1 = new EnigmaCipher.Rotor(EnigmaCipher.ROTOR_I, 'Q', r1);
                    EnigmaCipher.Rotor rotor2 = new EnigmaCipher.Rotor(EnigmaCipher.ROTOR_II, 'E', r2);
                    EnigmaCipher.Rotor rotor3 = new EnigmaCipher.Rotor(EnigmaCipher.ROTOR_III, 'V', r3);
                    EnigmaCipher.Reflector reflector = new EnigmaCipher.Reflector(EnigmaCipher.REFLECTOR_B);

                    EnigmaCipher enigma = new EnigmaCipher(rotor1, rotor2, rotor3, reflector);
                    String decrypted = enigma.decrypt(cipherText);

                    // Фільтруємо та виводимо на екран лише ті варіанти, які схожі на слова
                    if (looksLikeText(decrypted)) {
                        System.out.println("Ключ [" + r1 + r2 + r3 + "] -> " + decrypted);
                    }
                }
            }
        }
        System.out.println("Перебір завершено.");
    }

    // Базовий фільтр: відсіюємо результати з аномально низькою кількістю голосних літер
    private static boolean looksLikeText(String text) {
        int vowelCount = 0;
        for (char c : text.toCharArray()) {
            if (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U' || c == 'Y') {
                vowelCount++;
            }
        }
        // Для 17 символів очікуємо щонайменше 4 голосні літери (близько 23% тексту)
        return vowelCount >= 4;
    }
}