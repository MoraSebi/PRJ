package validator;
import domain.Produs;

public class produsValidator {

    public static boolean validate(Produs produs) {
        if (produs == null) {
            System.out.println("Produsul nu poate fi null.");
            return false;
        }
        if (produs.getId() < 0) {
            System.out.println("ID-ul produsului trebuie să fie un număr pozitiv.");
            return false;
        }
        if (produs.getName() == null || produs.getName().length() < 3) {
            System.out.println("Numele produsului trebuie să aibă cel puțin 3 caractere.");
            return false;
        }
        if (produs.getCategory() == null || produs.getCategory().length() < 3) {
            System.out.println("Categoria produsului trebuie să aibă cel puțin 3 caractere.");
            return false;
        }
        if (produs.getPrice() <= 0) {
            System.out.println("Prețul produsului trebuie să fie mai mare decât 0.");
            return false;
        }
        return true;
    }
}