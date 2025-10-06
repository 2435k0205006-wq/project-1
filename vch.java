public class vch {
    public static void main(String[] args) {
        int n = 50; // количество вычислений
        long a = 0; // первое число
        long b = 1; // второе число

        for (int i = 1; i <= n; i++) {
            long sum = a + b;
            System.out.println(a + " + " + b + " = " + sum);

            // сдвигаем числа вперед
            a = b;
            b = sum;
        }
    }
}
