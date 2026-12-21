// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class lts
extends kuh {
    public final aue kpn;
    public final gyr px;
    protected Object lul;
    protected eqi lum;
    protected SFColorRGBA lun;

    public lts(aue aue2, gyr gyr2) {
        super(aue2, aue2.cHr);
        this.kpn = aue2;
        this.px = gyr2;
    }

    @Override
    public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        this.lul = this.px.cb(n4);
        this.lum = (eqi)this.kpn.bhQ.get(n4 - n2);
        this.lun = this.d(this.lul, n4);
        this.lum.f(n6, n7, n8, n9);
        super.a(n2, n3, n4, n5, n6, n7, n8, n9);
    }

    protected SFColorRGBA d(Object object, int n2) {
        return SFColorRGBA.COLORSHIFT_NEUTRAL;
    }
}

