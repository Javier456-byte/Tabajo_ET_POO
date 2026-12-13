package cl.duoc.proyectoet.model;

import java.util.List;

public class Grano extends Cafe {
    //atributos
    private int pesoGramos;
    private String tueste;

    private static int precioGramo = 32;
    private static int recargoOscuro = 1500;
    private static int recargoClaro = 1000;
    private static List<String> tuesteValido = List.of("claro", "medio", "oscuro");

    //getter
    public int getPesoGramos() {
        return pesoGramos;
    }
    public String getTueste() {
        return tueste;
    }
    public static List<String> getTuesteValido() {
        return tuesteValido;
    }

    //setter
    public void setPesoGramos(int pesoGramos) throws ValidacionException{
        if(pesoGramos < 250 || pesoGramos > 5000){
            throw new ValidacionException("el peso debe ser entre 250 y menos a 5000");
        }
        this.pesoGramos = pesoGramos;
    }

    public void setTueste(String tueste) throws ValidacionException {
        if(tueste == null || tueste.trim().isEmpty()){
            throw new ValidacionException("el tueste no puede estar vacio");
        }
        String tues = tueste.trim().toLowerCase();
        if(!tuesteValido.contains(tues)){
            throw new ValidacionException("el tueste debe ser: claro, medio, oscuro");
        }
        this.tueste = tues;
    }

    //constructor


    public Grano(String nombreVariedad, String origen, int intensidad, Cliente cliente, int pesoGramos, String tueste) throws ValidacionException {
        super(nombreVariedad, origen, intensidad);
        this.setPesoGramos(pesoGramos);
        this.setTueste(tueste);
    }

    //metodos
    @Override
    public String generarEtiqueta() {
        return super.generarEtiqueta() +
                "\nTiempo estimado de preparación: " + estimarMinutosPreparacion() + " min";;
    }

    @Override
    public int estimarMinutosPreparacion() {
        int base = 10 + (pesoGramos/500);
        return "oscuro".equals(tueste) ? base + 5 : base;
    }

    @Override
    public int calcularPrecioBase() {
        int base = pesoGramos * precioGramo;
        int recargo = 0;
        if("oscuro".equals(tueste)){
            recargo = recargoOscuro;
        } else if ("claro".equals(tueste)){
            recargo = recargoClaro;
        }
        return base + recargo;
    }

    @Override
    public String Tipo() {
        return "Grano";
    }

    @Override
    public String DetalleEspecifico() {
        return "Peso: " + pesoGramos + "g - tueste: " + tueste;
    }
}
