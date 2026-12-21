// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class cwh
extends alc {
    public static final lzk cOD = new lzk(407, 78, "gui/melee_extension_box_01.dds");
    public static final lzk eeO = new lzk(407, 78, "gui/melee_extension_box_highlighted_01.dds");
    public final ems eeP;
    public final bcs aK;
    private final att eeQ;
    private final att eeR;
    private final dck cOc;
    private final dck eeS;
    private final dck eeT;
    private final are eeU;
    private boolean eeV;
    private boolean Active;

    public cwh(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, are are2, ems ems2) {
        super(hnf2, string, sFPoint, sFSize);
        this.aK = (bcs)hnf2;
        this.eeP = ems2;
        this.eeU = are2;
        this.eeQ = new att(hnf2, "Background", SFPoint.ZERO, cwh.cOD.ang, cOD);
        this.c(this.eeQ);
        this.eeR = new att(hnf2, "Icon", new SFPoint(15, 12), this.eeP.hO.ang, this.eeP.hO);
        this.c(this.eeR);
        int n2 = 48;
        int n3 = cwh.cOD.ang.W - 10;
        int n4 = 6;
        this.cOc = new dck(hnf2, "Name", new SFPoint(n2, n4), new SFSize(n3 - n2, 12), this.aK.kDF, this.eeP.DisplayName);
        this.c(this.cOc);
        this.eeT = new dck(hnf2, "Price", new SFPoint(n3 - 60, n4), new SFSize(60, 12), this.aK.kDJ, "" + this.eeP.fsl + " Gold");
        this.c(this.eeT);
        this.eeS = new dck(hnf2, "Effect", new SFPoint(n2, n4 += 14), new SFSize(n3 - n2, this.getHeight() - n4 - 5), this.aK.kDe, "Effects: " + this.eeP.Effect + " Limitations: " + this.eeP.fsk);
        this.c(this.eeS);
    }

    @Override
    protected void G() {
        super.G();
        this.eeU.a(this);
    }

    public void setSelected(boolean bl2) {
        if (bl2 == this.eeV) {
            return;
        }
        this.eeV = bl2;
        this.eeQ.b(this.eeV ? eeO : cOD);
    }

    public void setActive(boolean bl2) {
        if (bl2 == this.Active) {
            return;
        }
        this.Active = bl2;
        this.cOc.D(this.Active ? this.eeP.DisplayName + " (current)" : this.eeP.DisplayName);
    }
}

