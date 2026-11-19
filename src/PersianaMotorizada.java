public class PersianaMotorizada implements ObservadorLuz{
    private String habitacion;

    public PersianaMotorizada(String habitacion){
        this.habitacion = habitacion;
    }
    @Override
    public void actualizar(int nivelLuz) {
        //Respuesta mecánica según la intensidad del sol
        if(nivelLuz >= 80){
            System.out.println("Persiana (" +habitacion+ "): Sol muy fuerte, cerrando persianas automáticamente.");
        }else if(nivelLuz >= 40){
            System.out.println("Persiana (" +habitacion+ "): Luz moderada, dejando persianas a media altura.");
        }else{
            System.out.println("Persiana (" +habitacion+ "): Poca luz exterior, abriendo persianas por completo.");
        }
    }
}