public class SamLinkedListStack<T>
{
    SamLinkedList<T> container;

    public SamLinkedListStack()
    {
        container = new SamLinkedList<T>();
    }

    public void push(T inputData)
    {
        container.add(inputData);
    }

    public T pop()
    {
        if (this.size() > 0) {
            T temp = container.getLast();
            container.removeLast();
            return temp;
        }
        else
        {
            return null;
        }
    }

    public void print()
    {
        container.print();
    }

    public int size()
    {
        return container.getSize();
    }

    public void clear()
    {
        container = new SamLinkedList<T>();
    }
}
