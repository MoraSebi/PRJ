package domain;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Comanda extends Entitate<Integer> implements Serializable {
    private List<Produs> produse;
    private Date dataLivrare;

    public Comanda(Integer id, List<Produs> produse, Date data) {
        super(id);
        if(produse != null){
            setProduse(produse);
        }
        this.produse = produse;
        this.dataLivrare = data;
    }

    public List<Produs> getProduse() {
        return new ArrayList<>(produse);
    }

    public Date getDataLivrare() {
        return dataLivrare;
    }

    public void setProduse(List<Produs> produse) {
        this.produse = produse;
    }

    public void setDataLivrare(Date dataLivrare) {
        this.dataLivrare = dataLivrare;
    }

    @Override
    public String toString() {
        return "Comanda :" + "\n" +
                "ID =" + getId() + "\n" +
                "Produse = " + produse + "\n" +
                "Data livrarii = " + dataLivrare;
    }
}