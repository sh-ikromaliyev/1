import java.util.ArrayList;

public class Librarian extends Person{
    public Librarian(String name, int id, int age, int book) {
        super(name, id, age);
    }
    public void addBook(ArrayList<String> catalog, String bookName){
        catalog.add(bookName);
        System.out.println(bookName + " added to the library");
    }
    public void removeBook(ArrayList<String> catalog, String bookName){
        catalog.remove(bookName);
        System.out.println(bookName + " removed from the library");
    }
    public void issueBook(ArrayList<String> catalog, String bookName, Member member){
        if(catalog.contains(bookName)){
            catalog.remove(bookName);
            member.borrowBook(bookName);
            System.out.println("Book issued: " + bookName);
        } else{
            System.out.println("Book is not available");
        }
    }
}
