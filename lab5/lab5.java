import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import java.awt.Font;

public class lab5 {
    public static void main(String[] args) {
        Continent europe = new Continent("Євразія (Європа)", "Історія змін кордонів внаслідок воєн, угод та розпаду імперій.");
        
        europe.addDivision("Античність", new String[]{"Римська Імперія", "Греція", "Галлія"}, 500);
        europe.addDivision("Середньовіччя", new String[]{"Священна Римська Імперія", "Франкське Королівство", "Київська Русь"}, 600);
        europe.addDivision("Початок XX століття", new String[]{"Австро-Угорщина", "Німецька Імперія", "Османська Імперія", "Франція"}, 40);
        europe.addDivision("Сучасність", new String[]{"Україна", "Польща", "Німеччина", "Франція", "Італія"}, 35);

        StringBuilder output = new StringBuilder();
        output.append("Розробник: Петренко І.В.\n");
        output.append("Лабораторна робота №5. Варіант №7\n");
        output.append("--------------------------------------------------------------------------------\n\n");
        output.append("Материк: ").append(europe.getName()).append("\n");
        output.append("Загальна історія: ").append(europe.getHistoryOverview()).append("\n\n");
        output.append("Хронологія територіальних розподілів:\n");
        
        for (Continent.TerritorialDivision div : europe.getDivisions()) {
            output.append("• Період: ").append(div.getPeriodName())
                  .append(" (Існував: ").append(div.getYearsExisted()).append(" років)\n")
                  .append("  Держави: ").append(String.join(", ", div.getCountries())).append("\n\n");
        }
        output.append("--------------------------------------------------------------------------------\n");

        String searchCountry = JOptionPane.showInputDialog(null, "Введіть назву держави для пошуку в історії розподілів:", "Пошук інформації", JOptionPane.QUESTION_MESSAGE);
        
        if (searchCountry != null && !searchCountry.trim().isEmpty()) {
            searchCountry = searchCountry.trim();
            output.append("Результати пошуку для держави \"").append(searchCountry).append("\":\n");
            boolean found = false;

            for (Continent.TerritorialDivision div : europe.getDivisions()) {
                if (div.containsCountry(searchCountry)) {
                    output.append("-> Знайдено у періоді: ").append(div.getPeriodName())
                          .append(" (Термін існування розподілу: ").append(div.getYearsExisted()).append(" років)\n");
                    found = true;
                }
            }
            if (!found) {
                output.append("-> Дану державу не знайдено в жодному з відомих історичних розподілів.\n");
            }
        } else {
            output.append("Пошук скасовано або введено порожній рядок.\n");
        }

        JFrame frame = new JFrame("Лабораторна робота №5");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(650, 500);
        frame.setLocationRelativeTo(null);

        JTextArea textArea = new JTextArea(output.toString());
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane);

        frame.setVisible(true);
    }
}