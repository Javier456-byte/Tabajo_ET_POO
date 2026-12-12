package cl.duoc.proyectoet.model;

public class Grano extends Pedido{
    //atributos
    private int pesoGramos;
    private String tueste;

    private static int precioGramo = 32;
    private static int recargoOscuro = 1500;
    private static int recargoClaro = 1000;
    private static double descuento = 0.10;
    //getter

    public int getPesoGramos() {
        return pesoGramos;
    }
    public String getTueste() {
        return tueste;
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
        String tues = tueste.trim();
        if(!tues.equalsIgnoreCase("claro") && !tues.equalsIgnoreCase("medio")
                && !tues.equalsIgnoreCase("oscuro")){
            throw new ValidacionException("el tueste debe ser: claro, medio, oscuro");
        }
        this.tueste = tues.toLowerCase();
    }

    //constructor


    public Grano(String codigo, String nombreVariedad, String origen, int intensidad, Cliente cliente, int pesoGramos, String tueste) throws ValidacionException {
        super(codigo, nombreVariedad, origen, intensidad, cliente);
        this.setPesoGramos(pesoGramos);
        this.setTueste(tueste);
    }

    //metodos
    @Override
    public String generarEtiqueta() {
        return "";
    }

    @Override
    public int estimarMinutosPreparacion() {
        int base = 10 + (pesoGramos/500);
        return "oscuro".equals(tueste) ? base + 5 : base;
    }

    @Override
    public int calcularPrecioTotal() {
        int base = pesoGramos * precioGramo;
        int recargo = 0;
        if("oscuro".equals(tueste)) recargo = recargoOscuro;
        else if ("claro".equals(tueste)) recargo = recargoClaro;
        int total = base + recargo;
        return isDescuentoAplicado() ? (int) Math.round(total * (1 - descuento)) : total;
    }

    @Override
    public String Tipo() {
        return "Granos";
    }

    @Override
    public String DetalleEspecifico() {
        return "Peso: " + pesoGramos + "g - tueste: " + tueste;
    }
}
