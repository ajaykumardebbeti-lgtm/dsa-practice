//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

public class PrimeNumbers {
    public PrimeNumbers() {
    }

    public static boolean isPrime(int var0) {
        if (var0 < 2) {
            return false;
        } else if (var0 == 2) {
            return true;
        } else if (var0 % 2 == 0) {
            return false;
        } else {
            for(int var1 = 3; (double)var1 <= Math.sqrt((double)var0); var1 += 2) {
                if (var0 % var1 == 0) {
                    return false;
                }
            }

            return true;
        }
    }

    public static void printPrimesUpTo(int var0) {
        System.out.println("Prime numbers up to " + var0 + ":");

        for(int var1 = 2; var1 <= var0; ++var1) {
            if (isPrime(var1)) {
                System.out.print(var1 + " ");
            }
        }

        System.out.println();
    }

    public static int countPrimes(int var0) {
        int var1 = 0;

        for(int var2 = 2; var2 <= var0; ++var2) {
            if (isPrime(var2)) {
                ++var1;
            }
        }

        return var1;
    }

    public static void main(String[] var0) {
        System.out.println("=== Prime Number Checker ===");
        int[] var1 = new int[]{2, 15, 17, 20, 23, 29};

        for(int var5 : var1) {
            System.out.println(var5 + " is prime: " + isPrime(var5));
        }

        System.out.println("\n=== List of Primes ===");
        printPrimesUpTo(50);
        System.out.println("\n=== Prime Count ===");
        System.out.println("Total primes up to 100: " + countPrimes(100));
    }
}
