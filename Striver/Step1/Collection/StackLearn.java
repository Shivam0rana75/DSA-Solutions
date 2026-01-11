package Striver.Step1.Collection;
import java.util.Stack;
public class StackLearn {
    public static void main(String[] args) {
        Stack<String> Elements = new Stack<>();
        Elements.push("Lion");
        Elements.push("Dog");
        Elements.push("Horse");
        Elements.push("Cat");

        System.out.println("Stack: " + Elements);
        System.out.println(Elements.peek());
        Elements.pop();
        System.out.println(Elements.peek());

    }
}
