// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFChatEntryDisplayElementType;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

class hke {
    String gnq;
    final String almi;
    public final SFChatEntryDisplayElementType almj;
    public SFRectangle alkw = null;
    public SFRectangle alkx = null;
    public List onx = null;

    public hke(hkc hkc2, String string, SFChatEntryDisplayElementType sFChatEntryDisplayElementType, SFSize sFSize) {
        this.almi = string;
        this.almj = sFChatEntryDisplayElementType;
        if (this.almj == SFChatEntryDisplayElementType.deItem || this.almj == SFChatEntryDisplayElementType.deSkill || this.almj == SFChatEntryDisplayElementType.deUnsafeItem || this.almj == SFChatEntryDisplayElementType.deUnsafeSkill) {
            int n;
            int n2 = n = this.almi.indexOf(167);
            while (n2 >= 0) {
                int n3 = this.almi.indexOf(167, n2 + 1);
                if (n3 < 0) {
                    n3 = this.almi.length();
                }
                String string2 = this.almi.substring(n2 + 1, n3);
                if (this.onx == null) {
                    this.onx = ner.rzj();
                }
                this.onx.add(string2);
                n2 = n3;
                if (n2 < this.almi.length()) continue;
                n2 = -1;
            }
            this.gnq = n >= 0 ? this.almi.substring(0, n) : this.almi;
        } else {
            this.gnq = this.almi;
        }
        this.alkw = new SFRectangle(-1, -1, sFSize.W, sFSize.H);
    }
}

