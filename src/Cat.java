public final class Cat extends Animal
{
    public Cat(String name, String sound) {
        super(name, sound);
    }

    @Override
    public String getName()
    {
        return "Cat " + super.getName();
    }

}
