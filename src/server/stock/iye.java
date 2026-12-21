// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class iye
implements jsi {
    private SFRectangle jlV;
    static final /* synthetic */ boolean s;
    final /* synthetic */ kca ghA;

    public iye(kca kca2) {
        this.ghA = kca2;
    }

    @Override
    public void abV() {
        this.ghA.bWF();
    }

    @Override
    public boolean a(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum) {
        if (!s && !kax.bz(new Object[]{sFComponentBorder$DirectionEnum})) {
            throw new AssertionError();
        }
        if (!s && this.jlV != null) {
            throw new AssertionError();
        }
        this.jlV = this.ghA.aGe();
        kca.a(this.ghA).aKM();
        return true;
    }

    @Override
    public void b(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum) {
        if (!s && this.jlV == null) {
            throw new AssertionError();
        }
        boolean bl2 = sFComponentBorder$DirectionEnum.contains(SFComponentBorder$DirectionEnum.N);
        boolean bl3 = sFComponentBorder$DirectionEnum.contains(SFComponentBorder$DirectionEnum.S);
        boolean bl4 = sFComponentBorder$DirectionEnum.contains(SFComponentBorder$DirectionEnum.E);
        boolean bl5 = sFComponentBorder$DirectionEnum.contains(SFComponentBorder$DirectionEnum.W);
        SFRectangle sFRectangle = kca.b(this.jlV, this.ghA.fvt.bto(), this.ghA.aFV().getSize(), bl2, bl3, bl4, bl5);
        SFSize sFSize = sFRectangle.getSize();
        sFSize = this.ghA.b(sFSize);
        sFRectangle = kca.b(sFRectangle, sFSize, bl2, bl3, bl4, bl5);
        this.ghA.j(sFRectangle);
    }

    @Override
    public void abW() {
        if (!s && this.jlV == null) {
            throw new AssertionError();
        }
        this.jlV = null;
        kca.a(this.ghA).aKM();
    }

    @Override
    public boolean abX() {
        return this.jlV != null;
    }

    @Override
    public void abY() {
        this.ghA.aCb();
    }

    static {
        s = !kca.class.desiredAssertionStatus();
    }
}

