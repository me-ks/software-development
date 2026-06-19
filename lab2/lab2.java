import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.awt.Font;

public class lab2 {
    public static void main(String[] args) {
        NumberProcessor processor = new NumberProcessor(100);
        processor.processNumbers();

        StringBuilder resultText = new StringBuilder();
        resultText.append("Розробник: Заблоцький М.С.\n");
        resultText.append("Лабораторна робота №2. Варіант №7\n");
        resultText.append("-----------------------------------\n\n");
        
        resultText.append("Знайдені тризначні числа без парних цифр:\n");
        resultText.append(processor.getValidNumbers()).append("\n\n");
        resultText.append("-----------------------------------\n");
        resultText.append("Сума цих чисел: ").append(processor.getSum()).append("\n");

        JFrame frame = new JFrame("Лабораторна робота №2");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 350);
        frame.setLocationRelativeTo(null);

        JTextArea textArea = new JTextArea(resultText.toString());
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane);

        frame.setVisible(true);
    }
}