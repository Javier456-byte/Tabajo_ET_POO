package cl.duoc.proyectoet.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Cafe implements IEtiquetable{

    private static List<String> orgienesValidos = List.of("Colombia", "Brasil", "Etiopía", "Perú", "Guatemala");
    // atributos
    private String nombreVariedad;
    private String origen;
    private int intensidad;


    //getter
    public String getNombreVariedad() {
        return nombreVariedad;
    }
    public String getOrigen() {
        return origen;
    }
    public int getIntensidad() {
        return intensidad;
    }

    //para combobox
    public static List<String> getOrgienesValidos(){
        return orgienesValidos;
    }

    //setter

    public void setNombreVariedad(String nombreVariedad) throws ValidacionException{
        if(nombreVariedad == null || nombreVariedad.trim().isEmpty()){
            throw new ValidacionException("el nombre no puede estar vacio");
        }
        String nom = nombreVariedad.trim();
        if(nom.length() < 3 || nom.length() > 60) {
            throw new ValidacionException("el nombre no puede ser menor de 3 caracteres ni mayor a 60");
        }
        this.nombreVariedad = nom;
    }

    public void setOrigen(String origen) throws ValidacionException{
        if(origen == null || origen.trim().isEmpty()){
            throw new ValidacionException("el origen no puede esatr vacio");
        }
        String ori = origen.trim();
        for(String valido : orgienesValidos){
            if(valido.equalsIgnoreCase(ori)){
                this.origen = valido;
                return;
            }
        }
        throw new ValidacionException("origen no valido: tiene que ser Colombia, Brasil, Etiopía, Perú o Guatemala ");
    }

    public void setIntensidad(int intensidad) throws ValidacionException {
        if(intensidad <= 0 || intensidad > 10){
            throw new ValidacionException("la intensidad debe estar entre 1 y 10");
        }
        this.intensidad = intensidad;
    }

    public Cafe(String nombreVariedad, String origen, int intensidad) throws ValidacionException {
        this.setNombreVariedad(nombreVariedad);
        this.setOrigen(origen);
        this.setIntensidad(intensidad);


    }

    // metodos
    public abstract int calcularPrecioBase();

    public abstract String Tipo();

    public abstract String DetalleEspecifico();

    @Override
    public String generarEtiqueta() {
        return  //"\nTipo: " + getTipo() +
                "\nVariedad: " + nombreVariedad +
                "\nOrigen: " + origen +
                "\nIntensidad: " + intensidad +
                //"\nDetalle: " + getDetalleEspecifico() +
                "\nDetalle; $" + calcularPrecioBase();
    }

    @Override
    public int estimarMinutosPreparacion() {
        return 0;
    }

}
