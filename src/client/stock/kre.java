// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;

public class kre
extends kpu {
    public final krd aztd;
    public final lfz azte;
    protected Object aztf;
    protected SFComponent aztg;
    protected SFColorRGBA azth;

    public kre(krd krd2, lfz lfz2) {
        super(krd2, krd2.azot);
        this.aztd = krd2;
        this.azte = lfz2;
    }

    @Override
    public void aaa(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        this.aztf = this.azte.cxb(n3);
        this.aztg = (SFComponent)this.aztd.aztb.get(n3 - n);
        this.azth = this.aac(this.aztf, n3);
        this.aztg.aaj(n5, n6, n7, n8);
        super.aaa(n, n2, n3, n4, n5, n6, n7, n8);
    }

    protected SFColorRGBA aac(Object object, int n) {
        return SFColorRGBA.COLORSHIFT_NEUTRAL;
    }
}

