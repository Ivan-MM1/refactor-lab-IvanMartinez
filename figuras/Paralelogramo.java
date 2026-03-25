package figuras;

public class Paralelogramo {
    private double base;
    private double altura;
    private String tipo;

    public Paralelogramo(double a, double b) {
        base = a;
        altura = b;
    }

    

    public void mostrar() {
         tipo = "Rectángulo";
        System.out.println("Tipo: " + tipo);
        System.out.println("Ancho: " + base);
        System.out.println("Alto: " + altura);

        double per = CalcularPerimetro();
        System.out.println("Perímetro: " + per);

        double area = CalcularArea();
        System.out.println("Área: " + area);
    }

    private double CalcularArea() {
        return base * altura;
    }

    private double CalcularPerimetro() {
        return (base * 2) + (altura * 2);
    }

    public boolean compararTamnyo(Paralelogramo r, boolean exacto) {
        if (exacto) {
            return this.base == r.base && this.altura == r.altura;
        } else {
            return Math.abs(this.base - r.base) < 1 &&
                    Math.abs(this.altura - r.altura) < 1;
        }
    }


    public double getAncho() {
        return base;
    }

    public void setAncho(double ancho) {
        this.base = ancho;
    }

    public double getAlto() {
        return altura;
    }

    public void setAlto(double alto) {
        this.altura = alto;
    }
    
    
}
