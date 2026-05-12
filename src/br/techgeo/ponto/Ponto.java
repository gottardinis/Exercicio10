package br.techgeo.ponto;

public class Ponto {
    private int coordenadasX;
    private int CoordenadasY;

    public Ponto(int coordenadasX, int coordenadasY) {
        this.coordenadasX = coordenadasX;
        CoordenadasY = coordenadasY;
    }

    public int getCoordenadasX() {
        return coordenadasX;
    }

    public int getCoordenadasY() {
        return CoordenadasY;
    }

    public void setCoordenadasX(int coordenadasX) {
        this.coordenadasX = coordenadasX;
    }

    public void setCoordenadasY(int coordenadasY) {
        CoordenadasY = coordenadasY;
    }

    @Override
    public String toString() {
        return "Ponto (" +  ") coordenadasX -> " + coordenadasX + " //  CoordenadasY -> " + CoordenadasY;
    }
}
