import java.util.ArrayList;

public class Guest extends Person{
    public Guest(String name, int id, int age){
        super(name, id, age);
    }

    public void viewCatalog(ArrayList<String> catalog){
        for (String book : catalog) System.out.println(book);
    }
}
