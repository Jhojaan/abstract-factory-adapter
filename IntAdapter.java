class IntAdapter implements DataAdapter {
    @Override
    public Object fromString(String dato) {
        return Integer.parseInt(dato);
    }

    @Override
    public String toString(Object dato) {
        return dato.toString();
    }
}
