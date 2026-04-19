package module02_String;

public class Test11_String {

    // Update all even position with charcter a .

    public static void main(String[] args) {

        String str = "Physics Wallah skills";//is string me kuch bhi nhi kr skte
        String result ="";

         //lets iterate the string and update all even position with a
        for(int i=0;i<str.length();i++){

            if(i%2==0){
                result = result + 'a';
            }else{
                result = result + str.charAt(i);
            }

        }
        System.out.println(result);

    }
}