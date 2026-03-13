//Provided by Professor Fanning

public class Runner {
    public static void main(String[] args) {
        int x=1000;
            long startTime = System.currentTimeMillis();
            PrimalityAlgorithms.Method1(x);
            long endTime = System.currentTimeMillis();
            long duration = (endTime - startTime);
            System.out.println();
            System.out.print(duration);
            startTime = System.currentTimeMillis();
            PrimalityAlgorithms.Method2(x);
            endTime = System.currentTimeMillis();
            duration = (endTime - startTime);
            System.out.println();
            System.out.print(duration);

        }
    }
