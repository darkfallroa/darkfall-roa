// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hud {
    public final SFPaperdollConstants$LayerTypes aonx;
    public final int aony;
    public final SFPoint aonz;
    public final nkh aooa;
    public final nkh aoob;

    public hud(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, int n, SFPoint sFPoint, nkh nkh2, nkh nkh3) {
        assert (nkh2.btxx.W == nkh2.btxx.H) : nkh2.btxx;
        this.aonx = sFPaperdollConstants$LayerTypes;
        this.aony = n;
        this.aonz = sFPoint;
        this.aooa = nkh2;
        this.aoob = nkh3;
    }

    public final SFPoint aae(hsc hsc2) {
        SFRectangle sFRectangle = hsc2.mjw().ftw();
        SFSize sFSize = iow.aab(hsc2.mjw().Type, sFRectangle.getSize());
        SFPoint sFPoint = new SFPoint(this.aonz.X + (this.aooa.btxx.W - sFSize.W) / 2, this.aonz.Y + (this.aooa.btxx.H - sFSize.H) / 2);
        return sFPoint;
    }

    public final SFPoint mny() {
        return new SFRectangle(this.aonz, this.aooa.btxx).getCenterPoint();
    }

    public final String toString() {
        return null;
    }
}

