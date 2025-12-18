import java.util.HashMap;
import java.util.Set;
/**
 * Diese Klasse modelliert R?ume in der Welt von Zuul.
 *
 * Diese Klasse ist Teil der Anwendung "Die Welt von Zuul".
 * "Die Welt von Zuul" ist ein sehr einfaches textbasiertes 
 * Adventure-Game.
 *
 * Ein "src.Raum" repr?sentiert einen Ort in der virtuellen Landschaft des
 * Spiels. Ein src.Raum ist mit anderen R?umen ?ber Ausg?nge verbunden.
 * M?gliche Ausg?nge liegen im Norden, Osten, S?den und Westen.
 * F?r jede Richtung h?lt ein src.Raum eine Referenz auf den
 * benachbarten src.Raum.
 *
 * @author  Michael K?lling und David J. Barnes
 * @version 2016.02.29
 */
public class Raum
{
    private String beschreibung;
    private HashMap<String, Raum> ausgaenge;

    /**
     * Erzeuge einen src.Raum mit einer Beschreibung. Ein src.Raum
     * hat anfangs keine Ausg?nge. Eine Beschreibung hat die Form 
     * "in einer K?che" oder "auf einem Sportplatz".
     * @param beschreibung  die Beschreibung des Raums
     */
    public Raum(String beschreibung) {
        this.beschreibung = beschreibung;
        this.ausgaenge = new HashMap<>();
    }


    public void setzeAusgang(String richtung, Raum raum) {
        ausgaenge.put(richtung, raum);
    }

    /**
     * @return  die Beschreibung dieses Raums
     */
    public String gibBeschreibung()
    {
        return beschreibung;
    }

    public Raum gibAusgang(String richtung) {
        return ausgaenge.get(richtung);
    }
}
 