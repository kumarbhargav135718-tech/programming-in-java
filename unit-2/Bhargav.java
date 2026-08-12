abstract class Animal
{
    abstract void sound();
}

class Bhargav extends Animal
{
    void sound()
    {
        System.out.println("Dog barks");
    }

    public static void main(String args[])
    {
        Bhargav d = new Bhargav();

        d.sound();
    }
}