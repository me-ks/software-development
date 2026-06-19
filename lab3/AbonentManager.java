import java.util.Random;

public class AbonentManager {
    private Abonent[] abonents;

    public AbonentManager(int size) {
        abonents = new Abonent[size];
    }

    public void generateDefaultData() {
        String[] lastNames = {"Шевченко", "Коваленко", "Бойко", "Ткаченко", "Кравченко", "Петренко"};
        String[] addresses = {"вул. Хрещатик 10", "вул. Польова 5", "пр. Науки 12", "вул. Зелена 3", "вул. Квіткова 45", "вул. Миру 8"};
        Random random = new Random();

        for (int i = 0; i < abonents.length; i++) {
            abonents[i] = new Abonent(
                lastNames[random.nextInt(lastNames.length)],
                addresses[random.nextInt(addresses.length)],
                random.nextInt(300),
                random.nextInt(120)
            );
        }
    }

    public String getTableFormat(Abonent[] list) {
        if (list.length == 0 || list[0] == null) {
            return "Дані за заданим критерієм пошуку відсутні.\n";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-15s | %-20s | %-15s | %-15s\n", "Прізвище", "Адреса", "Внутрішні (хв)", "Міжнародні (хв)"));
        sb.append("--------------------------------------------------------------------------------------\n");
        for (Abonent a : list) {
            if (a != null) {
                sb.append(String.format("%-15s | %-20s | %-15s | %-15s\n", 
                    a.getLastName(), a.getAddress(), a.getInternalTime(), a.getInternationalTime()));
            }
        }
        return sb.toString();
    }

    public Abonent[] getAllAbonents() {
        return abonents;
    }

    public Abonent[] filterByInternalTime(int limitTime) {
        int count = 0;
        for (Abonent a : abonents) {
            if (a.getInternalTime() > limitTime) count++;
        }

        Abonent[] result = new Abonent[count];
        int index = 0;
        for (Abonent a : abonents) {
            if (a.getInternalTime() > limitTime) {
                result[index++] = a;
            }
        }
        return result;
    }

    public Abonent[] filterByInternationalInternational() {
        int count = 0;
        for (Abonent a : abonents) {
            if (a.getInternationalTime() > 0) count++;
        }

        Abonent[] result = new Abonent[count];
        int index = 0;
        for (Abonent a : abonents) {
            if (a.getInternationalTime() > 0) {
                result[index++] = a;
            }
        }
        return result;
    }
}