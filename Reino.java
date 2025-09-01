public class Reino {
    private String nombrePersonaje;
    private String secreto;
    private Long fuerza;
    private Long inteligencia;
    private String habilidad;

    public Reino(String nombrePersonaje, String secreto, Long fuerza, Long inteligencia, String habilidad) {
        this.nombrePersonaje = nombrePersonaje;
        this.secreto = secreto;
        this.fuerza = fuerza;
        this.inteligencia = inteligencia;
        this.habilidad = habilidad;
    }

    public String getNombrePersonaje() {
        return nombrePersonaje;
    }

    public void setNombrePersonaje(String nombrePersonaje) {
        this.nombrePersonaje = nombrePersonaje;
    }

    public String getSecreto() {
        return secreto;
    }

    public void setSecreto(String secreto) {
        this.secreto = secreto;
    }

    public Long getFuerza() {
        return fuerza;
    }

    public void setFuerza(Long fuerza) {
        this.fuerza = fuerza;
    }

    public Long getinteligencia() {
        return inteligencia;
    }

    public void setinteligencia(Long inteligencia) {
        this.inteligencia = inteligencia;
    }

    public String getHabilidad() {
        return habilidad;
    }

    public void setHabilidad(String habilidad) {
        this.habilidad = habilidad;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombrePersonaje + "\n Secreto: " + secreto + "\n Fuerza: " + fuerza + "\n Inrwligwncia: " + inteligencia + "\n habilidad: " + habilidad);
    }
}