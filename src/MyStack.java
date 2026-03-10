package IntType;

public class MyStack
{
    private int stackPointer;
    private int[] elements;

    public MyStack(int size)
    {
        elements = new int[size];
        stackPointer = -1;
    }

    public void push(int n)
    {
        if(stackPointer == elements.length-1)
        {
            System.out.println("stack overflow");
            return;
        }
        stackPointer++;
        elements[stackPointer] = n;
    }
    public void pop()
    {
        if(isEmpty())
        {
            System.out.println("underflow");
            return;
        }
        stackPointer--;

    }
    public int top()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return -1;
        }
        return elements[stackPointer];
    }
    public boolean isEmpty()
    {
        return stackPointer == -1;
    }
    public int getSize()
    {
        return stackPointer + 1;
    }
}
