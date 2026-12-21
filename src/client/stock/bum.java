// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class bum
extends bte {
    @Override
    public void initialize() {
        if (!this.naq.containsKey("modifiers_list")) {
            this.akq("Parameter <modifiers_list> is missing!!!");
            return;
        }
        gro gro2 = (gro)this.MessageDelegator.aap(4635, this.GUID, net.aagg);
        gro2.ayp(false);
        gro2.aam(true);
        if (!gro2.aam((String)this.naq.get("modifiers_list"), true)) {
            this.akq("Parameter <modifiers_list> contains invalid entries!!!... use colons to separate name-value pairs... use semi-colons to separate list entries!!!");
            return;
        }
        this.MessageDelegator.abd(gro2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4636: {
                this.aaa((grp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(grp grp2) {
        Map map2 = ner.rzk();
        for (int i = 0; i < grp2.lmn().length; ++i) {
            if (grp2.lmw()[i] > 0) {
                map2.put(grp2.lmn()[i].toString(), "Failed to be set, on " + Integer.toString(grp2.lmw()[i]) + " server" + (grp2.lmw()[i] == 1 ? "" : "s") + "!!!");
                continue;
            }
            map2.put(grp2.lmn()[i].toString(), "Successfully changed, from " + Float.toString(grp2.lmt()[i]) + " to " + Float.toString(grp2.lmu()[i]) + ", on " + Integer.toString(grp2.lmv()[i]) + " server" + (grp2.lmv()[i] == 1 ? "" : "s"));
        }
        if (grp2.ezv() != null) {
            map2.put("Error String", grp2.ezv());
        }
        this.aal(map2);
        this.ezk();
    }
}

