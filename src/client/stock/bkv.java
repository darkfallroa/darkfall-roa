// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterRuleOption;

public class bkv {
    final ArrayList ksz = ner.rzj();

    public String toString() {
        return "SFChatFilterActionList[" + this.ksz.size() + " elements]";
    }

    public void aaa(bkt bkt2) {
        this.ksz.add(bkt2);
    }

    SFChatFilterRuleOption aaa(bla bla2) {
        SFChatFilterRuleOption sFChatFilterRuleOption = SFChatFilterRuleOption.Continue;
        for (int i = 0; i < this.ksz.size(); ++i) {
            bkt bkt2 = (bkt)this.ksz.get(i);
            sFChatFilterRuleOption = bkt2.aaa(bla2);
            assert (sFChatFilterRuleOption != null);
            if (sFChatFilterRuleOption != SFChatFilterRuleOption.Continue) break;
        }
        return sFChatFilterRuleOption;
    }
}

