package modelo;

public class Acceso {
    boolean acceder;

    public Acceso() {
        this.acceder = false;
    }

    public Acceso(boolean acceder) {
        this.acceder = acceder;
    }

    public boolean isAcceder() {
        return acceder;
    }

    public void setAcceder(boolean acceder) {
        this.acceder = acceder;
    }

    @Override
    public String toString() {
        return "Acceso{" + "acceder=" + acceder + '}';
    }
    
    
}
