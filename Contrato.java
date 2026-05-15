public class Contrato {
    String idContrato;
    String cedulaPersona;
    String cargo;
    double salario;
    boolean activo;

    Contrato(
    String idContrato,
    String cedulaPersona,
    String cargo,
    double salario,
    boolean activo
    ) {

        this.idContrato = idContrato;
        this.cedulaPersona = cedulaPersona;
        this.cargo = cargo;
        this.salario = salario;
        this.activo = activo;
    }

    public void mostrarContrato() {

        System.out.println("ID contrato: " + idContrato);
        System.out.println("Cedula persona: " + cedulaPersona);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salario: " + salario);
        System.out.println("Activo: " + activo);

        System.out.println("----------------------");
    }
}
