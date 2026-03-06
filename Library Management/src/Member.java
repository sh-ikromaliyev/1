import java.util.ArrayList;
public class Member extends Person{
    private ArrayList<String> borrowedBooks = new ArrayList<>();
    public Member(String name, int id, int age, ArrayList<String> borrowedBooks){
        super(name, id, age);
        this.borrowedBooks = borrowedBooks;
    }

    public void borrowBook(String bookName){
        borrowedBooks.add(bookName);
    }

    public void returnBook(String bookName){
        borrowedBooks.remove(bookName);
    }

    public ArrayList<String> viewBorrowedBooks(ArrayList<String> borrowedBooks){
        return borrowedBooks;
    }

}
