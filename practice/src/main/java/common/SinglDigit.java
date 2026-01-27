package common;

public class SinglDigit {

    public static void main(String[] args) {
        int n = 4;
        System.out.println(singleDigit(n));
    }

    static int singleDigit(int n) {

        if (n == 0)
            return 0;

        if(n % 9 == 0)
            return 9;

        return (n % 9);
    }
}
