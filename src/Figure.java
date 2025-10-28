abstract class Figure
{

    public abstract double calculateArea();

    public String getName()
    {
        return this.getClass().getSimpleName();
    }
}