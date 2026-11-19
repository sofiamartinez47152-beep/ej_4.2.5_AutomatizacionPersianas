import java.util.ArrayList;
import java.util.List;

public class SensorFotoelectrico{
    private String ubicacion;
    private int nivelLuzActual;
    //Lista genérica de actuadores: el sensor no conoce los detalles de las persianas ni de las luces
    private List<ObservadorLuz> dispositivos;
    public SensorFotoelectrico(String ubicacion){
        this.ubicacion = ubicacion;
        this.nivelLuzActual = 0;
        this.dispositivos = new ArrayList<>();
    }
    public void suscribir(ObservadorLuz dispositivo){
        if(dispositivo != null && !dispositivos.contains(dispositivo)){
            dispositivos.add(dispositivo);
        }
    }
    public void desuscribir(ObservadorLuz dispositivo){
        dispositivos.remove(dispositivo);
    }
    //Avisa a todos los dispositivos conectados con el nuevo nivel de luminosidad
    private void notificar(){
        for(ObservadorLuz dispositivo : new ArrayList<>(dispositivos)){
            dispositivo.actualizar(nivelLuzActual);
        }
    }
    //Simula un cambio en la intensidad de luz solar exterior
    public void reportarLuminosidad(int nuevoNivel){
        //Me aseguro de que el porcentaje esté entre 0 y 100
        if(nuevoNivel < 0 || nuevoNivel > 100) {
            return;
        }
        this.nivelLuzActual = nuevoNivel;
        System.out.println("\n[Sensor " +ubicacion+ "] Luminosidad exterior: " +nivelLuzActual+ "%");
        notificar();
    }
}