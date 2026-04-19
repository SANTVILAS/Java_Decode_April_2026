package module01_Array;

public class Test22_Find_Unique_Brute_Force {

    public static int findUnique(int arr[]){

        for(int i=0;i<arr.length;i++){
            int count =0;
            for(int j=0;j<arr.length;j++){
                if(i!=j && arr[i]==arr[j]){
                    count++;

                }

            }
            if(count==0){
                return arr[i];
            }

        }
  return -1;

    }


    public static void main(String[] args) {

        int arr[] = {2,3,4,2,3,4,5};
        int uniqueElement=findUnique(arr);
        System.out.println(uniqueElement);


    }
}
