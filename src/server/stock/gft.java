// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.util.SFGUID;

public class gft
extends lqj {
    private float hiX;
    private float AdvancementRate;
    private float hiY;
    private double dBH;
    private double dBI;
    private final glt dJe;

    public gft(dow dow2, SFGUID sFGUID, bie bie2) {
        super(dow2, sFGUID, bie2);
        this.dJe = new dlq(bie2.bHf());
    }

    public final bie bdD() {
        return (bie)this.hWb;
    }

    public final kor bdE() {
        return (kor)this.cpk();
    }

    public final float getLevel() {
        return this.hiX;
    }

    public final hou[] e(aax aax2) {
        return euj.n(this.bdE(), aax2);
    }

    public final int[] c(aax aax2) {
        return euj.l(this.bdE(), aax2);
    }

    public final float f(aax aax2) {
        return euj.m(this.bdE(), aax2);
    }

    public final double g(aax aax2) {
        return euj.o(this.bdE(), aax2);
    }

    public final boolean c(aur aur2) {
        return ayv.a(this.bdE(), aur2.Type);
    }

    public final boolean d(aur aur2) {
        return euj.g(this.bdE(), aur2.Type);
    }

    public final boolean b(ge ge2, aur aur2) {
        aur aur3 = (aur)ge2.a(aur2);
        if (aur3 == null) {
            return this.c(aur2);
        }
        while (aur3 != null) {
            if (this.b(ge2, aur3)) {
                return true;
            }
            aur3 = (aur)ge2.b(aur3);
        }
        return false;
    }

    public final double bdF() {
        return this.dBH;
    }

    public final double bdG() {
        return this.dBI;
    }

    public final void b(double d2, double d3) {
        if (d2 == this.dBH && d3 == this.dBI) {
            return;
        }
        this.dBH = d2;
        this.dBI = d3;
        this.bLH();
    }

    @Override
    protected void ah() {
        super.ah();
    }

    @Override
    public List getAttributes() {
        return Collections.emptyList();
    }

    @Override
    public final hbe agg() {
        return null;
    }

    @Override
    protected hbe kY() {
        return this.bdD().aDl();
    }

    @Override
    protected glt Ir() {
        return this.dJe;
    }

    @Override
    protected void G(List list) {
        list.add(new gtl(eab.eOh, new jhx(this.hiX)));
        list.add(new gtl(eab.eVb, new jhx(this.AdvancementRate)));
        list.add(new gtl(eab.eVc, new jhx(this.hiY)));
    }

    @Override
    protected boolean b(fbg fbg2) {
        float f2;
        float f3;
        boolean bl2 = super.b(fbg2);
        iur iur2 = (iur)fbg2;
        float f4 = iur2.NM();
        if (f4 != this.hiX) {
            this.hiX = f4;
            bl2 = true;
        }
        if ((f3 = iur2.getAdvancementRate()) != this.AdvancementRate) {
            this.AdvancementRate = f3;
            bl2 = true;
        }
        if ((f2 = iur2.bpO()) != this.hiY) {
            this.hiY = f2;
            bl2 = true;
        }
        return bl2;
    }

    @Override
    public String toString() {
        return null;
    }
}

