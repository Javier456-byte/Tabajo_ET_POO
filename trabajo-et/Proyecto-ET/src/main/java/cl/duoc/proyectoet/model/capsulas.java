package cl.duoc.proyectoet.model;

import java.util.List;

public class capsulas extends Cafe{
    // atributos
    private int cantidadCajas;
    private String compatibilidad;

    private static int precioCaja = 6200;
    private static int recargoCompostablePro = 1800;
    private static int recargoDolceGusto = 900;
    private static List<String> compatibilidadValida = List.of("Nespresso", "Dolce Gusto", "Compostable Pro");

    // getter
    public int getCantidadCajas() {
        return cantidadCajas;
    }
    public String getCompatibilidad() {
        return compatibilidad;
    }
    public static List<String> getCompatibilidadValida() {
        return compatibilidadValida;
    }

    //setter
    public void setCantidadCajas(int cantidadCajas) throws ValidacionException {
        if(cantidadCajas < 1 || cantidadCajas > 15){
            throw new ValidacionException("la cantidad de cajas debe ser mayor a cero y menor que 15");
        }
        this.cantidadCajas = cantidadCajas;
    }

    public void setCompatibilidad(String compatibilidad) throws ValidacionException {
        if(compatibilidad == null || compatibilidad.trim().isEmpty()){
            throw new ValidacionException("compatibilidad no debe esatr vacio");
        }
        String comp = compatibilidad.trim();
        for(String valido : compatibilidadValida){
            if(valido.equalsIgnoreCase(comp)){
                this.compatibilidad = valido;
                return;
            }
        }
        throw new ValidacionException("la compatibilidades son: Nespresso, Dolce Gusto o Compostable Pro ");
    }

    //constructor
    public capsulas(String nombreVariedad, String origen, int intensidad, int cantidadCajas, String compatibilidad) throws ValidacionException {
        super(nombreVariedad, origen, intensidad);
        this.cantidadCajas = cantidadCajas;
        this.compatibilidad = compatibilidad;
    }


    @Override
    public int calcularPrecioBase() {
        int base = cantidadCajas * precioCaja;
        int recargoPorCaja = 0;
        if("Compostaje Pro".equals(compatibilidad)){
            recargoPorCaja = recargoCompostablePro;
        } else if ("Dolce Gusto".equals(compatibilidad)) {
            recargoPorCaja = recargoDolceGusto;
        }
        return base + (recargoPorCaja * cantidadCajas);
    }

    @Override
    public String Tipo() {
        return "capsula";
    }

    @Override
    public String DetalleEspecifico() {
        return "cajas; " + cantidadCajas + " compatibilidad " + compatibilidad;
    }

    @Override
    public String generarEtiqueta() {
        return super.generarEtiqueta() +
                "tiempo estimado " + estimarMinutosPreparacion() + " min" ;
    }

    @Override
    public int estimarMinutosPreparacion() {
        int base = 3 + cantidadCajas;
        return "compostable pro".equals(compatibilidad) ? base + 2 : base;
    }
}
