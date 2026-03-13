To test each algorithm, simply run the Runner.java
class, ensuring that the print statements on lines
59 & 34 of PrimalityAlgorithms are uncommented.
To test for the average time of each algorithm over 
multiple runs, endure lines 59 & 34 of 
PrimalityAlgorithms are commented out and run the 
ModifiedRunner.java class. You may change the value 
of the int variable "runs" to change how many times
the loop iterates, but I recommend you use values 
above at least 10,000. 

I altered the initial Runner.java class in the 
ModifiedRunner.java class because I was getting
inconsistent results in testing. The time to 
complete each algorithm varied fairly wildly 
between about 50 & 0. I tried running the 
Runner.java class outside of my IDE to see if
it was an inconsistency within Intellij, but
I found the same results. I then tried testing
if changing the order in which each algorithm
ran within the Runner changed the results. 
It initially seemed like it did, but further
testing was inconclusive as my results varied
so wildly. I decided to run the algorithms
several times in a loop so I could get an
average of how long each ran for. Running
both algorithms in a loop 10000 times resulted
in an average completion time of around 90
microseconds and 35 microseconds for 
algorithms 1 and 2 respectively, although
even this varied quite a bit! Running the loop
100,000 finally resulted in consistent results,
where Algorithm 1 took an average of 25 
microseconds and Algorithm 2 took an average
of 10 microseconds. Algorithm 2 is decisively 
the faster algorithm, so the Sieve of 
Eratosthenes really is very efficient.