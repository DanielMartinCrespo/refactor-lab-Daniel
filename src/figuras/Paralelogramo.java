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

        double per = getPer();
        System.out.println("Perímetro: " + per);

        double area = getArea();
        System.out.println("Área: " + area);
    }

    private double getArea() {
        double area = base * altura;
        return area;
    }

    private double getPer() {
        return (base * 2) + (altura * 2);
    }

    public boolean compararTamanyo(Paralelogramo paral, boolean exactitud) {
        if (exactitud) {
            return this.base == paral.base && this.altura == paral.altura;
        } else {
            return Math.abs(this.base - paral.base) < 1 &&
                    Math.abs(this.altura - paral.altura) < 1;
        }
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
}
