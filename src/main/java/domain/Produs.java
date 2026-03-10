package domain;

import java.io.Serializable;

public class Produs extends Entitate<Integer> implements Serializable {
    private String category;
    private String name;
    private int price;

    public Produs(Integer id ,String category, String name, int price){
        super(id);
        if(id<0 || name==null || name.length()<3 || category == null || category.length()<3 || price < 0){
            throw new IllegalArgumentException("Invalid id / name / category / price" + '\'');
        }
        this.category=category;
        this.name=name;
        this.price=price;
    }

    public String getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public void setCategory(String category){
        this.category = category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Produs produs = (Produs) o;
        return getId() == produs.getId() && category.equals(produs.category) && name.equals(produs.name) && price == produs.price;
    }

    @Override
    public int hashCode() {
        int result = getId();
        result = 31 * result + category.hashCode() + name.hashCode() + price;
        return result;
    }

    @Override
    public String toString() {
        return "Produs:\n" +
                "Id = " + getId() + "\n" +
                "Category = " + category + "\n" +
                "Name = " + name + "\n" +
                "Price = " + price;
    }
}

