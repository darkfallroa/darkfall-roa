// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterRuleOption;

public class hle {
    public final String Name;
    public final hbw fX;
    public final int iou = 10;
    public final int iov = 10;
    private static ibd iow = new ibd();
    ArrayList iox = new ArrayList();

    public hle(hbw hbw2, String string) {
        this.Name = string;
        this.fX = hbw2;
    }

    public void a(xa xa2) {
        this.iox.add(xa2);
    }

    public SFChatFilterRuleOption e(gul gul2) {
        gul2.a(SFChatFilterPropertyID.PrimaryTableName).set(this.Name);
        for (int i2 = 0; i2 < 10; ++i2) {
            SFChatFilterRuleOption sFChatFilterRuleOption = this.f(gul2);
            if (sFChatFilterRuleOption == SFChatFilterRuleOption.Restart) {
                continue;
            }
            return sFChatFilterRuleOption;
        }
        gul2.a(SFChatFilterPropertyID.PrimaryTableName).set(null);
        return SFChatFilterRuleOption.Continue;
    }

    private SFChatFilterRuleOption f(gul gul2) {
        this.fX.b(this);
        gul2.a(SFChatFilterPropertyID.CurrentTableName).set(this.Name);
        boolean bl2 = false;
        int n2 = 0;
        int n3 = this.iox.size();
        int n4 = 0;
        block5: while (n2 < n3) {
            xa xa2 = (xa)this.iox.get(n2);
            if (xa2.a(gul2)) {
                SFChatFilterRuleOption sFChatFilterRuleOption = xa2.b(gul2);
                assert (sFChatFilterRuleOption != null);
                switch (sFChatFilterRuleOption) {
                    case Stop: 
                    case RestartAll: {
                        this.fX.c(this);
                        gul2.a(SFChatFilterPropertyID.CurrentTableName).set(null);
                        return sFChatFilterRuleOption;
                    }
                    case Restart: {
                        n2 = 0;
                        if (++n4 < 10) continue block5;
                        return SFChatFilterRuleOption.Return;
                    }
                    case Return: {
                        this.fX.c(this);
                        gul2.a(SFChatFilterPropertyID.CurrentTableName).set(null);
                        return SFChatFilterRuleOption.Continue;
                    }
                }
            }
            ++n2;
        }
        this.fX.c(this);
        gul2.a(SFChatFilterPropertyID.CurrentTableName).set(null);
        return SFChatFilterRuleOption.Continue;
    }
}

