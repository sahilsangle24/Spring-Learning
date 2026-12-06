package Spring.Demo;

public class FirstProgram {

    static {
        System.out.println("class loaded");
    }

    public FirstProgram() {
        System.out.println("object created");
    }

    public void m1() {
        System.out.println("non static m1 method");
    }
}