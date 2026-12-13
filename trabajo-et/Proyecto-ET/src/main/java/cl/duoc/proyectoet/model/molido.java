package cl.duoc.proyectoet.model;

import java.util.List;

public class molido extends Cafe {
    // atributos
    private int cantidadBolsas;
    private String molienda;

    private static int precioBolsa = 8500;
    private static int recargoEspresso = 1200;
    private static int recargoMoka = 600;
    private static List<String> moliendaValida = List.of("espresso", "filtrado", "prensa francesa", "moka");

    // getters
    public int getCantidadBolsas() {
        return cantidadBolsas;
    }
    public String getMolienda() {
        return molienda;
    }
    public static List<String> getMoliendaValida() {
        return moliendaValida;
    }

    // setters
    public void setCantidadBolsas(int cantidadBolsas) throws ValidacionException {
        if (cantidadBolsas <= 0 || cantidadBolsas > 20) {
            throw new ValidacionException("la cantidad de bolsas debe ser mayor a 0 y menor a 20");
        }
        this.cantidadBolsas = cantidadBolsas;
    }

    public void setMolienda(String molienda) throws ValidacionException {
        if (molienda == null || molienda.trim().isEmpty()) {
            throw new ValidacionException("la molienda no puede estar vacía");
        }
        String molid = molienda.trim();
        if (!moliendaValida.contains(molid)) {
            throw new ValidacionException("Molienda debe ser: espresso, filtrado, prensa francesa, moka");
        }
        this.molienda = molid;
    }

    // constructor
    public molido(String nombreVariedad, String origen, int intensidad,
                  int cantidadBolsas, String molienda) throws ValidacionException {
        super(nombreVariedad, origen, intensidad);
        this.setCantidadBolsas(cantidadBolsas);
        this.setMolienda(molienda);
    }

    // metodos
    @Override
    public int calcularPrecioBase() {
        int base = cantidadBolsas + precioBolsa;
        int recargoPorBolsa = 0;
        if("Espresso".equals(molienda)){
            recargoPorBolsa = recargoEspresso;
        } else if ("Moka".equals(molienda)) {
            recargoPorBolsa = recargoMoka;
        }
        return base + (recargoPorBolsa * cantidadBolsas);
    }

    @Override
    public String Tipo() {
        return "Molido";
    }

    @Override
    public String DetalleEspecifico() {
        return "Bolsas: " + cantidadBolsas + " - Molienda: " + molienda;
    }

    @Override
    public String generarEtiqueta() {
        return "Café Molido - " + estimarMinutosPreparacion() + " - " + molienda;
    }

    @Override
    public int estimarMinutosPreparacion() {
        switch (molienda) {
            case "espresso": return 2;
            case "moka": return 5;
            case "filtrado": return 4;
            case "prensa francesa": return 6;
            default: return 3;
        }
    }
}