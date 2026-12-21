// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;

public class buv
extends bte {
    private int ncl = 0;

    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.naq.get("doit");
        if (string == null) {
            this.akq("Required parameter: doit=true");
            return;
        }
        if (!string.toLowerCase().equals("true")) {
            this.akq("Required parameter: doit=true");
            return;
        }
        this.Active = true;
        gis gis2 = (gis)this.MessageDelegator.aap(7175, this.getGUID(), net.tzr);
        gis2.ajep = true;
        this.MessageDelegator.abc(gis2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7176: {
                this.aab((git)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(git git2) {
        TreeMap treeMap = ner.rzt();
        treeMap.put("SaveResult", git2.agf ? "OK" : "Failed");
        if (git2.fte != null) {
            treeMap.put("Reason", git2.fte);
        }
        this.aal(treeMap);
        this.ezk();
    }
}

