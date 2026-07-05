import javax.swing.JOptionPane;

public class Empleado {
    private String nombre;
    private double salario;
    private int experiencia;

    public Empleado(String nombre, double salario, int experiencia) {
        this.nombre = nombre;
        this.salario = salario;
        this.experiencia = experiencia;
    }

    public void aplicarBono() {
        // Por cada año de experiencia se asignan $200.000
        double bonoTotal = experiencia * 200000;

        // Bonos adicionales escalonados por antigüedad
        if (experiencia > 6) {
            bonoTotal += 400000;
        } else if (experiencia > 3) {
            bonoTotal += 300000;
        }

        double salarioActualizado = salario + bonoTotal;

        String mensaje = "--- Resumen de Nómina ---\n" +
                "Empleado: " + nombre + "\n" +
                "Salario Base: $" + salario + "\n" +
                "Años de Experiencia: " + experiencia + "\n" +
                "Bono Asignado: $" + bonoTotal + "\n" +
                "Salario Final: $" + salarioActualizado;

        JOptionPane.showMessageDialog(null, mensaje, "Cálculo de Bono", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del empleado:");
        double salario = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el salario base:"));
        int experiencia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese los años de experiencia:"));

        Empleado empleado = new Empleado(nombre, salario, experiencia);
        empleado.aplicarBono();
    }
}

