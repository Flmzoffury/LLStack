public class SamLinkedList<T>
{
    private Node<T> head;
    int size;

    public SamLinkedList()
    {
        size = 0;
    }

    public void add(T inputData)
    {
        if (head == null)
        {
            head = new Node<T>(inputData);
        }
        else
        {
            Node<T> tempNode = head;
            while (tempNode.hasNext())
            {
                tempNode = tempNode.getNextNode();
            }
            tempNode.setNextNode(new Node<T>(inputData));
        }
        size++;
    }
    //@todo check
    public void removeValue(T value)
    {
        boolean foundValue = false;

        if (head.getData().equals(value) && head != null)
        {
            head = head.getNextNode();
            size--;
        }
        else if (head != null)
        {
            if (head.hasNext()) {
                Node<T> tempNode = head;

                while (foundValue && tempNode.getNextNode().hasNext())
                {
                    if (tempNode.getNextNode().getData().equals(value)) {
                        if (tempNode.getNextNode().hasNext()) {
                            tempNode.setNextNode(tempNode.getNextNode().getNextNode());
                            foundValue = true;
                        }
                        else
                        {
                            tempNode.setNextNode(null);
                            foundValue = true;
                        }
                    }
                }
            }
        }
    }

    //@todo make
    public void removeAt(int pos)
    {

    }

    public T getLast()
    {
        if (head == null)
        {
            return null;
        }
        else
        {
            Node<T> tempNode = head;
            while (tempNode.hasNext())
            {
                tempNode = tempNode.getNextNode();
            }
            return tempNode.getData();
        }
    }

    public void print()
    {
        if (head != null)
        {
            Node<T> tempNode = head;
            while (tempNode.hasNext())
            {
                System.out.println(tempNode.getData().toString());
                tempNode = tempNode.getNextNode();
            }
            System.out.println(tempNode.getData().toString());
        }
    }

    public void removeLast()
    {
        if (head != null)
        {
            if (!head.hasNext())
            {
                head = null;
            }
            else
            {
                Node<T> tempNode = head;
                while (tempNode.getNextNode().hasNext())
                {
                    tempNode = tempNode.getNextNode();
                }
                tempNode.setNextNode(null);
            }
        }
    }

    public int getSize() {
        return size;
    }
}
