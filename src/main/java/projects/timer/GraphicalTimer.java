package projects.timer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GraphicalTimer {

    public static void main(String[] args) {
        // Запуск створення графічного інтерфейсу у правильному потоці (Event Dispatch Thread)
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    private static void createAndShowGUI() {
        // Налаштування головного вікна
        JFrame frame = new JFrame("Графічний Таймер");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 120);
        frame.setLayout(new BorderLayout(10, 10));

        frame.setAlwaysOnTop(true);

        // Встановіть бажаний час таймера в хвилинах
        int totalTimeSeconds = 19;
        totalTimeSeconds *= 60;
        long totalTimeMs = totalTimeSeconds * 1000L;

        // Налаштування індикатора прогресу (від 0 до 1000 для більш плавного оновлення)
        JProgressBar progressBar = new JProgressBar(0, 1000);
        progressBar.setValue(0);
        progressBar.setStringPainted(true); // Дозволяє писати текст на смузі
        progressBar.setFont(new Font("Arial", Font.BOLD, 24));
        progressBar.setString("0.00%");

        // Додаємо відступи навколо індикатора
        progressBar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        frame.add(progressBar, BorderLayout.CENTER);
        frame.setLocationRelativeTo(null); // Вікно по центру екрана
        frame.setVisible(true);

        long startTime = System.currentTimeMillis();

        // Використовуємо javax.swing.Timer для безпечного оновлення інтерфейсу
        Timer timer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                long elapsed = System.currentTimeMillis() - startTime;

                if (elapsed >= totalTimeMs) {
                    progressBar.setValue(1000);
                    progressBar.setString("100.00%");
                    ((Timer) e.getSource()).stop(); // Зупиняємо таймер
                    JOptionPane.showMessageDialog(frame, "Час вийшов!", "Готово", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    double percentage = ((double) elapsed / totalTimeMs) * 100;
                    // Множимо на 10, бо максимум шкали 1000 (для плавності)
                    progressBar.setValue((int) (percentage * 10)); 
                    progressBar.setString(String.format("%.2f%%", percentage));
                }
            }
        });
        
        timer.start();
    }
}