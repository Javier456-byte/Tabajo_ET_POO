package cl.duoc.proyectoet.model;

public abstract class Cafe implements IEtiquetable{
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

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public void setIntensidad(int intensidad) throws ValidacionException {
        if(intensidad <= 0 || intensidad > 10){
            throw new ValidacionException("la intensidad debe estar entre 1 y 10");
        }
        this.intensidad = intensidad;
    }

    public Cafe(String codigo, String nombreVariedad, String origen, int intensidad) throws ValidacionException {
        this.setNombreVariedad(nombreVariedad);
        this.setOrigen(origen);
        this.setIntensidad(intensidad);


    }

    // metodos
    public abstract int calcularPrecioTotal();

    public abstract String Tipo();

    public abstract String DetalleEspecifico();

    @Override
    public String generarEtiqueta() {
        return  //"\nTipo: " + getTipo() +
                "\nVariedad: " + nombreVariedad +
                "\nOrigen: " + origen +
                "\nIntensidad: " + intensidad +
                //"\nDetalle: " + getDetalleEspecifico() +
                "\nDetalle; $" + calcularPrecioTotal();
    }

    @Override
    public int estimarMinutosPreparacion() {
        return 0;
    }

}
