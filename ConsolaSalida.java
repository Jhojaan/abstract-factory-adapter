class ConsolaSalida implements Salida {
    @Override
    public void mostrarDatos(String dato) {
        System.out.println("Salida en consola: " + dato);
    }
}
