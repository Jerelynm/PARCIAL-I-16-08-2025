import java.util.ArrayList;
import java.util.Scanner;
import java.util.Scanner;

public class MENU {
   private ArrayList<Usuario> usuarios;
   private ArrayList<TipoDiagnostico>tipoDiagnosticos;
   private ArrayList<Paciente>pacientes;
   private ArrayList<Enfermedades> Enfermedades;
   public MENU() {
       usuarios = new ArrayList<>();
       tipoDiagnosticos = new ArrayList<>();
       pacientes = new ArrayList<>();
       Enfermedades = new ArrayList<>();
   }
   public void mostrarMenu() {
       Scanner sc = new Scanner(System.in);
       while (true){
           System.out.println("\n Menu ");
           System.out.println("Elige una opcion: ");
           System.out.println("1. Registrar Usuario");
           System.out.println("2. Registrar Tipo de Diagnostico");
           System.out.println("3. Registrar Paciente");
           System.out.println("4. Registrar Enfermedades");
           System.out.println("5. Salir");
           int opc=sc.nextInt();

           switch (opc) {
               case 1:
                   mostrar(scanner);
                   break;
           }
       }
   }
}
