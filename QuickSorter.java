// Cassidy Pena
// Project 3
// QUICKSORT

import java.time.Duration;
import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Random;

// it should only contain static members and should never be instantiated as an object
public class QuickSorter {

    // PivotStrategy enumeration should be exactly bundled with QuickSorter | should be publicly accessible
    public enum PivotStrategy{
        FIRST_ELEMENT,                                  // first element as pivot
        RANDOM_ELEMENT,                                 // randomly choosing the pivot element
        MEDIAN_OF_THREE_RANDOM_ELEMENTS,                // choosing the median of 3 randomly chosen elements as the pivot
        MEDIAN_OF_THREE_ELEMENTS                        // Median of first, center and last element (book method)
    }

    // generated and returns a new integer array-based list with the given size that consists of random & unsorted values
    public static ArrayList<Integer> generateRandomList(int size){
        // should throw exception because the size should be non-negative
        if(size < 0){
            throw new IllegalArgumentException("please enter an appropriate size (non-negative)...\n");
        }

        // should use java.util.Random to generate integral values uniformly across the entire range of int data type
        Random rand = new Random();
        ArrayList<Integer> randList = new ArrayList<Integer>(size);

        // fill the list with random integers
        for(int i = 0; i < size; i++){
            randList.add(rand.nextInt());
        }

        // returned list should be non-null
        return randList;
    }


    // should accept an array-based list, sort iy in-place using the QuickSort algorithm with the different
    // pivot selection strategy, and return the time in nanoseconds that it tool to sort the list.
    public static <T extends Comparable<T>>Duration timedQuickSort(ArrayList<T> list, PivotStrategy strategy){
        // the method should immediately throw a NullPointerException with an appropriate message if either argument is null
        if(list == null || strategy == null){
            throw new NullPointerException("either the list or strategy is null\n.");
        }

        // time the strategy
        long start = System.nanoTime();
        quickSort(list,0, list.size() -1 , strategy);
        long end = System.nanoTime();

        // find the total time the strategy took
        long totalTime = end - start;

        // returns an instance of java.time.Duration
        return Duration.ofNanos(totalTime);

    }

    // should not make a copy of the list but rather sort the original list itself
    private static <T extends Comparable<T>> void quickSort(ArrayList<T> list, int first, int last, PivotStrategy strat){
        // Quick sort function from lecture 20 slides
        // sorts the items in an array in ascending order
        if(first < last){
            // create the partition
            int pivotIndex = partition(list, first, last, strat);
            // sort regions s1 and s2
            quickSort(list, first, pivotIndex-1, strat);
            quickSort(list, pivotIndex+1, last, strat);

        }
    }


    private static <T extends Comparable<T>> int partition(ArrayList<T> list, int first, int last, PivotStrategy strategy){
        // using partition function from presentation slides : 36-37

        chooseStrategy(list, first, last, strategy);            // place pivot in theArray[first]
        T pivot = list.get(first);                              // copy pivot
        // initially, everything but pivot is unknown
        int lastS1 = first;                                     // index of last item in S1
        int firstUnknown = first + 1;                           // index of 1st item in unknown

        //move one item at a time until unknown region is empty
        while(firstUnknown <= last){
            if(list.get(firstUnknown).compareTo(pivot) < 0){    // will return -1 if element is less than pivot
                lastS1++;
                swap(list, firstUnknown, lastS1);
            } // else belongs to s2
            firstUnknown++;
        }

        // place pivot in proper position and mark its location
        swap(list, first, lastS1);
        // pivot index = lastS1
        return lastS1;
    }

    private static <T extends Comparable<T>> void chooseStrategy(ArrayList<T> list, int first, int last, PivotStrategy strategy){
        Random rand = new Random();
        // switch case to see what strategy to do
        switch(strategy){
            case FIRST_ELEMENT:                                             // first element as pivot
                break;                                                      // already at first
            case RANDOM_ELEMENT:                                            // randomly choosing the pivot element
                int randomElmt = first + rand.nextInt(last - first + 1);
                swap(list, first, randomElmt);                              // swap random element as first
                break;
            case MEDIAN_OF_THREE_ELEMENTS:                                  // median of first, center, and last element (book method)
                int mid = (first + last) / 2;                               // from book
                int median = medianOfTree(list, first, mid, last);          // find the median of the 3 elements
                swap(list,first, median);                                   // swap median to first
                break;
            case MEDIAN_OF_THREE_RANDOM_ELEMENTS:                           //  choosing the median of 3 randomly chosen elements as the pivot
                // choose 3 random elements from the list
                int one = first + rand.nextInt(last - first + 1);
                int two = first + rand.nextInt(last - first + 1);
                int tree = first + rand.nextInt(last - first + 1);
                int middle = medianOfTree(list, one, two, tree);            // find the median between the 3
                swap(list, first, middle);                                  // swap median to first position
                break;
        }
    }

    // finding the median between 3 elements function
    private static <T extends Comparable<T>> int medianOfTree(ArrayList<T> list, int a, int b, int c) {
        // get the actual values
        T aVal = list.get(a);
        T bVal = list.get(b);
        T cVal = list.get(c);

        if(aVal.compareTo(bVal) < 0){               // aVal is less than bVal
            if(bVal.compareTo(cVal) < 0){           // a b c   <- order which means b is the median
                return b;
            }else if(aVal.compareTo(cVal) < 0){     // a c b
                return c;
            }else{
                return a;                           // c a b
            }
        }else{                                      // aVal is greater than bVal
            if(aVal.compareTo(cVal) < 0){           // b a c
                return a;
            }else if(bVal.compareTo(cVal) < 0){     // b c a
                return c;                           // c is median
            }else{                                  // c b a
                return b;                           // b is median
            }
        }
    }

    // function to swap 10% of elements in an already sorted list
    public static <T extends Comparable<T>> void randomSwap(ArrayList<T> list, int numToSwap, int arrayLength){
        Random rand = new Random();                 // in order to get random indexes
        for(int i = 0; i < numToSwap; i++){
            // get the random indexes
            int idx1 = rand.nextInt(arrayLength);
            int idx2 = rand.nextInt(arrayLength);

            // swap the elements
            swap(list, idx1, idx2);
        }

    }

    // need a swap function for a bunch of other functions
    private static <T> void swap(ArrayList<T> list, int i, int j){
        T temp = list.get(j);
        list.set(i, list.get(j));
        list.set(j, temp);
    }


}


