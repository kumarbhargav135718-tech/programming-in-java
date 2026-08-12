interface Shape
{
    void area();
}

class Circle implements Shape
{
    public void area()
    {
        int r = 5;
        double a = 3.14 * r * r;

        System.out.println("Area = " + a);
    }

    public static void main(String args[])
    {
        Circle c = new Circle();
        c.area();
    }
}