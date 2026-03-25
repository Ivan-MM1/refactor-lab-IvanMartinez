package App;

import figuras.Paralelogramo;

public class AppRectangulo {

    public static void main(String[] args) {

        Paralelogramo para1 = new Paralelogramo(10.5, 20.3);
        Paralelogramo para2 = new Paralelogramo(11.1, 19.7);
        Paralelogramo para3 = new Paralelogramo(10.5, 20.3);

        para1.mostrar();
        para2.mostrar();
        para3.mostrar();

        if (para1.compararTamnyo(para3, true)) {
            System.out.println("r1 y r3 son iguales (exactos)");
        }

        if (para1.compararTamnyo(para2, false)) {
            System.out.println("r1 y r2 son aproximadamente iguales");
        }
    }
}
