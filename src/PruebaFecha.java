public class PruebaFecha {

    public static void main(String[] args) {

        Fecha fecha = new Fecha(5, 16, 2026);

        System.out.print("La fecha es: ");
        fecha.mostrarFecha();


        fecha.setMes(12);
        fecha.setDia(25);
        fecha.setAnio(2024);

        System.out.print("Fecha modificada: ");
        fecha.mostrarFecha();
    }
}