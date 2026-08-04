package module12_Recursion;

public class Test13_Merge_Sort_LeetCode {

    public static void mergeSort(int input[],int startIndex,int endIndex){

        //base case
        if(startIndex >= endIndex){
            return;
        }


        int mid = (startIndex + endIndex)/2;
        //mergeSort on first and second half
        
        mergeSort(input,startIndex,mid-1);
        mergeSort(input,mid+1,endIndex);


        merge(input,startIndex,endIndex);


        //Now merge two sorted array which you did 1000 times

        //create and array and sort and arrange in newlyt created array from part 1 and part 2


    }

    public static void merge(int input[], int startIndex,int endIndex){

         int mid = (startIndex + endIndex)/2;
         int ans[] = new int[endIndex - startIndex + 1];

         //without diagram yiu will abke to solve this question coding ninjas
        int i=startIndex;
         int j= mid+1;
         int k=0;


         while(i<mid && j<endIndex){
             if(input[i]<input[j]){
                    ans[k]= input[i];
                    i++;
                    k++;
             }else{
                 ans[k]= input[j];
                 j++;
                 k++;
             }
         }

         while(i<=mid){
             ans[k]= input[i];
             i++;
             k++;
         }
         while(j<=endIndex){
             ans[k]= input[j];
             j++;
             k++;
         }

         for(int index=0;index<ans.length;index++){
             input[startIndex+index]= ans[index];
         }
    }


    static void main() {
        int input[] = {9,2,7,4,5,3,1,8,10,6};
        mergeSort(input,0,input.length-1);
    }
}
