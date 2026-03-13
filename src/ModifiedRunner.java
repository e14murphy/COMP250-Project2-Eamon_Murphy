//Base class provided by Professor Fanning, edited to find averages by Eamon Murphy

public class ModifiedRunner
{
    public static void main(String[] args)
    {
        //Change this value to change how many times the loop runs
        int runs = 100000;

        long Av1 = 0, Av2 = 0;
        for(int i = 0; i < runs; i++)
        {
            int x=1000;
            long startTime = System.currentTimeMillis();
            PrimalityAlgorithms.Method1(x);
            long endTime = System.currentTimeMillis();
            long duration = (endTime - startTime);
            Av1 += duration;
            startTime = System.currentTimeMillis();
            PrimalityAlgorithms.Method2(x);
            endTime = System.currentTimeMillis();
            duration = (endTime - startTime);
            Av2 += duration;
        }
        System.out.println("Average Time to complete of Alg1 in microseconds: " + (Av1*1000/runs)
        + " Average Time to complete of Alg2 in microseconds: " + (Av2*1000/runs));
    }
}
