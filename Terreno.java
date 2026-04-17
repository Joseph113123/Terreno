/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author josed
 */
public class Terreno {
   
    private int numLote;
    private float ancho;
    private float largo;

    // constructor por omisión
    public Terreno() {
        this.numLote = 0;
        this.ancho = 0.0f;
        this.largo = 0.0f;
    }

    // constructor con argumentos
    public Terreno(int numLote, float ancho, float largo) {
        this.numLote = numLote;
        this.ancho = ancho;
        this.largo = largo;
    }

    // constructor copia
    public Terreno(Terreno x) {
        this.numLote = x.numLote;
        this.ancho = x.ancho;
        this.largo = x.largo;
    }

    // getters y setters
    public int getNumLote() {
        return this.numLote;
    }

    public void setNumLote(int numLote) {
        this.numLote = numLote;
    }

    public float getAncho() {
        return this.ancho;
    }

    public void setAncho(float ancho) {
        this.ancho = ancho;
    }

    public float getLargo() {
        return this.largo;
    }

    public void setLargo(float largo) {
        this.largo = largo;
    }

    // métodos de comportamiento
    public float calculaPerimetro() {
        float perimetro = 0.0f;
        perimetro = this.ancho * 2 + this.largo * 2;
        return perimetro;
    }

    public float calculaArea() {
        return this.ancho * this.largo; // aquí faltaba el *
    }

    public void imprimirTerreno() {
        System.out.println("Num. Lote: " + this.numLote);
        System.out.println("Ancho: " + this.ancho);
        System.out.println("Largo: " + this.largo);
        System.out.println("Perímetro del terreno: " + this.calculaPerimetro());
        System.out.println("Área del terreno: " + this.calculaArea());
    }
}
    

