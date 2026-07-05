import javax.swing.JOptionPane;

public class Reserva {
    private String nombreCliente;
    private String fechaReserva;
    private int numeroPersonas;

    public Reserva(String nombreCliente, String fechaReserva, int numeroPersonas) {
        this.nombreCliente = nombreCliente;
        this.fechaReserva = fechaReserva;
        this.numeroPersonas = numeroPersonas;
    }

    public void calcularCostoTotal() {
        double costoBasePersona = 200000;
        double costoBaseTotal = numeroPersonas * costoBasePersona;
        double cargosAdicionales = 0;

        // Selección de adicionales mediante ventanas de confirmación (Sí/No)
        int quiereVino = JOptionPane.showConfirmDialog(null, "¿Desea incluir Vino ($20.000)?", "Adicionales", JOptionPane.YES_NO_OPTION);
        if (quiereVino == JOptionPane.YES_OPTION) {
            cargosAdicionales += 20000;
        }

        int quiereChampana = JOptionPane.showConfirmDialog(null, "¿Desea incluir Champaña ($60.000)?", "Adicionales", JOptionPane.YES_NO_OPTION);
        if (quiereChampana == JOptionPane.YES_OPTION) {
            cargosAdicionales += 60000;
        }

        int quiereCharcuteria = JOptionPane.showConfirmDialog(null, "¿Desea incluir Charcutería ($40.000)?", "Adicionales", JOptionPane.YES_NO_OPTION);
        if (quiereCharcuteria == JOptionPane.YES_OPTION) {
            cargosAdicionales += 40000;
        }

        double costoFinal = costoBaseTotal + cargosAdicionales;

        String factura = "--- Detalles de la Reserva ---\n" +
                "Cliente: " + nombreCliente + "\n" +
                "Fecha: " + fechaReserva + "\n" +
                "Personas: " + numeroPersonas + "\n" +
                "Costo Base: $" + costoBaseTotal + "\n" +
                "Cargos Adicionales: $" + cargosAdicionales + "\n" +
                "Total a Pagar: $" + costoFinal;

        JOptionPane.showMessageDialog(null, factura, "Resumen de Reserva", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        String cliente = JOptionPane.showInputDialog("Nombre del cliente:");
        String fecha = JOptionPane.showInputDialog("Fecha de la reserva (DD/MM/AAAA):");
        int personas = Integer.parseInt(JOptionPane.showInputDialog("Número de personas:"));

        Reserva reserva = new Reserva(cliente, fecha, personas);
        reserva.calcularCostoTotal();
    }
}

