import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.awt.Font;

public class lab1 {
    public static void main(String[] args) {
        MatrixHandler handler = new MatrixHandler(2, 3);
        handler.generateMatrix();

        StringBuilder resultText = new StringBuilder();
        resultText.append("Розробник: Заблоцький М.С.\n");
        resultText.append("Варіант №7\n");
        resultText.append("-----------------------------------\n\n");
        
        resultText.append("Матриця A до обробки:\n");
        resultText.append(handler.getMatrixString());
        resultText.append("-----------------------------------\n\n");

        handler.transformMatrix();

        resultText.append("матриця A після перетворення:\n");
        resultText.append(handler.getMatrixString());
        resultText.append("\n");
        resultText.append("кількість «0»: ").append(handler.getCountZeros()).append("\n");
        resultText.append("кількість «1»: ").append(handler.getCountOnes()).append("\n");

        JFrame frame = new JFrame("Лабораторна робота №1");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 350);
        frame.setLocationRelativeTo(null);

        JTextArea textArea = new JTextArea(resultText.toString());
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane);

        frame.setVisible(true);
    }
}