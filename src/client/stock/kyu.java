// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kyu
extends kys {
    private SFColorRGBA Color;
    private final kvo bauo;

    public kyu(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kyt kyt2, SFPoint sFPoint2, String string2, SFColorRGBA sFColorRGBA) {
        super(kbr2, string, sFPoint, sFSize, kyt2, sFPoint2, string2);
        this.Color = sFColorRGBA;
        this.bauo = new kvo(kbr2, null, this.prh(), null, hpj.amqp);
        this.bauo.abw(this.Color);
        this.aal(this.bauo);
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
        this.bauo.abw(sFColorRGBA);
    }

    private SFPoint prh() {
        return new SFPoint(this.ovl().W - hpj.amqp.btxx.W - 4, (this.ovl().H - hpj.amqp.btxx.H) / 2);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.bauo.abk(this.prh());
    }
}

