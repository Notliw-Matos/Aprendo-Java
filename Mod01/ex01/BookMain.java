package ex01;
import java.util.ArrayList;

public class BookMain {
    public static void main(String[] args){
        ArrayList<Book> bookShelf = new ArrayList<>();

        bookShelf.add(new Book("The Little Prince", " Antoine de Saint-Exupéry", 96));
        bookShelf.add(new Book("The Vampire Diary", "Lisa Jane Smith", 272));

        for(Book b : bookShelf ){
            System.out.println(b);
        }
    }
}
