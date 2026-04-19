package module01_Array;

public class Test04_Array_Student_Roll_No_Less_Than35 {
    public static void main(String[] args) {
        int student[] = {90,70,20,10,40,20,50,60,80,30};
        //Here I need to iterate the array and find the roll no which is less than 35 and print it.
        int n=student.length;
        for(int i=0;i<n;i++){
              if(student[i] <35){
                  System.out.println(i);
              }
        }
    }

}
