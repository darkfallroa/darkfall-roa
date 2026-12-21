// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jga
extends kay {
    private final nkh atrl = new nkh(64, 32, "gui/button/row/middle.dds", true, true);
    private final nkh atrm = new nkh(64, 32, "gui/button/row/middle.dds", true, true);
    private final nkh atrn = new nkh(64, 32, "gui/button/row/middle.dds", true, true);
    private jfw atro;
    private List apbk = ner.rzj();
    private int atrp;

    public jga(jfw jfw2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, jfw jfw3) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atro = jfw3;
    }

    public void abl(SFColorRGBA sFColorRGBA) {
        for (kvo kvo2 : this.apbk) {
            if (kvo2 == null) continue;
            kvo2.abw(sFColorRGBA);
        }
    }

    public void dbj(int n) {
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(this.atrp, 0), new SFSize(4, this.ovu()), this.atrl);
        this.atro.aal(kvo2);
        this.apbk.add(kvo2);
        this.atrp += 4;
        kvo kvo3 = new kvo(this.axfv, null, new SFPoint(this.atrp, 0), new SFSize(n - 8, this.ovu()), this.atrm);
        this.atro.aal(kvo3);
        this.apbk.add(kvo3);
        this.atrp += n - 8;
        kvo kvo4 = new kvo(this.axfv, null, new SFPoint(this.atrp, 0), new SFSize(4, this.ovu()), this.atrn);
        this.atro.aal(kvo4);
        this.apbk.add(kvo4);
        this.atrp += 4;
    }
}

