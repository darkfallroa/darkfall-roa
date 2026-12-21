// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterMatchType;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

public class dgx {
    private final SFChatFilterMatchType eqP;
    private final boolean eqQ;
    private final SFChatFilterPropertyID eqR;
    private final String Value;
    private final boolean eqS;
    private static lce[] eqT = new lce[]{new axi(), new bgd(), new beb(), new lng(), new ut(), new hzo(), new cfa(), new gcl(), new pt(), new ate(), new kjl(), new jry(), new gyn(), new kne(), new ltc()};

    public dgx(SFChatFilterMatchType sFChatFilterMatchType, boolean bl2, SFChatFilterPropertyID sFChatFilterPropertyID, String string, boolean bl3) {
        this.eqP = sFChatFilterMatchType;
        this.eqQ = bl2;
        this.eqR = sFChatFilterPropertyID;
        this.Value = string;
        this.eqS = bl3;
    }

    public String toString() {
        return "SFChatFilterMatchItem[Type=" + (Object)((Object)this.eqP) + ", Inverted=" + this.eqQ + ", Var=" + (Object)((Object)this.eqR) + ", Value='" + this.Value + "'" + ", CheckAll=" + this.eqS + "]";
    }

    public boolean a(gul gul2) {
        lce lce2 = eqT[this.eqP.ordinal()];
        hxy hxy2 = gul2.a(this.eqR);
        if (hxy2 == null) {
            assert (false);
            return false;
        }
        if (hxy2.iFz.fZ == SFChatFilterPropertyType.StringSet) {
            mo mo2 = (mo)hxy2;
            Set set = mo2.iB();
            if (set == null) {
                boolean bl2 = lce2.a(null, gul2.kX(this.Value));
                if (this.eqQ) {
                    bl2 = !bl2;
                }
                return bl2;
            }
            boolean bl3 = false;
            if (this.eqS) {
                bl3 = true;
                for (String string : set) {
                    boolean bl4 = lce2.a(string, gul2.kX(this.Value));
                    if (this.eqQ) {
                        bl4 = !bl4;
                    }
                    bl3 = bl3 && bl4;
                }
            } else {
                for (String string : set) {
                    boolean bl5 = lce2.a(string, gul2.kX(this.Value));
                    if (this.eqQ) {
                        boolean bl6 = bl5 = !bl5;
                    }
                    if (!bl5) continue;
                    bl3 = true;
                    break;
                }
            }
            return bl3;
        }
        boolean bl7 = lce2.a(hxy2.get(), gul2.kX(this.Value));
        if (this.eqQ) {
            bl7 = !bl7;
        }
        return bl7;
    }
}

