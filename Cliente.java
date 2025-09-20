class Cliente {
    private FabricaAbstracta fabrica;
    private Entrada entrada;
    private Salida salida;
    private DataAdapter adapter;

    public void mostrarMenu() {
        System.out.println("=== MENU ===");
        System.out.println("1. Consola");
        System.out.println("2. Frame");
    }

    public void seleccionarFabrica() {
        System.out.print("Seleccione fábrica (1=Consola, 2=Frame): ");
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int opcion = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        if (opcion == 1) {
            fabrica = new FabricaConsola();
        } else {
            fabrica = new FabricaFrame();
        }

        entrada = fabrica.crearEntrada();
        salida = fabrica.crearSalida();
    }

    public void seleccionarAdapter() {
        System.out.print("Seleccione adapter (1=String, 2=Int): ");
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int opcion = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        if (opcion == 1) {
            adapter = new StringAdapter();
        } else {
            adapter = new IntAdapter();
        }
    }

    public void ejecutar() {
        String datoIngresado = entrada.ingresarDatos();
        Object convertido = adapter.fromString(datoIngresado);
        String paraMostrar = adapter.toString(convertido);
        salida.mostrarDatos(paraMostrar);
    }

    public static void main(String[] args) {
        Cliente cliente = new Cliente();
        cliente.mostrarMenu();
        cliente.seleccionarFabrica();
        cliente.seleccionarAdapter();
        cliente.ejecutar();
    }
}
