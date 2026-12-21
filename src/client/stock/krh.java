// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;

public class krh
extends kre {
    public final krg aztp;

    public krh(krg krg2) {
        super(krg2, krg2.aztn);
        this.aztp = krg2;
    }

    @Override
    public void aaa(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        super.aaa(n, n2, n3, n4, n5, n6, n7, n8);
        nkh nkh2 = this.dgr(n3);
        ((kvo)this.aztg).aag(nkh2);
        ((kvo)this.aztg).abw(this.azth);
    }

    @Override
    public void aac(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        super.aac(n, n2, n3, n4, n5, n6, n7, n8);
        krj krj2 = (krj)this.aztp.aztl.get(n4);
        Object object = krj2.aztz;
        ((SFComponentText)this.azpj).aab((kwy)object);
        object = this.azth.newShiftedBy(krj2.azua);
        ((SFComponentText)this.azpj).abw((SFColorRGBA)object);
        ((SFComponentText)this.azpj).bdx(this.azoy == null ? "null" : (String)this.azoy);
    }

    @Override
    protected SFColorRGBA aac(Object object, int n) {
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.aztp.dgp(n)) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.aztp.aztk.aztt);
        }
        if (this.aztp.dgl(n)) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.aztp.aztk.aztu);
        }
        if (this.aztp.aag(n, object)) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.aztp.aztk.aztv);
        }
        if (n == this.aztp.cwxj && this.aztp.cwxk != null && !this.aztp.dgl(n) && !this.aztp.dgp(n)) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.aztp.cwxk);
        }
        return sFColorRGBA;
    }

    protected nkh dgr(int n) {
        if (this.aztp.dgl(n)) {
            return this.aztp.aztk.aztx;
        }
        if (this.aztp.dgp(n)) {
            return this.aztp.aztk.aztx;
        }
        return this.aztp.aztk.aztw;
    }
}

