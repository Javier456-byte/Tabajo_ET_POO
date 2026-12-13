package cl.duoc.proyectoet.model;

public class molido extends Pedido {
    // atributos
    private int cantidadBolsas;
    private String molienda;

    private static int precioBolsa = 8500;
    private static int recargoEspresso = 1200;
    private static int recargoMoka = 600;
    private static double descuento = 0.10;

    // getters
    public int getCantidadBolsas() {
        return cantidadBolsas;
    }

    public String getMolienda() {
        return molienda;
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
        if (!molid.equalsIgnoreCase("Espresso") && !molid.equalsIgnoreCase("Filtrado")
                && !molid.equalsIgnoreCase("Prensa Francesa") && !molid.equalsIgnoreCase("Moka")) {
            throw new ValidacionException("Molienda debe ser: Espresso, Filtrado, Prensa Francesa, Moka");
        }
        String lower = molid.toLowerCase();
        switch (lower) {
            case "espresso": this.molienda = "espresso"; break;
            case "filtrado": this.molienda = "filtrado"; break;
            case "prensa francesa": this.molienda = "prensa francesa"; break;
            case "moka": this.molienda = "moka"; break;
            default: this.molienda = lower;
        }
    }

    // constructor
    public molido(String codigo, String nombreVariedad, String origen, int intensidad,
                  Cliente cliente, int cantidadBolsas, String molienda) throws ValidacionException {
        super(codigo, nombreVariedad, origen, intensidad, cliente);
        this.setCantidadBolsas(cantidadBolsas);
        this.setMolienda(molienda);
    }

    // metodos
    @Override
    public int calcularPrecioTotal() {
        int base = cantidadBolsas * precioBolsa;
        int recargo = 0;
        if ("espresso".equals(molienda)) recargo = recargoEspresso;
        else if ("moka".equals(molienda)) recargo = recargoMoka;
        int total = base + recargo;
        return isDescuentoAplicado() ? (int) Math.round(total * (1 - descuento)) : total;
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
        return "Café Molido - " + getNombreVariedad() + " - " + molienda;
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