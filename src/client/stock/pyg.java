// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JOptionPane;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class pyg {
    private String cbum = "version.xml";
    private String cbun = "SFWorldbuilderVersionFile";
    nhv ajf = nhv.sgx();

    public boolean uha() {
        nmk nmk2 = null;
        String string = System.getProperty("user.dir");
        Document document = null;
        try {
            document = lrq.aan(new lqo(".\\worldbuilder\\LatestBuild/" + this.cbum));
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
        }
        if (document == null) {
            nhv.aav(5, "spenefett.worldbuilder.io.xml.SFWorldbuilderVersionChecker", "checkVersion() : Cannot find SFFile !");
            return false;
        }
        Node node = null;
        Node node2 = lrq.aaa(this.cbun, (Node)document);
        if (node2 != null) {
            node = node2;
            nmk2 = lrq.aab(document);
        } else {
            nhv.aav(5, "spenefett.worldbuilder.io.xml.SFWorldbuilderVersionChecker", "checkVersion : Invalid Version Document");
            System.exit(1);
        }
        if (nmk2 != null) {
            if (!nmk2.equals(SFWorldbuilderGlobals.bvxp)) {
                JOptionPane.showMessageDialog(null, "Local " + String.valueOf(SFWorldbuilderGlobals.bvxp) + " is not the same as remote " + String.valueOf(nmk2) + ".\n You must UPGRADE!", "FATAL Version Error", 0);
                System.exit(1);
            }
        } else {
            nhv.aav(5, "spenefett.worldbuilder.io.xml.SFWorldbuilderVersionChecker", "checkVersion : Could not parser version node");
            System.exit(1);
        }
        return false;
    }
}

