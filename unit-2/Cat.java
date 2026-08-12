class Animal
{
    void sound()
    {
        System.out.println("Animal makes sound");
    }
}

class Cat extends Animal
{
    void sound()
    {
        System.out.println("cat meow");
    }

    public static void main(String args[])
    {
        Cat d = new Cat();

        d.sound();
    }
}