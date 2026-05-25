package Java_Methods;

abstract class Abstract {
    abstract void check(String name);
}

public class AbstractClassConcept extends Abstract {

    static {
        System.out.println("Hello");
    }
    public int value = 10;
    @Override
    void check(String name) {
        System.out.println(name);
    }



    public static void main(String[] args) {
        AbstractClassConcept obj  = new AbstractClassConcept();
        obj.check("Geeks");
        int x = obj.value;
        System.out.println(x);

    }
}
