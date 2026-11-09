package ex01;
public class Book{
    private String title;
    private String author;
    private int pages;

    public Book(){
    }
    public Book(String title, String author, int pages){
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    public String getAutor() {
        return author;
    }
    public int getPages() {
        return pages;
    }
    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return "TITLE: " + title + "\nAUTOR: "+ author + "\nPAGES: " + pages;
    }


}