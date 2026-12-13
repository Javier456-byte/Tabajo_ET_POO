package cl.duoc.proyectoet.model;

public class Cliente {
    //atributos

    private String rut;
    private String nombreCompleto;
    private int telefono;
    private String email;

    //getter

    public String getRut() {
        return rut;
    }
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    public int getTelefono() {
        return telefono;
    }
    public String getEmail() {
        return email;
    }

    //setter

    public void setRut(String rut) throws ValidacionException{
        if (rut == null || rut.trim().isEmpty()){
            throw new ValidacionException("El rut no debe estar vacio.");
        }
        String rutLimpio = rut.trim().toUpperCase();
        if(!rutLimpio.matches("^\\d{1,2}(\\.?\\d{3}){2}[-][\\dkK]$")){
            throw new ValidacionException("Formato rut invalido, ocupe 12345678-9 o 12.345.678-9");
        }
        this.rut = rutLimpio;
    }

    public void setNombreCompleto(String nombreCompleto) throws ValidacionException{
        if(nombreCompleto == null || nombreCompleto.trim().isEmpty()){
            throw new ValidacionException("El nombre no puede estar vacio");
        }
        if(nombreCompleto.trim().length() < 3 || nombreCompleto.trim().length() > 100){
            throw new ValidacionException("El nombre debe ser mayor a 3 caracteres y menor a 100");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public void setTelefono(int telefono) throws ValidacionException {
        String tel = String.valueOf(telefono);
        if(tel.length() != 9 || !tel.startsWith("9")) {
            throw new ValidacionException("el telefono debe tener el formato 9XXXXXXXX");
        }
        this.telefono = telefono;
    }

    public void setEmail(String email) throws ValidacionException {
        if (email == null || email.trim().isEmpty()){
            throw new ValidacionException("El email no puede estar vacio");
        }
        String em = email.trim();
        if (!em.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new ValidacionException("Formato de email inválido.");
        }
        this.email = em.toLowerCase();
    }

    //constructor

    public Cliente(String rut, String nombreCompleto, int telefono, String email) throws ValidacionException {
        this.setRut(rut);
        this.setNombreCompleto(nombreCompleto);
        this.setTelefono(telefono);
        this.setEmail(email);
    }

    @Override
    public String toString() {
        return "Cliente: " +
                "rut= " + rut +
                ", nombreCompleto='" + nombreCompleto;
    }
}
