
/**
 * Write a description of class Rover here.
 * 
 * @author (Ariel Rodriguez Trejos) 
 * @version (18/03/26)
 */

import java.text.DateFormat; 
import java.text.SimpleDateFormat; 
import java.util.ArrayList; 
import java.util.Date; 
import java.util.List; 
import java.util.Random;

public class Rover
{
    //Atributos
    private String nombre;
    private String codigo;
    private static int cantidadRovers;
    private int posicionInicialX;
    private int posicionInicialY;
    private int posicionActualX;
    private int posicionActualY;
    private double potenciaDisponible;
    private  double potenciaInicial;
    private int maxRecargas;
    private int recargasRealizadas;
    private int contadorDetecciones;
    private ArrayList<ArrayList<String>> mandatosExitosos;
    private ArrayList<ArrayList<String>> mandatosFallidos;
    private double costoMovimiento;
    private double costoDeteccion;

   
    //constructor
    
    public Rover(String pNombre, String pCodigo, double pPotenciaInicial)
    {
        this.nombre = pNombre;
        this.codigo = pCodigo;
        this.posicionInicialX = 0;
        this.posicionInicialY = 0;
        this.posicionActualX = 0;
        this.posicionActualY = 0;
        this.potenciaInicial = pPotenciaInicial;
        this.potenciaDisponible = pPotenciaInicial;
        this.maxRecargas = 5;
        this.recargasRealizadas = 0;
        this.contadorDetecciones = 0;
        this.mandatosExitosos = new ArrayList<>();
        this.mandatosFallidos = new ArrayList<>();
        this.costoMovimiento = 0.5;
        this.costoDeteccion = 0.25;
        this.cantidadRovers++;
    }
    
    public Rover(String pNombre, String pCodigo){
        this(pNombre, pCodigo, 100.0);
    
    }
    
    //Metodos
    public void moverAdelante() {
        if (validarPotenciaDisponible()) {
            if (!detectarFugasDeCalor()) {
                posicionActualY++;
                potenciaDisponible -= costoMovimiento;
                agregarMandato("Mover Adelante", "Posible");
            } else {
                agregarMandato("Mover Adelante", "No posible: fuga detectada");
            }
        } else {
            agregarMandato("Mover Adelante", "No posible: potencia insuficiente");
        }
    }
    
    public void moverAtras() {
        if (validarPotenciaDisponible()) {
            if (!detectarFugasDeCalor()) {
                posicionActualY--;
                potenciaDisponible -= costoMovimiento;
                agregarMandato("Mover Atras", "Posible");
            } else {
                agregarMandato("Mover Atras", "No posible: fuga detectada");
            }
        } else {
            agregarMandato("Mover Atras", "No posible: potencia insuficiente");
        }
    }
    
    public void moverDerecha() {
        if (validarPotenciaDisponible()) {
            if (!detectarFugasDeCalor()) {
                posicionActualX++;
                potenciaDisponible -= costoMovimiento;
                agregarMandato("Mover Derecha", "Posible");
            } else {
                agregarMandato("Mover Derecha", "No posible: fuga detectada");
            }
        } else {
            agregarMandato("Mover Derecha", "No posible: potencia insuficiente");
        }
    }
    
    public void moverIzquierda() {
        if (validarPotenciaDisponible()) {
            if (!detectarFugasDeCalor()) {
                posicionActualX--;
                potenciaDisponible -= costoMovimiento;
                agregarMandato("Mover Izquierda", "Posible");
            } else {
                agregarMandato("Mover Izquierda", "No posible: fuga detectada");
            }
        } else {
            agregarMandato("Mover Izquierda", "No posible: potencia insuficiente");
        }
    }
    
    // ===== MÉTODOS PRIVADOS =====

    private boolean detectarFugasDeCalor() {
        contadorDetecciones++;
        potenciaDisponible -= costoDeteccion;
        return Math.random() >= 0.5;
    }
    
    private boolean validarPotenciaDisponible() {
        return potenciaDisponible >= (costoMovimiento + costoDeteccion);
    }
    
    private boolean validarRecarga() {
        return recargasRealizadas < maxRecargas;
    }
    
    // ===== MÉTODO CONOCER POSICIÓN =====
    
    public String conocerPosicion() {
        return "Posicion actual: (" + posicionActualX + ", " + posicionActualY + ")";
    }
    
    // ===== RECARGAR POTENCIA =====
    
    public void recargarPotencia(double pUnidades) {
        if (validarRecarga()) {
            potenciaDisponible += pUnidades;
            recargasRealizadas++;
            agregarMandato("Recarga (" + pUnidades + ")", "Posible");
        } else {
            agregarMandato("Recarga (" + pUnidades + ")", "No posible: recargas agotadas");
        }
    }
    
    // ===== GETTERS =====
    
    public int getPosicionActualX() {
        return posicionActualX;
    }
    
    public int getPosicionActualY() {
        return posicionActualY;
    }
    
    public double getPotenciaDisponible() {
        return potenciaDisponible;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public double getPotencialInicial() {
        return potenciaInicial;
    }
    
    public int getRecargasDisponibles() {
        return maxRecargas - recargasRealizadas;
    }
    
    public int getcontadorDetecciones() {
        return contadorDetecciones;
    }
    
    public ArrayList<ArrayList<String>> getMandatosExitosos() {
        return mandatosExitosos;
    }
    
    public ArrayList<ArrayList<String>> getMandatosFallidos() {
        return mandatosFallidos;
    }
    
    public static int getCantidadRovers() {
        return cantidadRovers;
    }
    
    // ===== GET INFORMACION ROVERS =====
    
    public static String getInformacionRovers() {
        return "Cantidad de Rovers creados: " + cantidadRovers;
    }
    
    public void agregarMandato(String tipo, String estatus) {
        ArrayList<String> mandato = new ArrayList<>();
        mandato.add(tipo);
        mandato.add(estatus);
        mandato.add(java.time.LocalDateTime.now().toString());
        if (estatus.equals("Posible")) {
            mandatosExitosos.add(mandato);
        } else {
            mandatosFallidos.add(mandato);
        }
    }  
}

