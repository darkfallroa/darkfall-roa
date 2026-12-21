// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterRuleOption;

public class blk {
    public final String kuu;
    public final bkw kuv;
    public final int kuw = 10;
    public final int kux = 10;
    private static bkv kuy = new bkv();
    ArrayList kuz = new ArrayList();

    public blk(bkw bkw2, String string) {
        this.kuu = string;
        this.kuv = bkw2;
    }

    public void aaa(blj blj2) {
        this.kuz.add(blj2);
    }

    public SFChatFilterRuleOption aae(bla bla2) {
        bla2.aab(SFChatFilterPropertyID.PrimaryTableName).set(this.kuu);
        for (int i = 0; i < 10; ++i) {
            SFChatFilterRuleOption sFChatFilterRuleOption = this.aaf(bla2);
            if (sFChatFilterRuleOption == SFChatFilterRuleOption.Restart) {
                continue;
            }
            return sFChatFilterRuleOption;
        }
        bla2.aab(SFChatFilterPropertyID.PrimaryTableName).set(null);
        return SFChatFilterRuleOption.Continue;
    }

    private SFChatFilterRuleOption aaf(bla bla2) {
        this.kuv.aab(this);
        bla2.aab(SFChatFilterPropertyID.CurrentTableName).set(this.kuu);
        boolean bl = false;
        int n = 0;
        int n2 = this.kuz.size();
        int n3 = 0;
        block5: while (n < n2) {
            blj blj2 = (blj)this.kuz.get(n);
            if (blj2.aac(bla2)) {
                SFChatFilterRuleOption sFChatFilterRuleOption = blj2.aad(bla2);
                assert (sFChatFilterRuleOption != null);
                switch (sFChatFilterRuleOption) {
                    case Stop: 
                    case RestartAll: {
                        this.kuv.aac(this);
                        bla2.aab(SFChatFilterPropertyID.CurrentTableName).set(null);
                        return sFChatFilterRuleOption;
                    }
                    case Restart: {
                        n = 0;
                        if (++n3 < 10) continue block5;
                        return SFChatFilterRuleOption.Return;
                    }
                    case Return: {
                        this.kuv.aac(this);
                        bla2.aab(SFChatFilterPropertyID.CurrentTableName).set(null);
                        return SFChatFilterRuleOption.Continue;
                    }
                }
            }
            ++n;
        }
        this.kuv.aac(this);
        bla2.aab(SFChatFilterPropertyID.CurrentTableName).set(null);
        return SFChatFilterRuleOption.Continue;
    }
}

