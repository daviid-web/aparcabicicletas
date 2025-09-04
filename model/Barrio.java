package aparcabicicletas.model;

import java.util.Set;
import java.util.TreeSet;

public class Barrio implements Comparable<Barrio>{

    private String nombre;
    private Set<Aparcabicicletas> aparcabicicletas;

    public Barrio(String nombre) {
        this.nombre = nombre;
        this.aparcabicicletas = new TreeSet<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregaAparcabicicletas(Aparcabicicletas a){
        aparcabicicletas.add(a);
    }

    /*
     * Siempre que se implemente el método equals() se debe implementar este
     * método
     */
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((nombre == null) ? 0 : nombre.hashCode());
        return result;
    }

    /**
     * Este método lo usa el método add de Set para determinar si puede agregar
     * un objeto de esta clase o no.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Barrio other = (Barrio) obj;
        if (nombre == null) {
            if (other.nombre != null)
                return false;
        } else if (!nombre.equals(other.nombre))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return nombre;
    }

    /**
     * Esté metodo lo usa el TreeSet para mantener ordenados los barrios
     */
    @Override
    public int compareTo(Barrio o) {
        return this.nombre.compareToIgnoreCase(o.nombre);
    }

    public Set<Aparcabicicletas> getAparcabicicletas() {
        return aparcabicicletas;
    }
}
