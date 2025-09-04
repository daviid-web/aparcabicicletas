package aparcabicicletas.dao;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import aparcabicicletas.model.Aparcabicicletas;
import aparcabicicletas.model.Barrio;

public class AparcabicicletasDao {
    
    private static final String ARCHIVO = "aparcabicicletas/aparcabicicletas.csv";
    
    public Set<Barrio> getBarrios(){
        
        Aparcabicicletas aparcabicicleta;
        Map<String, Barrio> barrios = new TreeMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea; 
             
            while((linea = br.readLine())!= null){

                String[] partes = linea.split(",");

                if (partes.length==6){
                    double x = Double.parseDouble(partes[0]);
                    double y = Double.parseDouble(partes[1]);
                    int id = Integer.parseInt(partes[2]);
                    String nombre = partes[3];
                    int aros = Integer.parseInt(partes[4]);
                    boolean instalado = partes[5].equals("SI");
                    
                    aparcabicicleta = new Aparcabicicletas(x,y,aros, instalado, id);
                    
                    if (!barrios.containsKey(nombre))
                        barrios.put(nombre, new Barrio(nombre));

                    Barrio unBarrio = barrios.get(nombre);
                    aparcabicicleta.setBarrio(unBarrio);
                    unBarrio.agregaAparcabicicletas(aparcabicicleta);

                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        Set<Barrio> barriosConj = new TreeSet<>(barrios.values());
        return barriosConj;
    }

}
