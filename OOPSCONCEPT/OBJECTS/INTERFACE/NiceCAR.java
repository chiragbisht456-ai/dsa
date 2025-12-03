package OOPSCONCEPT.OBJECTS.INTERFACE;

public class NiceCAR {

      private Engine engine ;
      private  Media player = new CDplayer();

    public NiceCAR(){
        engine = new Powerengine();
    }


    public NiceCAR(Engine engine) {
        this.engine = engine;
    }

    public void start(){
        engine.start();

    }
    public void stop(){
        engine.stop();
    }
    public void startMUSIC(){
        player.start();
    }
    public void stopmusic(){
        engine.start();
    }

    public void  upgradeengine( ){
        this.engine = new Eletricengine() ;
    }

}
