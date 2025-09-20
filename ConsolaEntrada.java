class ConsolaEntrada implements Entrada {
    @Override
    public String ingresarDatos() {
        System.out.print("Ingrese dato por consola: ");
        java.util.Scanner sc = new java.util.Scanner(System.in);
        return sc.nextLine();
    }
}
