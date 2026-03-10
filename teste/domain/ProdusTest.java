package domain;
import domain.Produs;

import static org.junit.jupiter.api.Assertions.*;

class ProdusTest {

    @org.junit.jupiter.api.Test
    void getId() {
        Produs p = new Produs(1,"fructe","mere",120);
        assert(p.getId() == 1);
    }

    @org.junit.jupiter.api.Test
    void getCategory() {
        Produs p = new Produs(1,"fructe","mere",120);
        assert(p.getCategory() == "fructe");
    }

    @org.junit.jupiter.api.Test
    void getName() {
        Produs p = new Produs(1,"fructe","mere",120);
        assert(p.getName() == "mere");
    }

    @org.junit.jupiter.api.Test
    void getPrice() {
        Produs p = new Produs(1,"fructe","mere",120);
        assert(p.getPrice() == 120);
    }

    @org.junit.jupiter.api.Test
    void setId() {
        Produs p = new Produs(1,"fructe","mere",120);
        p.setId(2);
        assert(p.getId() == 2);
    }

    @org.junit.jupiter.api.Test
    void setCategory() {
        Produs p = new Produs(1,"fructe","mere",120);
        p.setCategory("masini");
        assert(p.getCategory() == "masini");
    }

    @org.junit.jupiter.api.Test
    void setName() {
        Produs p = new Produs(1,"fructe","mere",120);
        p.setName("mercedes");
        assert(p.getName() == "mercedes");
    }

    @org.junit.jupiter.api.Test
    void setPrice() {
        Produs p = new Produs(1,"fructe","mere",120);
        p.setPrice(200);
        assert(p.getPrice() == 200);
    }

    @org.junit.jupiter.api.Test
    void testEquals() {
        Produs p = new Produs(1,"fructe","mere",120);
        Produs p1 = new Produs(1,"fructe","mere",120);
        assertEquals(p,p1);
    }

    @org.junit.jupiter.api.Test
    void testHashCode() {
        Produs p1 = new Produs(1, "fructe", "mere", 120);
        Produs p2 = new Produs(1, "fructe", "mere", 120);

        assertEquals(p1, p2);

        assertEquals(p1.hashCode(), p2.hashCode());
    }

    @org.junit.jupiter.api.Test
    void testToString() {
        Produs p1 = new Produs(1, "fructe", "mere", 120);

        String s = "Produs:\n" +
                "Id = 1\n" +
                "Category = fructe\n" +
                "Name = mere\n" +
                "Price = 120";

        assertEquals(s, p1.toString());
    }
}