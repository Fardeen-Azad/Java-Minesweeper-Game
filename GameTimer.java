import javax.swing.Timer;


public class GameTimer {


    private Timer timer;

    private int seconds;

    private Runnable updateFunction;



    public GameTimer(Runnable updateFunction) {

        this.updateFunction = updateFunction;

        seconds = 0;


        timer = new Timer(1000, e -> {

            seconds++;

            updateFunction.run();

        });

    }



    public void start() {

        timer.start();

    }



    public void stop() {

        timer.stop();

    }



    public void reset() {

        timer.stop();

        seconds = 0;

    }



    public int getSeconds() {

        return seconds;

    }

}