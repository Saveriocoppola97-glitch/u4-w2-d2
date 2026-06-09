import entityies.User;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        User aldo = new User("Aldo","Baglio");
        User giovanni = new User("Giovanni","Storti");
        User giacomo = new User("Giacomo","Poretti");
//        CREO UN ARRAYLIST
        ArrayList<User> usersList = new ArrayList<>();
//        AGGIUNGO NOMI AL ARRAY
        System.out.println("La lista ha: " + usersList.size() + " elementi");
        usersList.add(aldo);
        usersList.add(giovanni);
//        SI Può definire la POSIZIONE del INDEX
        usersList.add(0,giacomo);
        System.out.println("La lista adesso ha: " + usersList.size() + " elementi");
        System.out.println(usersList);
//        FOR
        for(User user : usersList) {
            System.out.println(user);
        }
//        GET X Estrarre un elemento dalla lista compreso di controllo try-catch
        try {
            User fromList = usersList.get(1);
            System.out.println(fromList);
        } catch (IndexOutOfBoundsException ex){
            System.out.println(ex.getMessage());
        }
//        INDEX OF (ritorna l'indice del oggetto) nel caso di oggetti uguali torna il primo.
        int index = usersList.indexOf(aldo);
        System.out.println("l'indice di Aldo è: " + index);
//        CONTAINS
        if(usersList.contains(giovanni)) {
            System.out.println("Giovanni è nella lista");
        } else {
            System.out.println("Giovanni non è in lista");
            }
//        REMOVE
        usersList.remove(0); // come usare .removefirst
}
