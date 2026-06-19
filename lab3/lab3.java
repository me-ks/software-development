import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import java.awt.Font;

public class lab3 {
    public static void main(String[] args) {
        AbonentManager manager = new AbonentManager(6);
        manager.generateDefaultData();

        StringBuilder output = new StringBuilder();
        output.append("Розробник: Заблоцький М.С.\n");
        output.append("Лабораторна робота №3. Варіант №7\n");
        output.append("--------------------------------------------------------------------------------------\n\n");
        
        output.append("Початковий список абонентів:\n");
        output.append(manager.getTableFormat(manager.getAllAbonents())).append("\n");

        int limitTime = -1;
        while (limitTime < 0) {
            String input = JOptionPane.showInputDialog(null, "Введіть ліміт часу для внутрішніх переговорів (хв):", "Запит пошуку", JOptionPane.QUESTION_MESSAGE);
            if (input == null) {
                System.exit(0);
            }
            try {
                limitTime = Integer.parseInt(input);
                if (limitTime < 0) {
                    throw new IllegalArgumentException("Значення повинно бути додатним числом.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Помилка введення: Необхідно ввести ціле число!", "Помилка типу даних", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(null, "Помилка діапазону: " + e.getMessage(), "Помилка значення", JOptionPane.ERROR_MESSAGE);
            }
        }

        output.append("Результат пошуку 1 (Внутрішні переговори > ").append(limitTime).append(" хв):\n");
        Abonent[] filteredInternal = manager.filterByInternalTime(limitTime);
        output.append(manager.getTableFormat(filteredInternal)).append("\n");

        output.append("Результат пошуку 2 (Користувалися міжнародним зв'язком):\n");
        Abonent[] filteredInternational = manager.filterByInternationalInternational();
        output.append(manager.getTableFormat(filteredInternational));

        JFrame frame = new JFrame("Лабораторна робота №3");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(750, 550);
        frame.setLocationRelativeTo(null);

        JTextArea textArea = new JTextArea(output.toString());
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane);

        frame.setVisible(true);
    }
}