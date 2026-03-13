//Eamon Murphy

import java.util.ArrayList;
public class PrimalityAlgorithms
{
    public static void Method1(int n)
    {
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
        System.out.print(primes);
    }
    public static void Method2(int n)
    {
        System.out.print(n);
    }
}
