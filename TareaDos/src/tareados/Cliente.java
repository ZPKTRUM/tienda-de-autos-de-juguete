/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tareados;

/**
 *
 * @author Sergio
 */
public class Cliente {
    private String nombre;
    private String rut;
    private String tipoCompra; // "Vehiculo" o "Accesorio"
    private String vehiculo; // Tipo de vehículo: "Auto", "Moto" o "Camion"
    private String marca; // Marca del vehículo (solo para compras de vehículos)
    private String accesorio; // Tipo de accesorio (solo para compras de accesorios)
    private boolean controlRemoto; // Solo para compras de vehículos
    private int año; // Año del vehículo (solo para compras de vehículos)
    private int cantidad;
    private double total;
    private double importe; // Nuevo atributo para el importe

    // Constructor para vehículos
    public Cliente(String nombre, String rut, String tipoCompra, String vehiculo, String marca, boolean controlRemoto, int año, int cantidad, double total) {
        this.nombre = nombre;
        this.rut = rut;
        this.tipoCompra = tipoCompra;
        this.vehiculo = vehiculo;
        this.marca = marca;
        this.controlRemoto = controlRemoto;
        this.año = año;
        this.cantidad = cantidad;
        this.total = total;
        this.importe = total; // Asignar el total como importe inicial
    }

    // Constructor para accesorios
    public Cliente(String nombre, String rut, String tipoCompra, String accesorio, int cantidad, double total) {
        this.nombre = nombre;
        this.rut = rut;
        this.tipoCompra = tipoCompra;
        this.accesorio = accesorio;
        this.cantidad = cantidad;
        this.total = total;
        this.importe = total; // Asignar el total como importe inicial
    }

    // Getters y setters para todos los atributos
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getTipoCompra() {
        return tipoCompra;
    }

    public void setTipoCompra(String tipoCompra) {
        this.tipoCompra = tipoCompra;
    }

    public String getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(String vehiculo) {
        this.vehiculo = vehiculo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getAccesorio() {
        return accesorio;
    }

    public void setAccesorio(String accesorio) {
        this.accesorio = accesorio;
    }

    public boolean isControlRemoto() {
        return controlRemoto;
    }

    public void setControlRemoto(boolean controlRemoto) {
        this.controlRemoto = controlRemoto;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }
}

