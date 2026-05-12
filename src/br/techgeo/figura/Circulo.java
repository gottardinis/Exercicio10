package br.techgeo.figura;

import br.techgeo.ponto.Ponto;

public class Circulo extends Figura {
    private double raio;
    private Ponto ponto;

    public Circulo(Ponto ponto, double raio ) {
        this.raio = raio;
        this.ponto = ponto;
    }

    public double getRaio() {
        return raio;
    }

    public Ponto getPonto() {
        return ponto;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public void setPonto(Ponto ponto) {
        this.ponto = ponto;
    }

    public double calcularArea (){
        double area;
        return area = Math.PI * (raio * raio);
    }

    @Override
    public String toString() {
        return "Circulo (" +  ") raio -> " + raio + " // ponto -> " + ponto;
    }

}
