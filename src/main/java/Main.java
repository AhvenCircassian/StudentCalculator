public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println("Задание 5: Калькулятор");
        System.out.println("10 + 5 = " + calculator.add(10, 5));
        System.out.println("10 - 5 = " + calculator.subtract(10, 5));
        System.out.println("10 * 5 = " + calculator.multiply(10, 5));
        System.out.println("10 / 5 = " + calculator.divide(10, 5));

        System.out.println("10 % 3 = " + (10 % 3));

        try {
            System.out.println("10 / 0 = " + calculator.divide(10, 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}