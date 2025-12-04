import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GestorPedidos gestor = new GestorPedidos();
        int opcion = 0;
       do{
           System.out.println("Ingrese el item que desee agregar a la orden\n" +
                   "1. Plato de Comida\n" +
                   "2.Bebida\n" +
                   "3.Mostrar lista de items\n" +
                   "4.Conocer total del pedido\n" +
                   "5.Salir");
           opcion = sc.nextInt();
           sc.nextLine();



           switch(opcion){
               case 1:
                   System.out.println("Ingrese el id del plato de comida");
                   String id = sc.nextLine();
                   System.out.println("Ingrese el nombre del plato de comida");
                   String nombre = sc.nextLine();
                   System.out.println("Ingrese el precio del plato de comida");
                   double precio = sc.nextDouble();
                   System.out.println("Ingrese V si es vegetariano o N si no");
                   char esVegetariano = sc.next().charAt(0);
                   boolean vegetariano;

                   if(esVegetariano == 'V'){
                       vegetariano = true;
                   }else{
                       vegetariano = false;
                   }
                   gestor.agregarItem(new PlatoComida(id, nombre, precio, vegetariano));

                   break;

               case 2:
                   System.out.println("Ingrese el id de la bebida");
                   String idB= sc.nextLine();
                   System.out.println("Ingrese el nombre de la bebida");
                   String nombreB = sc.nextLine();
                   System.out.println("Ingrese el precio de la bebida");
                   double precioB = sc.nextDouble();
                   System.out.println("Ingrese el volumen en mililitros de la bebida");
                   int volumen = sc.nextInt();
                   gestor.agregarItem(new Bebida(idB, nombreB, precioB, volumen));
                   break;

               case 3:
                   System.out.println(gestor.mostrarDetallesItems());
                   break;
               case 4:
                   System.out.println("El valor total del pedido es de: " + gestor.calcularValorTotal());
           }
       }while(opcion != 5);

    }
}
