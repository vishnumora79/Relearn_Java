package Java_Methods;

public class VariableArgs {
    static void function(int... values) {
        System.out.println("Number of arguments: " + values.length);

        for(int value : values) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        function(100);

        function(1 ,2, 3, 4);

        function();
    }
}

