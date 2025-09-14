// Cassidy Pena
// Project 3
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.time.Duration;

public class Main {
    public static void main(String[] args){

        // check condition
        if(args.length != 4){
            System.out.println("string\n");
            return;
        }

        int arraySize = Integer.parseInt(args[0]);              //array size
        String report = args[1];                                // filename for the reports file
        String unsortedFile = args[2];                          // filename to store the unsorted array
        String sortedFile = args[3];                            // filename to store the sorted array

        // first it generates a integer list of specified size
        ArrayList<Integer> randIntList = QuickSorter.generateRandomList(arraySize);

        /* BEFORE ANY SORTING BEGINS RECORD THE UNSORTED ARRAY INTO UNSORTED FILE */
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(unsortedFile))){
            for(Integer val : randIntList){
                writer.write(val.toString());
                writer.newLine();
            }
            // confirm that it has successfully been written to unsorted file
            System.out.println("The random list has been created and written to unsorted.txt\n");
        }catch(IOException e){
            // confirm that something has gone wrong
            System.out.println("An exception has been thrown --- " + e.getMessage());
        }


        /* SORT THE LIST USING THE DIFFERENT PIVOT STRATEGIES */
        // String Builder to build our report
        StringBuilder rep = new StringBuilder();
        rep.append("Array Size = ").append(arraySize).append("\n");

        // do all the pivot strategies and add times to String Builder
        for(QuickSorter.PivotStrategy strategy : QuickSorter.PivotStrategy.values()){
            // create a temp list for each strategy
            ArrayList<Integer> templist = new ArrayList<>(randIntList);
            // get the time and add it to the string builder
            Duration time = QuickSorter.timedQuickSort(templist, strategy);
            rep.append(strategy.name()).append(" : ").append(time.toString()).append("\n");
        }

        /* SORT THE ACTUAL LIST USING THE FIRST ELEMENT PIVOT STRATEGY AND WRITE TO SORTED FILE*/
        ArrayList<Integer> finalList = new ArrayList<>(randIntList);
        QuickSorter.timedQuickSort(finalList, QuickSorter.PivotStrategy.FIRST_ELEMENT);

        // copy the final list that is sorted we will need it later for the swap 10 % elements test
        ArrayList<Integer> swappedList = new ArrayList<>(finalList);

        // write the sorted list to the sorted file
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(sortedFile))){
            for(Integer val : finalList){
                writer.write(val.toString());
                writer.newLine();
            }
            // confirm that it has been written to the sorted file
            System.out.println("Written to sorted.txt\n");
        }catch(IOException e){
            // confirm that something has gone wrong
            System.out.println("An exception has been thrown --- " + e.getMessage());
        }

        /* GENERATE THE RANDOM ARRAY AND SORT THEN CALL QUICKSORT | TIME PERFORMANCE FOR ALREADY SORTED ARRAYS */
        // generate the random list
        ArrayList<Integer> sortedList = QuickSorter.generateRandomList(arraySize);
        // sort using java.util.Arrays.sort(int[])
        sortedList.sort(null);  // I used ArrayList not Arrays

        // Append the headers
        rep.append("\n---------------------------------------------\n").append("\nTime for already sorted array\n");
        rep.append("Array Size = ").append(arraySize).append("\n");
        // call quicksort now
        for(QuickSorter.PivotStrategy strategy : QuickSorter.PivotStrategy.values()){
            // create a temporary list for each strategy
            ArrayList<Integer> templist = new java.util.ArrayList<>(sortedList);
            // get the total duration time of each strategy
            Duration time = QuickSorter.timedQuickSort(templist, strategy);
            rep.append(strategy.name()).append(" : ").append(time.toString()).append("\n");
        }

        /* GENERATE THE ARRAY THEN SORT IT AND THEN RANDOMLY SWAP 10% OF ARRAY ELEMENTS */
        int numToSwap = arraySize / 10;                                     // num of elements to swap
        // swapped list contains an already sorted list from before
        QuickSorter.randomSwap(swappedList, numToSwap, arraySize);          // swap some indexes around

        // Append the headers
        rep.append("\n---------------------------------------------\n").append("\nTime for almost sorted array\n");
        rep.append("Array Size = ").append(arraySize).append("\n");

        // call quick sorter
        for(QuickSorter.PivotStrategy strategy : QuickSorter.PivotStrategy.values()){
            // create a temporary list for each strategy that is used
            ArrayList<Integer> templist = new java.util.ArrayList<>(swappedList);
            // get the time for each strat
            Duration time = QuickSorter.timedQuickSort(templist, strategy);
            rep.append(strategy.name()).append(" : ").append(time.toString()).append("\n");
        }

        //write the report file with all the findings
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(report))){
            writer.write(rep.toString());
            // confirm that report has been written to
            System.out.println("Written to report.txt\n");
        }catch(IOException e){
            // confirm that an exception has occurred
            System.out.println("An exception has been thrown --- " + e.getMessage());
        }
        
    }
}
