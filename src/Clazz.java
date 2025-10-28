public class Clazz
{
    private int a;
    private int b;


    public Clazz(int a, int b)
    {
        this.a = a;
        this.b = b;
    }

    public int add()
    {
        return a + b;
    }


    public class Subclass
    {
        public void print()
        {
            System.out.println(String.format("a=%s, b=%s\n", a, b));
        }
    }

}
