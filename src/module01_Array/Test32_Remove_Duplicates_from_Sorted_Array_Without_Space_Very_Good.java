package module01_Array;

public class Test32_Remove_Duplicates_from_Sorted_Array_Without_Space_Very_Good {
//Reader (i) scans every element, Writer (j) keeps only unique elements at the beginning of the array.


    static void main() {

        int[] arr = {1, 1, 2, 2, 3, 4, 4};
        int j = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[j]) {
                j++;
                arr[j] = arr[i];
            }
        }

    }
}


/*
Dry Run Table
i	arr[i]	j	arr[j]	Action	Array (first valid part)
1	1	0	1	Duplicate → Skip	1
        2	2	0	1	New → j++, write 2	1 2
        3	2	1	2	Duplicate → Skip	1 2
        4	3	1	2	New → j++, write 3	1 2 3
        5	4	2	3	New → j++, write 4	1 2 3 4
        6	4	3	4	Duplicate → Skip	1 2 3 4*/
