// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterMatchType;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

public class bky {
    private final SFChatFilterMatchType ktl;
    private final boolean ktm;
    private final SFChatFilterPropertyID ktn;
    private final String kto;
    private final boolean ktp;
    private static blm[] ktq = new blm[]{new blt(), new blw(), new blo(), new bln(), new blp(), new blz(), new blx(), new bma(), new bly(), new bmb(), new blq(), new blu(), new blr(), new blv(), new bls()};

    public bky(SFChatFilterMatchType sFChatFilterMatchType, boolean bl, SFChatFilterPropertyID sFChatFilterPropertyID, String string, boolean bl2) {
        this.ktl = sFChatFilterMatchType;
        this.ktm = bl;
        this.ktn = sFChatFilterPropertyID;
        this.kto = string;
        this.ktp = bl2;
    }

    public String toString() {
        return "SFChatFilterMatchItem[Type=" + String.valueOf((Object)this.ktl) + ", Inverted=" + this.ktm + ", Var=" + String.valueOf((Object)this.ktn) + ", Value='" + this.kto + "', CheckAll=" + this.ktp + "]";
    }

    public boolean aac(bla bla2) {
        blm blm2 = ktq[this.ktl.ordinal()];
        blc blc2 = bla2.aab(this.ktn);
        if (blc2 == null) {
            assert (false);
            return false;
        }
        if (blc2.kty.kud == SFChatFilterPropertyType.StringSet) {
            bli bli2 = (bli)blc2;
            Set set2 = bli2.dwv();
            if (set2 == null) {
                boolean bl = blm2.aad(null, bla2.ajc(this.kto));
                if (this.ktm) {
                    bl = !bl;
                }
                return bl;
            }
            boolean bl = false;
            if (this.ktp) {
                bl = true;
                for (String string : set2) {
                    boolean bl2 = blm2.aad(string, bla2.ajc(this.kto));
                    if (this.ktm) {
                        bl2 = !bl2;
                    }
                    bl = bl && bl2;
                }
            } else {
                for (String string : set2) {
                    boolean bl3 = blm2.aad(string, bla2.ajc(this.kto));
                    if (this.ktm) {
                        boolean bl4 = bl3 = !bl3;
                    }
                    if (!bl3) continue;
                    bl = true;
                    break;
                }
            }
            return bl;
        }
        boolean bl = blm2.aad(blc2.dwt(), bla2.ajc(this.kto));
        if (this.ktm) {
            bl = !bl;
        }
        return bl;
    }
}

