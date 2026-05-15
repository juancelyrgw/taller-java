public class Persona {

    String name;
    String document_id;
    String date;
    String age;
    String gender;
    String state;
    String rh;
    String phone;
    boolean active;

    Persona(
        String nombre,
        String cedula,
        String fecha,
        String edad,
        String genero,
        String estado,
        String rh,
        String telefono,
        boolean activo
    ) {
        this.name = nombre;
        this.document_id = cedula;
        this.date = fecha;
        this.age = edad;
        this.gender = genero;
        this.state = estado;
        this.rh = rh;
        this.phone = telefono;
        this.active = activo;

    }

    public void mostrarInformacion() {

        System.out.println("Nombre: " + name);
        System.out.println("Cedula: " + document_id);
        System.out.println("Fecha nacimiento: " + date);
        System.out.println("Edad: " + age);
        System.out.println("Genero: " + gender);
        System.out.println("Estado civil: " + state);
        System.out.println("RH: " + rh);
        System.out.println("Telefono: " + phone);
        System.out.println("Activo: " + active);
        System.out.println("----------------");

    }
}