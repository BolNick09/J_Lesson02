public class Car
{
    private String model;
    private String manufacturer;
    private int year;
    private double engineVolume;


    public Car()
    {
        this.model = "";
        this.manufacturer = "";
        this.year = 0;
        this.engineVolume = 0.0;
    }

    public Car(String model, String manufacturer)
    {
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = 0;
        this.engineVolume = 0.0;
    }

    public Car(String model, String manufacturer, int year, double engineVolume)
    {
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = year;
        this.engineVolume = engineVolume;
    }


    public void inputData() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Введите название автомобиля: ");
        this.model = scanner.nextLine();

        System.out.print("Введите название производителя: ");
        this.manufacturer = scanner.nextLine();

        System.out.print("Введите год выпуска: ");
        this.year = scanner.nextInt();

        System.out.print("Введите объём двигателя: ");
        this.engineVolume = scanner.nextDouble();
    }

    public void inputData(String model, String manufacturer)
    {
        this.model = model;
        this.manufacturer = manufacturer;
    }

    public void inputData(String model, String manufacturer, int year, double engineVolume)
    {
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = year;
        this.engineVolume = engineVolume;
    }


    public void outputData()
    {
        System.out.println("=== Информация об автомобиле ===");
        System.out.println("Модель: " + model);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Год выпуска: " + year);
        System.out.println("Объём двигателя: " + engineVolume + " л");
    }

    public void outputData(boolean detailed)
    {
        if (detailed)
            outputData();
        else
            System.out.println(manufacturer + " " + model + " (" + year + "), " + engineVolume + " л");

    }

    public void outputData(String additionalInfo)
    {
        outputData();
        System.out.println("Дополнительная информация: " + additionalInfo);
    }


    public String getModel() {
        return model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getYear() {
        return year;
    }

    public double getEngineVolume() {
        return engineVolume;
    }


    public void setModel(String model) {
        this.model = model;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setEngineVolume(double engineVolume) {
        this.engineVolume = engineVolume;
    }


    @Override
    public String toString()
    {
        return "Car{model='" + model + "', manufacturer='" + manufacturer +
                "', year=" + year + ", engineVolume=" + engineVolume + "}";
    }
}