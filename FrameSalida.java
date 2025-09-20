class FrameSalida implements Salida {
    @Override
    public void mostrarDatos(String dato) {
        javax.swing.JOptionPane.showMessageDialog(null, "Salida en Frame: " + dato);
    }
}
