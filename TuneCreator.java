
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
     * Creates a new tune in SimpleTune which then gets
     * played in MidiPlayer
     */
    public void CreateAndPlay()
    {
        SimpleTune tune = new SimpleTune();
        tune.addNote("F4", 5);
        tune.addNote("F4", 5);
        tune.addNote("F4", 5);
        tune.addNote("G#4", 5);
        tune.addNote("F4", 5);
        tune.addNote("D#4", 5);
        tune.addNote("C#4", 5);
        tune.addNote("F4", 5);
        tune.addNote("F4", 5);
        tune.addNote("F4", 5);
        tune.addNote("G#4", 5);
        tune.addNote("F4", 5);
        tune.addNote("D#4", 5);
        tune.addNote("C#4", 5);
        player.playTune(tune);
    }
}
