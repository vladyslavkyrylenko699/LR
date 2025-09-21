public class LucasNumber {

    private int n;
    private long value;

    public LucasNumber(int n, long value) {
        this.n = n;
        this.value = value;
    }

    public int getN() {
        return n;
    }

    public long getValue() {
        return value;
    }

    public boolean isSquarePlusOne() {
        long candidate = this.value - 1;
        if (candidate < 0) {
            return false;
        }
        long root = (long) Math.sqrt(candidate);
        return (root * root) == candidate;
    }

    public static long calculateLucas(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Номер числа не може бути від'ємним.");
        }
        if (n == 0)
            return 2;
        if (n == 1)
            return 1;

        long prev = 2;
        long current = 1;
        for (int i = 2; i <= n; i++) {
            long next = prev + current;
            prev = current;
            current = next;
        }
        return current;
    }

    public static void main(String[] args) {
        int n;
        if (args.length > 0) {
            try {
                n = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: Некоректний аргумент. Введіть ціле число.");
                return;
            }
        } else {
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            System.out.print("Введіть кількість чисел Люка для обробки (N): ");
            try {
                n = scanner.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Помилка: Введіть ціле число.");
                return;
            }
        }

        if (n <= 0) {
            System.out.println("Кількість чисел повинна бути більше нуля.");
            return;
        }

        LucasNumber[] lucasNumbers = new LucasNumber[n];
        System.out.println("\n--- Обчислення чисел Люка та їх перевірка ---");

        for (int i = 0; i < n; i++) {
            long lucasValue = LucasNumber.calculateLucas(i);
            lucasNumbers[i] = new LucasNumber(i, lucasValue);
            System.out.printf("L(%d) = %d%n", i, lucasValue);
        }

        System.out.println("\n--- Результати перевірки (числа у формі w^2 + 1) ---");

        for (LucasNumber num : lucasNumbers) {
            if (num.isSquarePlusOne()) {
                long w = (long) Math.sqrt(num.getValue() - 1);
                System.out.printf("L(%d) = %d  ->  є ( %d^2 + 1)%n", num.getN(), num.getValue(), w);
            }
        }
    }
}