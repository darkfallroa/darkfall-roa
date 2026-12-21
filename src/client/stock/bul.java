// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.SFXPGainCategories;
import spenefett.gamelogic.message.SFMessageBase;

public class bul
extends bte {
    @Override
    public void initialize() {
        grm grm2 = (grm)this.MessageDelegator.aap(4633, this.GUID, net.aagg);
        grm2.ayo(false);
        grm2.ayp(false);
        grm2.ayn(true);
        if (this.naq.isEmpty()) {
            grm2.aaa(SFXPGainCategories.values());
        } else {
            if (!this.naq.containsKey("modifiers_list")) {
                this.akq("Parameter <modifiers_list> is missing!!!");
                return;
            }
            if (!grm2.aam((String)this.naq.get("modifiers_list"), true)) {
                this.akq("Parameter <modifiers_list> contains invalid entries!!!... use semi-colons to separate list entries!!!");
                return;
            }
        }
        this.MessageDelegator.abd(grm2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4634: {
                this.aaa((grn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(grn grn2) {
        Map map2 = ner.rzk();
        for (int i = 0; i < grn2.lmn().length; ++i) {
            map2.put(grn2.lmn()[i].toString(), Float.toString(grn2.lmr()[i]));
        }
        this.aal(map2);
        this.ezk();
    }
}

