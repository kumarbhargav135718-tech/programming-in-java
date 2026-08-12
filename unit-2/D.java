interface A
{
    void show();
}

interface B
{
    void display();
}

class D implements A, B
{
    public void show()
    {
        System.out.println("Interface A");
    }

    public void display()
    {
        System.out.println("Interface B");
    }

    public static void main(String args[])
    {
        D obj = new D();

        obj.show();
        obj.display();
    }
}