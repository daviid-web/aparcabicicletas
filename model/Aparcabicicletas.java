package aparcabicicletas.model;

public class Aparcabicicletas implements Comparable<Aparcabicicletas>{

    private double x;
    private double y;
    private int aros;
    private boolean instalado;
    private Barrio barrio;
    private int id;


    public Aparcabicicletas(double x, double y, int aros, boolean instalado, int id) {
        this.x = x;
        this.y = y;
        this.aros = aros;
        this.instalado = instalado;
        this.id = id;
    }
    

    public Aparcabicicletas(double x, double y, int aros, boolean instalado, Barrio barrio, int id) {
        this.x = x;
        this.y = y;
        this.aros = aros;
        this.instalado = instalado;
        this.barrio = barrio;
        this.id = id;
    }

    public int getId() {
        return id;
    }


    public double getX() {
        return x;
    }


    public double getY() {
        return y;
    }


    public int getAros() {
        return aros;
    }


    public boolean isInstalado() {
        return instalado;
    }

    public Barrio getBarrio() {
        return barrio;
    }

    public void setBarrio(Barrio barrio) {
        this.barrio = barrio;
    }

    /*
     * Hago este toString para que me sea más cómodo a la hora de verificar datos
     * no porque sea lo que tengo que hacer
     */ 
    @Override
    public String toString() {
        //return "Aparcabicicletas{" + "x=" + x + ", y=" + y + ", aros=" + aros + ", instalado=" + instalado + ", barrio=" + barrio + ", id=" + id + '}';
        return "id=" + id + ", instalado=" + instalado + ", barrio=" + barrio;
    }


     /*
     * Este método se usa en el Treeset para mantener ordenados los
     * objetos de esta clase
     */

    @Override
    public int compareTo(Aparcabicicletas ap) {
       return ap.id-id;
    }

    /*
     * Siempre que se implemente equals() se debe implementar hashCode()
     */

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + id;
        return result;
    }

    /**
     * Este método lo invoca el método add de Set para determinar puede
     * agregar un objeto de esta clase al conjunto
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Aparcabicicletas other = (Aparcabicicletas) obj;
        if (id != other.id)
            return false;
        return true;
    }
}