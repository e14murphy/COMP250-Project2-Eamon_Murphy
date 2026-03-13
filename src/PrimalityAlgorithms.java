//Eamon Murphy

import java.util.ArrayList;
public class PrimalityAlgorithms
{
    public static void Method1(int n)
    {
        //Algorithm for finding primes I came up with, though someone has probably
        //already thought of this.
        //Average speed is 0.025 microseconds per value.
        boolean isPrime;
        ArrayList<Integer> primes = new ArrayList<>();
        primes.add(2);
        for(int number = 3; number <= n; number+=2)
        {
            isPrime = true;
            for(int factor : primes)
            {
                if (number % factor == 0)
                {
                    isPrime = false;
                    break;
                }
                else if (factor > (int) Math.sqrt(number))
                {
                    break;
                }
            }
            if(isPrime)
            {
                primes.add(number);
            }
        }
        //Comment out this print line when running the ModifiedRunner
        //System.out.println("\n" + primes);
    }
    public static void Method2(int n)
    {
        //Algorithm based on the Sieve of Eratosthenes, as described by
        //https://math.libretexts.org/Courses/Coalinga_College/Math_for_Educators_(MATH_010A_and_010B_CID120)/04%3A_Number_Theory/4.03%3A_The_Sieve_of_Eratosthenes
        //Average speed is 0.01 microseconds per value.
        ArrayList<Integer> primes = new ArrayList<>();
        int[] numbers = new int[n-1];
        for (int i = 2; i <= n; i++)
        {
            numbers[i-2] = i;
        }

        for (int number : numbers)
        {
            if (number != 0)
            {
                for (int multiple = 2; multiple*number <= n; multiple++)
                {
                    numbers[multiple*number - 2] = 0;
                }
                primes.add(number);
            }
        }
        //Comment out this print line when running the ModifiedRunner
        //System.out.println("\n" + primes);
    }
}
