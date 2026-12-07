
import javax.swing.SwingUtilities;
public class ProjectThread extends Thread {
        private final Game game;
   
    public ProjectThread(Game game) {
        this.game = game;
    }
    public void run(){
         try{
            Thread.sleep(3000);
        }
        catch(Exception e){
            System.out.println(e);
        }
         SwingUtilities.invokeLater(() -> {
            game.showLogin();
        });
    }
}


