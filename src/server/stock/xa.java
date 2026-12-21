// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterRuleOption;

public class xa {
    final gif VS = new gif();
    final ibd VT = new ibd();
    final SFChatFilterRuleOption VU;

    public xa(SFChatFilterRuleOption sFChatFilterRuleOption) {
        this.VU = sFChatFilterRuleOption;
    }

    public gif oW() {
        return this.VS;
    }

    public ibd oX() {
        return this.VT;
    }

    public boolean a(gul gul2) {
        return this.VS.a(gul2);
    }

    public SFChatFilterRuleOption b(gul gul2) {
        SFChatFilterRuleOption sFChatFilterRuleOption = this.VT.c(gul2);
        if (sFChatFilterRuleOption == null || sFChatFilterRuleOption == SFChatFilterRuleOption.Continue) {
            sFChatFilterRuleOption = this.VU;
        }
        return sFChatFilterRuleOption;
    }
}

