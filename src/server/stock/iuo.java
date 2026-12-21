// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFChatEntryDisplayElementType;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

class iuo {
    private String bD;
    private final String hbz;
    public final SFChatEntryDisplayElementType hby;
    public SFRectangle hbB = null;
    public SFRectangle hbC = null;
    public List bcs = null;
    final /* synthetic */ ecv jig;

    public iuo(ecv ecv2, String string, SFChatEntryDisplayElementType sFChatEntryDisplayElementType, SFSize sFSize) {
        this.jig = ecv2;
        this.hbz = string;
        this.hby = sFChatEntryDisplayElementType;
        if (this.hby == SFChatEntryDisplayElementType.deItem || this.hby == SFChatEntryDisplayElementType.deSkill || this.hby == SFChatEntryDisplayElementType.deUnsafeItem || this.hby == SFChatEntryDisplayElementType.deUnsafeSkill) {
            int n2;
            int n3 = n2 = this.hbz.indexOf(167);
            while (n3 >= 0) {
                int n4 = this.hbz.indexOf(167, n3 + 1);
                if (n4 < 0) {
                    n4 = this.hbz.length();
                }
                String string2 = this.hbz.substring(n3 + 1, n4);
                if (this.bcs == null) {
                    this.bcs = kvs.cgy();
                }
                this.bcs.add(string2);
                n3 = n4;
                if (n3 < this.hbz.length()) continue;
                n3 = -1;
            }
            this.bD = n2 >= 0 ? this.hbz.substring(0, n2) : this.hbz;
        } else {
            this.bD = this.hbz;
        }
        this.hbB = new SFRectangle(-1, -1, sFSize.W, sFSize.H);
    }

    static /* synthetic */ String a(iuo iuo2) {
        return iuo2.bD;
    }

    static /* synthetic */ String b(iuo iuo2) {
        return iuo2.hbz;
    }

    static /* synthetic */ String a(iuo iuo2, String string) {
        iuo2.bD = string;
        return iuo2.bD;
    }
}

