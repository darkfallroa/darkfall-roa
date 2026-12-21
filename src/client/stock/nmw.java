// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.util.List;

public class nmw {
    private static nmw bufp = null;
    private List bufq = ner.rzo();

    private nmw() {
    }

    public static nmw snj() {
        if (bufp == null) {
            bufp = new nmw();
        }
        return bufp;
    }

    public void aac(nmv nmv2) {
        this.bufq.add(nmv2);
    }

    public void aad(nmv nmv2) {
        boolean bl = this.bufq.remove(nmv2);
    }

    public boolean aab(String string, String string2, double d) {
        Cloneable cloneable2;
        nmv nmv2 = null;
        for (Cloneable cloneable2 : this.bufq) {
            if (!((nmv)cloneable2).snh().getFileName().toLowerCase().contains(string.toLowerCase())) continue;
            nmv2 = cloneable2;
            break;
        }
        if (nmv2 == null) {
            nhv.aav(5, "SFAnimationDistanceTimerSupremeCommander", "modifyDeltaTimePrUnit() Could not find the mesh substring: " + string);
            return false;
        }
        nhv.aav(0, "SFAnimationDistanceTimerSupremeCommander", "modifyDeltaTimePrUnit() Found mesh: " + nmv2.snh().getFileName());
        string2 = string2.toLowerCase();
        if (nmv2.sni().containsKey(string2)) {
            nhv.aav(0, "SFAnimationDistanceTimerSupremeCommander", "modifyDeltaTimePrUnit() Found already registered set!");
            nmu nmu2 = (nmu)nmv2.sni().get(string2);
            assert (nmu2 != null);
            nmu2.aif(d);
            return true;
        }
        int n = nnk.btt(string2);
        if (n < 0) {
            nhv.aav(5, "SFAnimationDistanceTimerSupremeCommander", "modifyDeltaTimePrUnit() NOT a valid setname: " + string2);
            return false;
        }
        cloneable2 = new nmu();
        ((nmu)cloneable2).dod(0);
        ((nmu)cloneable2).blt(string2);
        ((nmu)cloneable2).aif(d);
        nmv2.sni().put(string2, cloneable2);
        return true;
    }

    public void snk() {
        Object object2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BEGIN ANIMATIONDISTANCETIMERLIST\n\n");
        for (Object object2 : this.bufq) {
            nhv.aav(0, "SFAnimationDistanceTimerSupremeCommander", "printAllTimers() MESH NAME: " + ((nmv)object2).snh().getFileName());
            stringBuilder.append("\nMeshName: ");
            stringBuilder.append(((nmv)object2).snh().getFileName());
            stringBuilder.append("\n\n");
            for (nmu nmu2 : ((nmv)object2).sni().values()) {
                nhv.aav(0, "SFAnimationDistanceTimerSupremeCommander", "printAllTimers() SETNAME : " + nmu2.ral());
                nhv.aav(0, "SFAnimationDistanceTimerSupremeCommander", "printAllTimers() DELTATIME: " + nmu2.qzs());
                stringBuilder.append("SetName: ");
                stringBuilder.append(nmu2.ral());
                stringBuilder.append("\nDeltaTime:      ");
                stringBuilder.append(nmu2.qzs());
                stringBuilder.append("\n");
            }
            stringBuilder.append("\n\n");
        }
        stringBuilder.append("\n\n");
        stringBuilder.append("END ANIMATIONDISTANCETIMERLIST\n");
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        object2 = new StringSelection(stringBuilder.toString());
        clipboard.setContents((Transferable)object2, null);
    }
}

