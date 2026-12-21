// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterRuleOption;

public class blj {
    final bkz kuq = new bkz();
    final bkv kur = new bkv();
    final SFChatFilterRuleOption kus;

    public blj(SFChatFilterRuleOption sFChatFilterRuleOption) {
        this.kus = sFChatFilterRuleOption;
    }

    public bkz dwx() {
        return this.kuq;
    }

    public bkv dwy() {
        return this.kur;
    }

    public boolean aac(bla bla2) {
        return this.kuq.aac(bla2);
    }

    public SFChatFilterRuleOption aad(bla bla2) {
        SFChatFilterRuleOption sFChatFilterRuleOption = this.kur.aaa(bla2);
        if (sFChatFilterRuleOption == null || sFChatFilterRuleOption == SFChatFilterRuleOption.Continue) {
            sFChatFilterRuleOption = this.kus;
        }
        return sFChatFilterRuleOption;
    }
}

