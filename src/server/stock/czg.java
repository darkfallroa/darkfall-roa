// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JOptionPane;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class czg {
    private String eis = "version.xml";
    private String eit = "SFWorldbuilderVersionFile";
    dkh Ua = dkh.aqz();

    public boolean amE() {
        hhc hhc2 = null;
        String string = System.getProperty("user.dir");
        Document document = null;
        try {
            document = jqv.al(new jtz(".\\worldbuilder\\LatestBuild/" + this.eis));
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
        }
        if (document == null) {
            dkh.c(5, "spenefett.worldbuilder.io.xml.SFWorldbuilderVersionChecker", "checkVersion() : Cannot find SFFile !");
            return false;
        }
        Node node = null;
        Node node2 = jqv.f(this.eit, document);
        if (node2 != null) {
            node = node2;
            hhc2 = jqv.t(document);
        } else {
            dkh.c(5, "spenefett.worldbuilder.io.xml.SFWorldbuilderVersionChecker", "checkVersion : Invalid Version Document");
            System.exit(1);
        }
        if (hhc2 != null) {
            if (!hhc2.equals(act.agV)) {
                JOptionPane.showMessageDialog(null, "Local " + act.agV + " is not the same as remote " + hhc2 + ".\n You must UPGRADE!", "FATAL Version Error", 0);
                System.exit(1);
            }
        } else {
            dkh.c(5, "spenefett.worldbuilder.io.xml.SFWorldbuilderVersionChecker", "checkVersion : Could not parser version node");
            System.exit(1);
        }
        return false;
    }
}

