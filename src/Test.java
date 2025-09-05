public class Test {

    public static void main(String[] args){

        Singleton firstInstance = Singleton.getInstance();
        Singleton secondInstance = Singleton.getInstance();

        System.out.print("firstInstance = secondInstance? " + (firstInstance == secondInstance));

    }
}
