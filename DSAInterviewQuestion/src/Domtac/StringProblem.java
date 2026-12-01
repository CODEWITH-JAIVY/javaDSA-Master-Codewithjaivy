package Domtac;

public class StringProblem {

    public static void fun(StringBuilder b, String s) {
        b.append("World");
        s = s + "World";
    }

    public static void main(String[] args) {

        String s = "Hello";
        StringBuilder b = new StringBuilder("Hello");

        StringProblem.fun(b, s);

        System.out.println(s);
        System.out.println(b);
    }
}