public class Main {
    public static void main(String[] args){
        SensorFotoelectrico sensorExterior = new SensorFotoelectrico("Fachada Norte");
        //Creo los dispositivos actuadores
        ObservadorLuz persianaLiving = new PersianaMotorizada("Living");
        ObservadorLuz lucesLiving = new SistemaLucesInteriores("Living");
        //Los suscribo al sensor fotoeléctrico
        sensorExterior.suscribir(persianaLiving);
        sensorExterior.suscribir(lucesLiving);
        //Simulo distintos momentos del día
        sensorExterior.reportarLuminosidad(90);
        sensorExterior.reportarLuminosidad(50);
        sensorExterior.reportarLuminosidad(15);
    }
}