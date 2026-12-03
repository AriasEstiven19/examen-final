package modelo;

public class Predio {
    private String id;
    private String propietario;
    private String direccion;
    private double area;
    private double avaluo;

    public Predio(String id, String propietario, String direccion, double area, double avaluo) {
        this.id = id;
        this.propietario = propietario;
        this.direccion = direccion;
        this.area = area;
        this.avaluo = avaluo;
    }

    public String getId() { return id; }
    public String getPropietario() { return propietario; }
    public String getDireccion() { return direccion; }
    public double getArea() { return area; }
    public double getAvaluo() { return avaluo; }

    @Override
    public String toString() {
        return String.format("ID: %s | Propietario: %s | Dirección: %s | Área: %.2f m² | Avalúo: $%.2f",
                id, propietario, direccion, area, avaluo);
    }
}
