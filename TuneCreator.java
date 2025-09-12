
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
        tune.addNote("E4", 2);
        tune.addNote("E4", 2);
        tune.addNote("E4", 2);
        tune.addNote("C4", 2);
        tune.addNote("E4", 2);
        tune.addNote("G4", 3);
        tune.addNote("G3", 3);
        tune.addNote("C4", 2);
        tune.addNote("G3", 2);
        tune.addNote("E3", 2);
        tune.addNote("A3", 2);
        tune.addNote("B3", 3);
        tune.addNote("A#3", 2);
        tune.addNote("A3", 2);
        tune.addNote("G3", 2);
        tune.addNote("E4", 2);
        tune.addNote("G4", 2);
        tune.addNote("A4", 3);
        tune.addNote("F4", 2);
        tune.addNote("G4", 2);
        tune.addNote("E4", 2);
        tune.addNote("C4", 2);
        tune.addNote("D4", 3);
        tune.addNote("B3", 3);
        tune.addNote("E4", 2);
        tune.addNote("C4", 2);
        tune.addNote("E4", 2);
        tune.addNote("G4", 2);
        tune.addNote("B4", 2);
        tune.addNote("C5", 2);
        tune.addNote("E4", 2);
        tune.addNote("C4", 2);
        tune.addNote("E4", 2);
        tune.addNote("G4", 2);
        tune.addNote("B4", 2);
        tune.addNote("C5", 2);
        tune.addNote("E4", 2);
        tune.addNote("C4", 2);
        tune.addNote("E4", 2);
        tune.addNote("D4", 2);
        tune.addNote("F4", 2);
        tune.addNote("D4", 2);
        tune.addNote("F4", 2);
        tune.addNote("E4", 3);
        player.playTune(tune);
    }
}
