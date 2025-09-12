
/**
 * Write a description of class TuneCreator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TuneCreator
{
    // instance variables - replace the example below with your own
    private MidiPlayer player;

    /**
     * Constructor for objects of class TuneCreator
     */
    public TuneCreator()
    {
        // initialise instance variables
        player = new MidiPlayer();
    }
    
    public MidiPlayer getMidiPlayer() 
    {
        return player;
    }

    /**
     * 
     *
     */
    public void CreateAndPlay()
    {
        SimpleTune tune = new SimpleTune();
        tune.addNote("C", 10);
        tune.addNote("A", 10);
        tune.addNote("C", 10);
        tune.addNote("E", 10);
        tune.addNote("A", 10);
        tune.addNote("D", 10);
        player.playTune(tune);
    }
}
