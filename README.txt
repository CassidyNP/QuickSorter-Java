// Cassidy Pena
// Project 3
// SE 3345.007

IDE: IntelliJ IDEA Community
    - In order to run this : More Actions > Configuration : Edit > Build and Run: Type commands here > Run

**If you are having any trouble in compiling feel free to email me at : cnp220002@utdallas.edu **

----------------SUMMARY----------------------
Looking at the different times for each pivot strategy we can see that MEDIAN_OF_THREE_RANDOM_ELEMENTS and
MEDIAN_OF_THREE_ELEMENTS come in close in time with the fastest time. In my opinion, I think that MEDIAN_OF_THREE_ELEMENTS
is the fastest pivot strategy because it gathers 3 elements from the list: the middle, first, and last elements. And then
finds the median of the 3 elements. I think this strategy really gives us a pivot that is mostly the median of all the elements.

In addition, looking at the different sorted arrays, MEDIAN_OF_THREE_ELEMENTS performed mostly the best as well across all
the reports. I think this is because the arrays were partially sorted and since we are getting 3 elements from the first, middle , and last
part of the array and having the pivot be the median of the 3 makes it easier to sort.

In conclusion, MEDIAN_OF_THREE_ELEMENTS is the fastest strategy in my opinion because of how the pivot is decided.


// #1 Report File
Array Size = 500
FIRST_ELEMENT : PT0.0027474S
RANDOM_ELEMENT : PT0.0008649S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0008494S
MEDIAN_OF_THREE_ELEMENTS : PT0.0004159S

---------------------------------------------

Time for already sorted array
FIRST_ELEMENT : PT0.0021413S
RANDOM_ELEMENT : PT0.0002347S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0002939S
MEDIAN_OF_THREE_ELEMENTS : PT0.0010216S

---------------------------------------------

Time for almost sorted array
FIRST_ELEMENT : PT0.0020284S
RANDOM_ELEMENT : PT0.0005399S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0007539S
MEDIAN_OF_THREE_ELEMENTS : PT0.0005117S

// #2 Report File
Array Size = 5000
FIRST_ELEMENT : PT0.0092452S
RANDOM_ELEMENT : PT0.01246S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0048459S
MEDIAN_OF_THREE_ELEMENTS : PT0.0050882S

---------------------------------------------

Time for already sorted array
Array Size = 5000
FIRST_ELEMENT : PT0.0731865S
RANDOM_ELEMENT : PT0.0023361S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0014757S
MEDIAN_OF_THREE_ELEMENTS : PT0.0253547S

---------------------------------------------

Time for almost sorted array
Array Size = 5000
FIRST_ELEMENT : PT0.0178707S
RANDOM_ELEMENT : PT0.0089403S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0110234S
MEDIAN_OF_THREE_ELEMENTS : PT0.0096265S

// #3 Report File
Array Size = 100
FIRST_ELEMENT : PT0.000847S
RANDOM_ELEMENT : PT0.0003693S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0003039S
MEDIAN_OF_THREE_ELEMENTS : PT0.0004411S

---------------------------------------------

Time for already sorted array
Array Size = 100
FIRST_ELEMENT : PT0.0001917S
RANDOM_ELEMENT : PT0.0000567S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0001196S
MEDIAN_OF_THREE_ELEMENTS : PT0.0000815S

---------------------------------------------

Time for almost sorted array
Array Size = 100
FIRST_ELEMENT : PT0.0000538S
RANDOM_ELEMENT : PT0.0000357S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0001125S
MEDIAN_OF_THREE_ELEMENTS : PT0.0001248S

// #4 Report File
Array Size = 10000
FIRST_ELEMENT : PT0.1300709S
RANDOM_ELEMENT : PT0.0207604S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0156437S
MEDIAN_OF_THREE_ELEMENTS : PT0.0042912S

---------------------------------------------

Time for already sorted array
Array Size = 10000
FIRST_ELEMENT : PT0.108569S
RANDOM_ELEMENT : PT0.0013586S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0016137S
MEDIAN_OF_THREE_ELEMENTS : PT0.0395458S

---------------------------------------------

Time for almost sorted array
Array Size = 10000
FIRST_ELEMENT : PT0.0298407S
RANDOM_ELEMENT : PT0.0525394S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0501575S
MEDIAN_OF_THREE_ELEMENTS : PT0.024384S

// #5 Report File
Array Size = 1000
FIRST_ELEMENT : PT0.005573S
RANDOM_ELEMENT : PT0.0016603S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.002691S
MEDIAN_OF_THREE_ELEMENTS : PT0.0006884S

---------------------------------------------

Time for already sorted array
Array Size = 1000
FIRST_ELEMENT : PT0.0094867S
RANDOM_ELEMENT : PT0.0004479S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0005979S
MEDIAN_OF_THREE_ELEMENTS : PT0.001957S

---------------------------------------------

Time for almost sorted array
Array Size = 1000
FIRST_ELEMENT : PT0.0022627S
RANDOM_ELEMENT : PT0.0031423S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0141357S
MEDIAN_OF_THREE_ELEMENTS : PT0.0164579S
