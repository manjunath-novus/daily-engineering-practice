
public class SumOfDigits {

    public static int calculateSum(int number) {
        number = Math.abs(number);
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;
            sum += digit;
            number /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println(calculateSum(1234));
        System.out.println(calculateSum(567));
        System.out.println(calculateSum(0));
    }
}
