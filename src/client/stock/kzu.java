// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;

public class kzu
extends kzd {
    private final kzs bayl;
    static final /* synthetic */ boolean baym;

    public kzu(kzs kzs2) {
        super(kzs2);
        this.bayl = kzs2;
    }

    @Override
    public void aaa(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        super.aaa(n, n2, n3, n4, n5, n6, n7, n8);
        Object object = this.bayl.bavg.deh(n3) ? this.bayl.bayf.bayo : nkh.btxu;
        ((kzy)this.aztg).bazh.aag((nkh)object);
        object = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.bayl.prl() == this.aztf) {
            object = ((SFColorRGBA)object).newShiftedBy(this.bayl.bayf.bayp);
        }
        ((kzy)this.aztg).bazh.abw((SFColorRGBA)object);
    }

    @Override
    public void aac(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        super.aac(n, n2, n3, n4, n5, n6, n7, n8);
        ((SFComponentText)this.azpj).bdx(this.azoy == null ? "null" : (String)this.azoy);
        SFColorRGBA sFColorRGBA = this.aaa(this.aztf, (String)this.azoy, n3, n4, SFColorRGBA.COLORSHIFT_NEUTRAL);
        ((SFComponentText)this.azpj).abw(sFColorRGBA);
    }

    protected SFColorRGBA aaa(Object object, String string, int n, int n2, SFColorRGBA sFColorRGBA) {
        if (!baym && !nfe.ahn(object, string, new Integer(n + n2))) {
            throw new AssertionError();
        }
        return sFColorRGBA;
    }

    static {
        baym = !kzs.class.desiredAssertionStatus();
    }
}

