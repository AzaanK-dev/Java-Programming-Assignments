// QUESTION 2: Euclidean algorithm

public class EuclideanAlgo {                 
    public static int gcd(int a, int b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }
    public static void main(String[] args) {
        int a = 45, b = 15; // a must greater than b (a>b)
        int res = gcd(a, b);
        System.out.println("GCD btw " + a + " and " + b + " is " + res);
    }
}