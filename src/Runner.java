//Base class provided by Professor Fanning
public class Runner
{
    public static void main(String[] args)
    {
        int x=1000;
        long startTime = System.currentTimeMillis();
        PrimalityAlgorithms.Method1(x);
        long endTime = System.currentTimeMillis();
        long duration = (endTime - startTime);
        System.out.println("Time in milliseconds to completion of algorithm 2: " +duration);

        startTime = System.currentTimeMillis();
        PrimalityAlgorithms.Method2(x);
        endTime = System.currentTimeMillis();
        duration = (endTime - startTime);
        System.out.println("Time in milliseconds to completion of algorithm 1: " + duration);

    }
}
