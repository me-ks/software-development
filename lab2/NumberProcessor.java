import java.util.Random;

public class NumberProcessor {
    private int count;
    private int sum = 0;
    private StringBuilder validNumbersStr = new StringBuilder();

    public NumberProcessor(int count) {
        this.count = count;
    }

    public void processNumbers() {
        Random random = new Random();
        for (int i = 0; i < count; i++) {
            int num = 100 + random.nextInt(900);
            String numStr = Integer.toString(num);
            
            if (hasNoEvenDigits(numStr)) {
                validNumbersStr.append(numStr).append(" ");
                sum += num;
            }
        }
    }

    private boolean hasNoEvenDigits(String numStr) {
        for (int i = 0; i < numStr.length(); i++) {
            char digit = numStr.charAt(i);
            int digitValue = Character.getNumericValue(digit);
            if (digitValue % 2 == 0) {
                return false;
            }
        }
        return true;
    }

    public String getValidNumbers() {
        return validNumbersStr.length() > 0 ? validNumbersStr.toString() : "Не знайдено";
    }

    public int getSum() {
        return sum;
    }
}