import javax.swing.JOptionPane;

public class Estudiante {
    private String nombre;
    private double nota1;
    private double nota2;
    private double nota3;
    private double promedio;

    public Estudiante(String nombre, double nota1, double nota2, double nota3) {
        this.nombre = nombre;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
        this.promedio = calcularPromedio();
    }

    private double calcularPromedio() {
        return (nota1 + nota2 + nota3) / 3.0;
    }

    public void verificarEstado() {
        String mensaje = "Estudiante: " + nombre + "\nPromedio: " + String.format("%.2f", promedio) + "\n";

        if (promedio < 3.0) {
            mensaje += "Estado: EN RIESGO ACADÉMICO ❌ (No pasa)";
            JOptionPane.showMessageDialog(null, mensaje, "Alerta Académica", JOptionPane.WARNING_MESSAGE);
        } else {
            mensaje += "Estado: Aprobado  (Sí pasa)";
            JOptionPane.showMessageDialog(null, mensaje, "Estado Académico", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del estudiante:");

        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota 1:"));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota 2:"));
        double n3 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota 3:"));

        Estudiante estudiante = new Estudiante(nombre, n1, n2, n3);
        estudiante.verificarEstado();
    }
}

