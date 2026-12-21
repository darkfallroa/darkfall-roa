// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.util.List;

public class kn {
    private static kn qF = null;
    private List qG = kvs.cgD();

    private kn() {
    }

    public static kn gV() {
        if (qF == null) {
            qF = new kn();
        }
        return qF;
    }

    public void a(acx acx2) {
        this.qG.add(acx2);
    }

    public void b(acx acx2) {
        boolean bl2 = this.qG.remove(acx2);
    }

    public boolean a(String string, String string2, double d2) {
        Cloneable cloneable2;
        acx acx2 = null;
        for (Cloneable cloneable2 : this.qG) {
            if (!((acx)cloneable2).sY().getFileName().toLowerCase().contains(string.toLowerCase())) continue;
            acx2 = cloneable2;
            break;
        }
        if (acx2 == null) {
            dkh.c(5, "SFAnimationDistanceTimerSupremeCommander", "modifyDeltaTimePrUnit() Could not find the mesh substring: " + string);
            return false;
        }
        dkh.c(0, "SFAnimationDistanceTimerSupremeCommander", "modifyDeltaTimePrUnit() Found mesh: " + acx2.sY().getFileName());
        string2 = string2.toLowerCase();
        if (acx2.sZ().containsKey(string2)) {
            dkh.c(0, "SFAnimationDistanceTimerSupremeCommander", "modifyDeltaTimePrUnit() Found already registered set!");
            cuh cuh2 = (cuh)acx2.sZ().get(string2);
            assert (cuh2 != null);
            cuh2.I(d2);
            return true;
        }
        int n2 = byg.eL(string2);
        if (n2 < 0) {
            dkh.c(5, "SFAnimationDistanceTimerSupremeCommander", "modifyDeltaTimePrUnit() NOT a valid setname: " + string2);
            return false;
        }
        cloneable2 = new cuh();
        ((cuh)cloneable2).gP(0);
        ((cuh)cloneable2).dI(string2);
        ((cuh)cloneable2).I(d2);
        acx2.sZ().put(string2, cloneable2);
        return true;
    }

    public void gW() {
        Object object2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BEGIN ANIMATIONDISTANCETIMERLIST\n\n");
        for (Object object2 : this.qG) {
            dkh.c(0, "SFAnimationDistanceTimerSupremeCommander", "printAllTimers() MESH NAME: " + ((acx)object2).sY().getFileName());
            stringBuilder.append("\nMeshName: ");
            stringBuilder.append(((acx)object2).sY().getFileName());
            stringBuilder.append("\n\n");
            for (cuh cuh2 : ((acx)object2).sZ().values()) {
                dkh.c(0, "SFAnimationDistanceTimerSupremeCommander", "printAllTimers() SETNAME : " + cuh2.Lv());
                dkh.c(0, "SFAnimationDistanceTimerSupremeCommander", "printAllTimers() DELTATIME: " + cuh2.Id());
                stringBuilder.append("SetName: ");
                stringBuilder.append(cuh2.Lv());
                stringBuilder.append("\nDeltaTime:      ");
                stringBuilder.append(cuh2.Id());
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

