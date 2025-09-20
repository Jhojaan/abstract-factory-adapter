class FrameEntrada implements Entrada {
    @Override
    public String ingresarDatos() {
        return javax.swing.JOptionPane.showInputDialog("Ingrese dato (Frame):");
    }
}
