class FabricaFrame implements FabricaAbstracta {
    @Override
    public Entrada crearEntrada() {
        return new FrameEntrada();
    }

    @Override
    public Salida crearSalida() {
        return new FrameSalida();
    }
}
