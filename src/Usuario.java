import java.util.Scanner;

public class Usuario {
int id;
int correo;
int nombre;
int direccion;
int telefono;
int rol;

public Usuario() {
    System.out.println("1. Ingrese su ID");
    System.out.println("2. Ingrese su Correo");
    System.out.println("3. Ingrese su Nombre");
    System.out.println("4. Ingrese su Direccion");
    System.out.println("5. Ingrese su Telefono");
    System.out.println("6. Ingrese su Rol");
    System.out.println("7. Salir");

    switch (Usuario){
        case 1:
            System.out.println("Ingrese su ID");
            Scanner sc = new Scanner(System.in);
            id = sc.nextInt();
            break;
            case 2:
                System.out.println("Ingrese su Correo");
                break;
                case 3:
                    System.out.println("Ingrese su Nombre");
                    break;
                    case 4:
                        System.out.println("Ingrese su Direccion");
                        break;
                        case 5:
                            System.out.println("Ingrese su Telefono");
                            break;
                            case 6:
                                System.out.println("Ingrese su Rol");
                                break;
                                case 7:
                                    System.out.println("Salir");
                                    break;
                                    default:
    }
}
}
