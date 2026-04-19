package module01_Array;

public class Test19_Intersection_Of_Two_Array_Brute_Force {

    public static int[] intersection_Brute_Force(int nums1[], int nums2[]) {
        //ek array banate h ans usme intersection store karte h

        int ans[] = new int[Math.min(nums1.length, nums2.length)];
        int k = 0;


      if(nums1.length>=nums2.length) {
          for (int i = 0; i < nums1.length; i++) {
              for (int j = 0; j < nums2.length; j++) {
                  if (nums1[i] == nums2[j]) {
                      ans[k++] = nums1[i];
                      nums2[j] = Integer.MIN_VALUE; // Mark as visited
                      break;
                  }

              }
          }
      }
          else{
            for (int i = 0; i < nums2.length; i++) {
                for (int j = 0; j < nums1.length; j++) {
                    if (nums2[i] == nums1[j]) {
                        ans[k++] = nums2[i];
                        nums1[j] = Integer.MIN_VALUE; // Mark as visited
                        break;
                    }

                }
          }
      }
        return ans;
    }





    public static void main(String[] args) {
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};

        int[] result = intersection_Brute_Force(nums1, nums2);

        // Print the result
        System.out.print("Intersection: ");
        for (int num : result) {
            System.out.print(num + " ");
        }

    }
}
