import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ConsultaMoneda consulta = new ConsultaMoneda();
        int opc = 1;
        System.out.println("Bienvenido al conversor de moneda");
        String Menu = """
                ***Acontinuacion, te compartimos los valores para el tipo de moneda validos:***
                USD ==> Dolar
                CHF ==> Franco Suizo
                BRL ==> Real Brasileño
                MXN ==> Peso Mexicano
                COP ==> Peso Colombiano
                EUR ==> Euro
                ARS ==> Peso Argentino
                GBP ==> Libra Esterlina
                ******************************************************************************
                """;

        while(opc == 1) {
            System.out.println("¿Que deseas hacer?");
            System.out.println("Oprime \n1.- Para convertir una moneda \n0.- Para salir");
            opc = scanner.nextInt();
            scanner.nextLine();
            switch (opc) {
                case 0:
                    System.out.println("Saliendo de la aplicacion...");
                    break;
                case 1:
                    System.out.println(Menu);

                    try {
                        System.out.println("Coloca la moneda base:");
                        var MonedaBase = scanner.nextLine();

                        System.out.println("Coloca la moneda a la cual quieres convertir:");
                        var MonedaDestino = scanner.nextLine();

                        System.out.println("Coloca la cantidad a convertir:");
                        var cantidad = scanner.nextLine();
                        MonedaConvertida moneda = consulta.Conversion(MonedaBase, MonedaDestino, Double.parseDouble(cantidad));
                        System.out.println(moneda);
                    } catch (RuntimeException e) {
                        System.out.println(e.getMessage());
                        System.out.println("Finalizando...");

                    }
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;

            }
        }
    }
}