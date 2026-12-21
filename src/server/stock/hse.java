// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

public class hse {
    public final SFPaperdollConstants$LayerTypes br;
    public final int cRt;
    public final SFPoint anf;
    public final lzk iwY;
    public final lzk iwZ;

    public hse(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, int n2, SFPoint sFPoint, lzk lzk2, lzk lzk3) {
        assert (lzk2.ang.W == lzk2.ang.H) : lzk2.ang;
        this.br = sFPaperdollConstants$LayerTypes;
        this.cRt = n2;
        this.anf = sFPoint;
        this.iwY = lzk2;
        this.iwZ = lzk3;
    }

    public final SFPoint m(clk clk2) {
        SFRectangle sFRectangle = clk2.agc().kV();
        SFPoint sFPoint = new SFPoint(this.anf.X + (this.iwY.ang.W - sFRectangle.W) / 2, this.anf.Y + (this.iwY.ang.H - sFRectangle.H) / 2);
        return sFPoint;
    }

    public final SFPoint getCenterPoint() {
        return new SFRectangle(this.anf, this.iwY.ang).getCenterPoint();
    }

    public final String toString() {
        return null;
    }
}

