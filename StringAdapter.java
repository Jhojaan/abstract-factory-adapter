class StringAdapter implements DataAdapter {
    @Override
    public Object fromString(String dato) {
        return dato; // No se transforma
    }

    @Override
    public String toString(Object dato) {
        return (String) dato;
    }
}
