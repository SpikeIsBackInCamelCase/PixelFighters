package Computer;;

public class GameMaster {
    public static void startGame(){
    }
    //TODOUNIMPLEMENTED MATHOD
}
class Setting{
    static Setting[] settings=new Setting[10];
    String id;
    char type;
    byte magnitude;
    static boolean amISpecial;
    private Setting(String id, char type, byte magnitude){
        this.id=id;
        this.type=type;
        this.magnitude=magnitude;
    }
    public static void displaySettings(){
        for(Setting s:settings){
            System.out.println(s.id+": "+s.magnitude);
        }
    }
    public static void createSettings(String difficulty, boolean tutorial, String name){
        settings[1]=new Setting("Tutorial?",'t',(byte)(tutorial?1:0));
        switch(difficulty){
            case "easy":
                settings[0]=new Setting("Difficulty",'d',(byte)1);
                settings[1].magnitude=1; //! Don't skip tutorials after asking for a free ride
                break;
            case "medium":
                settings[0]=new Setting("Difficulty",'d',(byte)2);
                break;
            case "hard":
                settings[0]=new Setting("Difficulty",'d',(byte)3);
                break;
            case "extreme":
                settings[0]=new Setting("Difficulty",'d',(byte)4);
                settings[1].magnitude=0;//! Tutorials are for wimps
                break;
            default:
                settings[0]=new Setting("Difficulty",'d',(byte)2);
        }
        settings[2]=new Setting(name,'n',(byte)((Math.random()>.001)?6:7));//! Name is stored as string
        amISpecial=(Math.random()<.0001); //! 0.01% chance of being special
    }
    }