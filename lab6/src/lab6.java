import java.util.LinkedHashMap;
import java.util.Map;

public class lab6 {

    public static void main(String[] args) {
        Map<String, Map<String, Integer>> academicRecords = new LinkedHashMap<>();

        addRecord(academicRecords, "Іваненко Іван", 95, 88, 92);
        addRecord(academicRecords, "Петренко Олег", 75, 82, 79);
        addRecord(academicRecords, "Сидоренко Анна", 91, 94, 89);
        addRecord(academicRecords, "Коваленко Максим", 60, 70, 65);

        System.out.println("=== ЗВІТ УСПІШНОСТІ ===\n");

        academicRecords.forEach((student, grades) -> {
            double avg = grades.values().stream()
                    .mapToInt(Integer::intValue)
                    .average()
                    .orElse(0.0);

            System.out.println("Студент: " + student);
            grades.forEach((subject, score) -> System.out.println(" -> " + subject + ": " + score));
            System.out.printf("Середній бал: %.2f%n%n", avg);
        });

        System.out.println("--- Студенти з середнім балом < 90 ---");
        academicRecords.entrySet().stream()
                .filter(entry -> entry.getValue().values().stream().mapToInt(Integer::intValue).average().orElse(0.0) < 90)
                .forEach(entry -> {
                    double avg = entry.getValue().values().stream().mapToInt(Integer::intValue).average().orElse(0.0);
                    System.out.printf("%s: %.2f%n", entry.getKey(), avg);
                });
    }

    private static void addRecord(Map<String, Map<String, Integer>> records, String name, int math, int physics, int coding) {
        Map<String, Integer> grades = new LinkedHashMap<>();
        grades.put("Математика", math);
        grades.put("Фізика", physics);
        grades.put("Програмування", coding);
        records.put(name, grades);
    }
}