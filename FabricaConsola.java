class FabricaConsola implements FabricaAbstracta {
    @Override
    public Entrada crearEntrada() {
        return new ConsolaEntrada();
    }

    @Override
    public Salida crearSalida() {
        return new ConsolaSalida();
    }
}
