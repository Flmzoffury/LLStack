public class Tester
{
    public static void main(String[] args)
    {
        SamLinkedListStack<String> sam = new SamLinkedListStack<String>();
        sam.push("hello");
        sam.push("crazy");
        sam.push("yellow");
        System.out.println("First Print:");
        sam.print();
        System.out.println("Return from .pop():");
        System.out.println(sam.pop());
        System.out.println("Second Print:");
        sam.print();
    }
}
