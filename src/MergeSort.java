public class MergeSort {


    void merge(int[] arr, int leftStart, int rightStart, int rightEnd) {
        int leftSize = rightStart - leftStart;
        int rightSize = rightEnd - rightStart;

        int[] leftPart = new int [leftSize];
        int[] rightPart = new int [rightSize];

        int[] vysledek = new int[leftSize + rightSize];



    }

        static void main(){
            int[] arr = {7, 2, 13, 1};

            merge(arr, 0, 1, 2);
            merge(arr, 2, 3, 4);
            merge(arr, 0, 2, 4);


        }
    }
