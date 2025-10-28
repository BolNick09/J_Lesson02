public class Book
{
    private String title;
    private String author;
    private int year;
    private String publisher;
    private String genre;
    private int pages;


    public Book()
    {
        this.title = "";
        this.author = "";
        this.year = 0;
        this.publisher = "";
        this.genre = "";
        this.pages = 0;
    }

    public Book(String title, String author, int year)
    {
        this.title = title;
        this.author = author;
        this.year = year;
        this.publisher = "";
        this.genre = "";
        this.pages = 0;
    }

    public Book(String title, String author, int year, String publisher, String genre, int pages)
    {
        this.title = title;
        this.author = author;
        this.year = year;
        this.publisher = publisher;
        this.genre = genre;
        this.pages = pages;
    }


    public void inputData()
    {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Введите название книги: ");
        this.title = scanner.nextLine();

        System.out.print("Введите ФИО автора: ");
        this.author = scanner.nextLine();

        System.out.print("Введите год выпуска: ");
        this.year = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Введите название издательства: ");
        this.publisher = scanner.nextLine();

        System.out.print("Введите жанр книги: ");
        this.genre = scanner.nextLine();

        System.out.print("Введите количество страниц: ");
        this.pages = scanner.nextInt();
    }

    public void inputData(String title, String author, int year)
    {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public void inputData(String title, String author, int year, String publisher, String genre, int pages)
    {
        this.title = title;
        this.author = author;
        this.year = year;
        this.publisher = publisher;
        this.genre = genre;
        this.pages = pages;
    }


    public void outputData()
    {
        System.out.println("=== Информация о книге ===");
        System.out.println("Название: " + title);
        System.out.println("Автор: " + author);
        System.out.println("Год выпуска: " + year);
        System.out.println("Издательство: " + publisher);
        System.out.println("Жанр: " + genre);
        System.out.println("Количество страниц: " + pages);
    }

    public void outputData(boolean shortFormat)
    {
        if (shortFormat)
            System.out.println("Книга: \"" + title + "\" - " + author + " (" + year + ")");
        else
            outputData();

    }


    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getGenre() {
        return genre;
    }

    public int getPages() {
        return pages;
    }


    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }


    @Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author + "', year=" + year +
                ", publisher='" + publisher + "', genre='" + genre + "', pages=" + pages + "}";
    }
}