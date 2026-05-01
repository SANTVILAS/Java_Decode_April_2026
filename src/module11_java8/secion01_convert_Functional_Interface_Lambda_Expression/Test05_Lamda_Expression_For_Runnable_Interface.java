package module11_java8.secion01_convert_Functional_Interface_Lambda_Expression;


interface r{
    public void run();
}

public class Test05_Lamda_Expression_For_Runnable_Interface {
    static void main() {

        Runnable r =()->{
                for(int i=0;i<10;i++){
                    System.out.println("Child Thread");
                }
        };

        Thread t = new Thread(r);
        t.start();

        for(int i=0;i<10;i++){
            System.out.println("main Thread");
        }

    }
}
