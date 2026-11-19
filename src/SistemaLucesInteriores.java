public class SistemaLucesInteriores implements ObservadorLuz {
    private String zona;
    public SistemaLucesInteriores(String zona){
        this.zona = zona;
    }
    @Override
    public void actualizar(int nivelLuz){
        //Respuesta eléctrica: atenúa o apaga las luces cuando hay mucha luz natural
        if(nivelLuz >= 70){
            System.out.println("Luces Interiores (" +zona+ "): Apagando luces para aprovechar la luz solar.");
        }else if(nivelLuz >= 35){
            System.out.println("Luces Interiores (" +zona+ "): Atenuando intensidad al 40%.");
        }else{
            System.out.println("Luces Interiores (" +zona+ "): Encendiendo luces al 100%.");
        }
    }
}