
/**
 * MySorts class that implements Insert Sort, Select Sort, Quick Sort, and Merge Sort used in CSCI251ProjOne.java    
 *
 * @author Taylor Davis
 * @version June 7, 2023
 */
public class MySorts
{
   // Pre-condition: An array is passed through method paramter
   // Post-condition: Array 'arr' is sorted in ascending order using insertion sort
   public static void insertSort(int [] arr){
       for(int i = 1; i < arr.length; i++){
           int current = i;
           
           // The value needs to insert to right position
           int value = arr[i];
           
           // Insert value into sorted part stopping once in correct position
           while(current > 0 && value < arr[current-1]){
               // Copy the front element back
               arr[current] = arr[current-1];
               current--;
           }
           // Current position is the position value shall be placed
           arr[current] = value;
       }
    }
   
   // Pre-condition: An array is passed through method paramter
   // Post-condition: Array 'arr' is sorted in ascending order using selection sort
   public static void selectSort(int [] arr){
       int indexSmallest;
       
       // Repeatedly selects the proper next value to move from unsorted part of array to sorted part
       for(int i = 0; i < arr.length - 1; i++){
           // Find index of smallest remaining element
           indexSmallest = i;
           
           for(int j = i + 1; j < arr.length; j++){
               if(arr[j] < arr[indexSmallest]){
                   indexSmallest = j;
               }
           }
           
           // Swap arr[i] and arr[indexSmallest]
           int temp = arr[i]; // Temporary variable for swap
           arr[i] = arr[indexSmallest];
           arr[indexSmallest] = temp;
        }
   }
   
   // Pre-condition: An array is passed through method paramter with begin and end indexes
   // Post-condition: Returns int value of pivot point for quick sort
   public static int pivot(int [] arr, int begin, int end){
       // Initialize low and high index
       int l = begin, h = end;
       
       // Pivot is at the middle position of begin, end
       int pivot = arr[(begin + end)/2];
       boolean done = false;
       
       while(!done){
           // Increment low index while arr[l] < pivot
           // After loop end, l is the index of first element that is >= pivot
           while(arr[l] < pivot){
               l++;
           }
           
           // Decrement high index while pivot < arr[h]
           // After loop end, h is the index of first element from back that is <= pivot
           while(pivot < arr[h]){
               h--;
           }
           
           // If zero or one elements remain, then all numbers partitioned
           if(l >= h){
               done = true; // finished
           }
           else{
               // Swap arr[l] and arr[h]
               int temp = arr[l];
               arr[l] = arr[h];
               arr[h] = temp;
               
               // Update low index and high index and continue
               l++;
               h--;
           }
       }
       return h;
   }
   
   // Pre-condition: An array is passed through method paramter
   // Post-condition: Recursively sorts the portion of given array 'arr' from begin to end
   public static void quickSortRecursive(int [] arr, int begin, int end){
       // Base case: if partition size is 1 or zero elements, then partition is sorted
       if(begin >= end){
           return;
       }
       
       // Partition array, j value is index of the low partition's last element
       int j = pivot(arr, begin, end);
       
       // Rescursively sort low partition (begin to end) and high partition (being + 1 to end)
       quickSortRecursive(arr, begin, j);
       quickSortRecursive(arr, j + 1, end);
       
   }
   
   // Pre-condition: An array is passed through method paramter
   // Post-condition: Recursively sorts the array 'arr' from begin to end
   public static void quickSort(int [] arr){
       quickSortRecursive(arr, 0, arr.length-1);
   }
   
   // Pre-condition: A array is passed through method paramters with given start/middle/end int values
   // Post-condition: Merge two sorted portions of given array 'arr' from start to middle and from middle +1 to end into
   // one sorted portion from start to end
   public static void merge(int [] arr, int start, int middle, int end){
       // Dynamically allocates temporary array for merged numbers with size of merged partition
       int mergeArr[] = new int[end - start +1];
       
       // Position to insert merged number
       int mergePos = 0;
       
       // Position of elements in left partition
       int leftPos = start;
       
       // Position of elements in right partition
       int rightPos = middle +1;
       
       // Add smallest element from left or right partition to merged numbers
       while(leftPos <= middle && rightPos <= end){
           if(arr[leftPos] <= arr[rightPos])
               mergeArr[mergePos++] = arr[leftPos++];
           else
               mergeArr[mergePos++] = arr[rightPos++];
       }
       
       // If left position is not empty, add remaining elements to merged numbers
       while(leftPos <= middle)
           mergeArr[mergePos++] = arr[leftPos++];
       
       // If right partition is not empty, add remaining elements to merged numbers
       while(rightPos <= end)
           mergeArr[mergePos++] = arr[rightPos++];
       
       // Copy merge number back to arr
       for(mergePos = 0; mergePos < mergeArr.length; mergePos++)
           arr[start + mergePos] = mergeArr[mergePos];
       
   }
   
   // Pre-condition: An array is passed through method paramters with given begin/end int values
   // Post-condition: Recursively sorts the portion of given array 'arr' from begin to end
   public static void mergeSortRecursive(int [] arr, int begin, int end){
       // Single element portion is sorted
       if(begin >= end){
           return;
       }
       
       // Find midpoint in partition
       int j = (begin + end)/2;
       
       // Recursively sort left and right partition
       mergeSortRecursive(arr, begin, j);
       mergeSortRecursive(arr, j + 1, end);
       
       // Merge left and right partition in sorted order
       merge(arr, begin, j, end);
   }
   
   // Pre-condition: An array is passed through method paramter
   // Post-condition: Recursively sorts the portion of given array 'arr' from begin to end
   public static void mergeSort(int [] arr){
       mergeSortRecursive(arr, 0, arr.length-1);
   }
}
