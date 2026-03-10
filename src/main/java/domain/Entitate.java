package domain;

import java.io.Serializable;

public abstract class Entitate<ID> implements Serializable {
    private ID id;

    public Entitate(ID id) {
        this.id = id;
    }

    public ID getId() {
        return id;
    }

    public void setId(ID id) {
        this.id = id;
    }
}
