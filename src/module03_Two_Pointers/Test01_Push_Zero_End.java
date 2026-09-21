package module03_Two_Pointers;


import java.util.Arrays;

/*Algorithm (Interview Style)
Initialize a pointer j = 0 to track the position where the next non-zero element should be placed.
Traverse the array from left to right using index i.
If the current element is non-zero:
Swap arr[i] with arr[j].
Increment j.
If the current element is zero, continue to the next element.
After the traversal, all non-zero elements are at the beginning of the array in their original order, and all zeros are shifted to the end.*/
public class Test01_Push_Zero_End {


    public static void pushZeroToTheEnd(int[] arr){

        int j=0;
        for(int i=0;i<arr.length;i++){

            //agr element zero nhi h, toh swap karo element and  j badhate chalo
            if(arr[i]!=0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
    }


    public static void main(String[] args) {


        int arr[] = { 3, 0, 2, 5, 0, 0, 3 };
        pushZeroToTheEnd(arr);

        System.out.println(Arrays.toString(arr));

    }
}
