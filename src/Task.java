public class Task
{
    //1
    public static <T extends Comparable<T>> T maxOfThree(T a, T b, T c)
    {
        T max = a;
        if (b.compareTo(max) > 0)
            max = b;

        if (c.compareTo(max) > 0)
            max = c;

        return max;
    }
    //2
    public static <T extends Comparable<T>> T minOfFive(T a, T b, T c, T d, T e)
    {
        T min = a;
        if (b.compareTo(min) < 0)
            min = b;

        if (c.compareTo(min) < 0)
            min = c;

        if (d.compareTo(min) < 0)
            min = d;

        if (e.compareTo(min) < 0)
            min = e;

        return min;
    }
    //3
    public static <T extends Number> double average(T[] array)
    {
        if (array.length == 0)
            throw new RuntimeException();
        double sum = 0.0;
        for (T element : array)
            sum += element.doubleValue();

        return sum / array.length;
    }
    //4
    public static <T extends Comparable<T>> T maxInArray(T[] array)
    {
        if (array.length == 0)
            throw new RuntimeException();

        T max = array[0];
        for (int i = 1; i < array.length; i++)
        {
            if (array[i].compareTo(max) > 0)
                max = array[i];

        }
        return max;
    }
    //5
    public static <T extends Comparable<T>> T minInArray(T[] array)
    {
        if (array.length == 0)
            throw new RuntimeException();

        T min = array[0];
        for (int i = 1; i < array.length; i++)
        {
            if (array[i].compareTo(min) < 0)
                min = array[i];

        }
        return min;
    }
    //6
    public static <T extends Comparable<T>> void sortArray(T[] array)
    {
        if (array.length == 0)
            throw new RuntimeException();

        for (int i = 0; i < array.length - 1; i++)
        {
            for (int j = 0; j < array.length - i - 1; j++)
            {
                if (array[j].compareTo(array[j + 1]) > 0)
                {
                    T temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
}
