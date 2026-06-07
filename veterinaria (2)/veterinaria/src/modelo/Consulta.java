package modelo;

public class Consulta {
    private String nombreMascota;
    private String fecha;
    private String motivo;
    private String diagnostico;
    private double costo;

    public Consulta(String nombreMascota, String fecha, String motivo,
                    String diagnostico, double costo) {
        this.nombreMascota = nombreMascota;
        this.fecha         = fecha;
        this.motivo        = motivo;
        this.diagnostico   = diagnostico;
        this.costo         = costo;
    }

    public String getNombreMascota() {
        return nombreMascota; }
    public String getFecha() {
        return fecha; }
    public String getMotivo(){
        return motivo; }
    public String getDiagnostico(){
        return diagnostico; }
    public double getCosto(){
        return costo; }

    public void setNombreMascota(String nombreMascota) {
        this.nombreMascota = nombreMascota; }
    public void setFecha(String fecha){
        this.fecha         = fecha; }
    public void setMotivo(String motivo){
        this.motivo        = motivo; }
    public void setDiagnostico(String diagnostico){
        this.diagnostico   = diagnostico; }
    public void setCosto(double costo) {
        this.costo         = costo; }
    @Override
    public String toString() {
        return "Fecha: " + fecha + " | Motivo: " + motivo +
               " | Diagnóstico: " + diagnostico +
               " | Costo: $" + String.format("%.2f", costo);
    }
}
