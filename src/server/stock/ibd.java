// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterRuleOption;

public class ibd {
    final ArrayList iIz = kvs.cgy();

    public String toString() {
        return "SFChatFilterActionList[" + this.iIz.size() + " elements]";
    }

    public void a(adh adh2) {
        this.iIz.add(adh2);
    }

    SFChatFilterRuleOption c(gul gul2) {
        SFChatFilterRuleOption sFChatFilterRuleOption = SFChatFilterRuleOption.Continue;
        for (int i2 = 0; i2 < this.iIz.size(); ++i2) {
            adh adh2 = (adh)this.iIz.get(i2);
            sFChatFilterRuleOption = adh2.c(gul2);
            assert (sFChatFilterRuleOption != null);
            if (sFChatFilterRuleOption != SFChatFilterRuleOption.Continue) break;
        }
        return sFChatFilterRuleOption;
    }
}

