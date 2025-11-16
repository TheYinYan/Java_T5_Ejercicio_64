public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        do {
            try {
                boolean quedarse = false;
                int altura = 3;
                int ancho = 6;
                do {

                    for (int i = 1; i <= altura; i++) {
                        for (int j = 1; j <= ancho; j++) {
                            System.out.print((i == 1 || i == altura || j == 1 || j == ancho) ? "*" : " ");
                        }
                        System.out.println();
                    }
                    System.out.println("""
                            1. Agrandarlo
                            2. Achicarlo
                            3. Cambiar la orientación
                            4. Salir
                            """);
                    int opcion = Integer
                            .parseInt(System.console().readLine("Indique qué quiere hacer con el rectángulo: "));
                    switch (opcion) {
                        case 1:
                            altura++;
                            ancho++;
                            break;
                        case 2:
                            altura--;
                            ancho--;
                            if (ancho < 2)
                                ancho = 2;
                            if (altura < 2)
                                altura = 2;
                            break;
                        case 3:
                            int aux = altura;
                            altura = ancho;
                            ancho = aux;
                            break;
                        case 4:
                            quedarse = true;
                            break;
                    }
                } while (!quedarse);
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero entero");
                correcto = false;
            } catch (Exception e) {
                System.out.println("Error inesperado");
                correcto = false;
            }
        } while (!correcto);
    }
}
