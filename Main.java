import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Persona> personas = new ArrayList<>();
    static ArrayList<Contrato> contratos = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while(true) {

            System.out.println(" < Menú Principal >");
            System.out.println("1. Operaciones personas");
            System.out.println("2. Operaciones contratos");
            System.out.println("0. Salir");

            int opcionPrincipal = sc.nextInt();
            sc.nextLine();

            switch(opcionPrincipal) {

                case 1:
                    menuPersonas();
                    break;

                case 2:
                    menuContratos();
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    return;

                default:
                    System.out.println("Opcion invalida");
            }
        }
    }

   

    public static void menuPersonas() {

        while(true) {

            System.out.println("< Persona >");
            System.out.println("1. Crear persona");
            System.out.println("2. Buscar persona por cédula");
            System.out.println("3. Mostrar todas");
            System.out.println("4. Mostrar activas");
            System.out.println("5. Mostrar inactivas");
            System.out.println("0. Volver");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion) {

                case 1:
                    crearPersona();
                    break;

                case 2:
                    buscarPersona();
                    break;

                case 3:
                    mostrarTodas();
                    break;

                case 4:
                    mostrarActivas();
                    break;

                case 5:
                    mostrarInactivas();
                    break;

                case 0:
                    return;

                default:
                    System.out.println(" < Opcion inválida >");
            }
        }
    }

    

    public static void menuContratos() {

        while(true) {

            System.out.println(" < Contratos > ");
            System.out.println("1. Crear contrato");
            System.out.println("2. Ver contrato");
            System.out.println("3. Ver todos los contratos");
            System.out.println("0. Volver");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion) {

                case 1:
                    crearContrato();
                    break;

                case 2:
                    buscarContrato();
                    break;

                case 3:
                    mostrarContratos();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Opcion invalida");
            }
        }
    }

    
    public static void crearPersona() {

        System.out.println("Nombre:");
        String nombre = sc.nextLine();

        System.out.println("Cedula:");
        String cedula = sc.nextLine();

        System.out.println("Fecha nacimiento:");
        String fecha = sc.nextLine();

        System.out.println("Edad:");
        String edad = sc.nextLine();

        System.out.println("Genero:");
        String genero = sc.nextLine();

        System.out.println("Estado civil:");
        String estado = sc.nextLine();

        System.out.println("RH:");
        String rh = sc.nextLine();

        System.out.println("Telefono:");
        String telefono = sc.nextLine();

        System.out.println("Activo true/false:");
        boolean activo = sc.nextBoolean();
        sc.nextLine();

        Persona nueva = new Persona(
            nombre,
            cedula,
            fecha,
            edad,
            genero,
            estado,
            rh,
            telefono,
            activo
        );

        personas.add(nueva);

        System.out.println("Persona guardada");
    }

    public static void buscarPersona() {

        System.out.println("Ingrese cedula:");
        String cedula = sc.nextLine();

        for(Persona p : personas) {

            if(p.document_id.equals(cedula)) {

                p.mostrarInformacion();
                return;
            }
        }

        System.out.println("Persona no encontrada");
    }

    public static void mostrarTodas() {

        for(Persona p : personas) {

            p.mostrarInformacion();
        }
    }

    public static void mostrarActivas() {

        for(Persona p : personas) {

            if(p.active) {

                p.mostrarInformacion();
            }
        }
    }

    public static void mostrarInactivas() {

        for(Persona p : personas) {

            if(!p.active) {

                p.mostrarInformacion();
            }
        }
    }

    

    public static void crearContrato() {

        System.out.println("Cédula de la persona:");
        String cedula = sc.nextLine();

        Persona encontrada = null;

        for(Persona p : personas) {

            if(p.document_id.equals(cedula)) {

                encontrada = p;
                break;
            }
        }

        if(encontrada == null) {

            System.out.println("La persona no existe");
            return;
        }

        System.out.println("ID contrato:");
        String id = sc.nextLine();

        System.out.println("Cargo:");
        String cargo = sc.nextLine();

        System.out.println("Salario:");
        double salario = sc.nextDouble();
        sc.nextLine();

        Contrato contrato = new Contrato(
            id,
            cedula,
            cargo,
            salario,
            true
        );

        contratos.add(contrato);

        System.out.println("Contrato creado");
    }

    public static void buscarContrato() {

        System.out.println("Ingrese ID contrato:");
        String id = sc.nextLine();

        for(Contrato c : contratos) {

            if(c.idContrato.equals(id)) {

                c.mostrarContrato();
                return;
            }
        }

        System.out.println("Contrato no encontrado");
    }

    public static void mostrarContratos() {

        for(Contrato c : contratos) {

            c.mostrarContrato();
        }
    }
}