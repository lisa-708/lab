package IntType;

public class Main
{
    public static void main(String[] args)
    {
        MyStack stack = new MyStack(5);

        stack.push(10);
        stack.push(20);
        stack.push(30);


        System.out.println("Top elements:" + stack.top());

        stack.pop();
        System.out.println("Top after pop:" + stack.top());

        System.out.println("stack size :" +stack.getSize());

        System.out.println("Is stack empty:" +stack.isEmpty());
    }
}
