package repository;

import model.Empleado;

public class EmpleadoRepository {

    String[][] datosEmpleado = {
        {"1", "mrosales01", "Maria", "Rosales Jimenez", "1", "1"},
        {"2", "jmendoza01", "Juana", "Mendoza Casimiro", "1", "1"},
        {"3", "lcobain01", "Luis", "Cobain Potter", "2", "1"},
        {"4", "jmendoza02", "Julia", "Mendoza Contreras", "2", "0"}
    };

    public String[][] cargarEmpleados() {
        return this.datosEmpleado;
    }

    public void insertarEmpleado(Empleado empleado) {
        if (empleado == null) {
            System.out.println("Error: el empleado no puede ser nulo");
            return;
        }
        String[][] nuevaMatriz = new String[this.datosEmpleado.length + 1][6];

        // Copiar los datos existentes
        for (int i = 0; i < this.datosEmpleado.length; i++) {
            nuevaMatriz[i] = this.datosEmpleado[i];
        }

        // Convertir el objeto Empleado a String[] y agregarlo al final
        nuevaMatriz[this.datosEmpleado.length] = new String[]{
            String.valueOf(empleado.getIdEmpleado()),
            empleado.getCodigo(),
            empleado.getNombre(),
            empleado.getApellido(),
            String.valueOf(empleado.getIdHorario()),
            "1"
        };

        this.datosEmpleado = nuevaMatriz;
    }

    public void guardarEmpleados(String[][] datos) {
        if (datos == null) {
            System.out.println("Error: los datos no pueden ser nulos");
            return;
        }
        this.datosEmpleado = datos;
    }

}
