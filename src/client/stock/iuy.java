// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iuy
extends kuh {
    private static final iva[] asfc = new iva[]{new iva(new SFPoint(11, 72), SFManagerForCharacter.aulg), new iva(new SFPoint(11, 86), SFManagerForCharacter.aulh), new iva(new SFPoint(11, 100), SFManagerForCharacter.auli), new iva(new SFPoint(11, 114), SFManagerForCharacter.aulj), new iva(new SFPoint(11, 128), SFManagerForCharacter.aulk), new iva(new SFPoint(11, 142), SFManagerForCharacter.aull), new iva(new SFPoint(11, 236), SFManagerForCharacter.aulm), new iva(new SFPoint(11, 260), SFManagerForCharacter.aume), new iva(new SFPoint(11, 274), SFManagerForCharacter.aumd), new iva(new SFPoint(11, 288), SFManagerForCharacter.aumc), new iva(new SFPoint(166, 72), SFManagerForCharacter.auln), new iva(new SFPoint(166, 86), SFManagerForCharacter.aulo), new iva(new SFPoint(166, 100), SFManagerForCharacter.aulp), new iva(new SFPoint(166, 114), SFManagerForCharacter.aulq), new iva(new SFPoint(166, 138), SFManagerForCharacter.aulr), new iva(new SFPoint(166, 152), SFManagerForCharacter.auls), new iva(new SFPoint(166, 166), SFManagerForCharacter.ault), new iva(new SFPoint(166, 180), SFManagerForCharacter.aulu), new iva(new SFPoint(166, 194), SFManagerForCharacter.aulv), new iva(new SFPoint(166, 208), SFManagerForCharacter.aulw), new iva(new SFPoint(166, 222), SFManagerForCharacter.aulx), new iva(new SFPoint(166, 236), SFManagerForCharacter.auly), new iva(new SFPoint(166, 260), SFManagerForCharacter.aulz), new iva(new SFPoint(166, 274), SFManagerForCharacter.auma), new iva(new SFPoint(166, 288), SFManagerForCharacter.aumb)};
    private final SFComponentText asfd;
    private final SFComponentText asfe;
    private final SFComponentText asff;
    private final SFComponentText asfg;
    private final ndk asfh = new iuz(this);
    boolean Initialized;

    public iuy(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.anqn);
        this.asfd = new SFComponentText(this.axfv, null, sFGuiDarkfall.annr.amzh, sFGuiDarkfall.annr.amzi, this.nne().awvr, "");
        this.aal(this.asfd);
        this.asfe = new SFComponentText(this.axfv, null, sFGuiDarkfall.annr.amzo, sFGuiDarkfall.annr.amzr, this.nne().awvr, nfb.bret.fjh());
        this.aal(this.asfe);
        this.asff = new SFComponentText(this.axfv, null, sFGuiDarkfall.annr.amzp, sFGuiDarkfall.annr.amzr, this.nne().awvr, nfb.breu.fjh());
        this.aal(this.asff);
        this.asfg = new SFComponentText(this.axfv, null, sFGuiDarkfall.annr.amzq, sFGuiDarkfall.annr.amzr, this.nne().awvr, nfb.brev.fjh());
        this.aal(this.asfg);
        for (iva iva2 : asfc) {
            SFPoint sFPoint2 = iva2.asfl;
            SFSize sFSize2 = sFGuiDarkfall.annr.amzj;
            int n = sFGuiDarkfall.annr.amzk;
            Objects.requireNonNull(sFGuiDarkfall.annr);
            ivb ivb2 = new ivb(sFGuiDarkfall, null, sFPoint2, sFSize2, n, 2, iva2);
            this.aal(ivb2);
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        this.nng();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        return this.axfv.axla;
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        this.mxn().mpg();
    }

    protected final SFGuiDarkfall nne() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nnf() {
        return this.nne().mfz();
    }

    protected final void nng() {
        assert (this.Initialized);
        this.asfd.bdx(this.nnf().aofz.obq());
    }

    private hus mxn() {
        return (hus)this.ovj();
    }

    private void bal(boolean bl) {
        this.nnf().aofz.auoo.btz(SFManagerForCharacter.aukk.auuh).sqw().aaa(bl, this.asfh);
    }
}

