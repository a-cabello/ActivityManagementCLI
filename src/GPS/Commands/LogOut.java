package GPS.Commands;

import GPS.Error;
import GPS.Prompt;
import GPS.SocialManager;

public class LogOut extends Command {
    public LogOut(SocialManager socialManager, Prompt prompt) {
        super("logout", 0,socialManager, prompt);
    }

    @Override
    public boolean parse(String command) {
        return command.equals(name);
    }
    @Override
    public boolean checkParams (String command){
        return true;
    }

    @Override
    public void execute(){
        Error error = socialManager.logOut();
        if(error.isNull()){
            this.updatePath();
        }
        error.writeln();

    }
    public void updatePath(){
        this.prompt.changePath("gps>");
    }

}