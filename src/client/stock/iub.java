// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iub
extends kuh {
    private final kvo asbu;
    private final kvo ckqh;
    private kun asbv;
    private final iuk chbn;
    private final iuk chbo;
    private final ndk asbw = new iuc(this);
    private final ndk asbx = new iud(this);
    boolean Initialized;
    private final hue asby;

    public iub(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, hue hue2) {
        super(sFGuiDarkfall, string, sFPoint, sFGuiDarkfall.anqq.bbdt.btxx, sFGuiDarkfall.anqq);
        this.asby = hue2;
        this.asbu = new kvo(this.axfv, null, sFGuiDarkfall.annr.anjp, sFGuiDarkfall.annr.anjq, nkh.btxu);
        this.ckqh = new kvo(this.axfv, null, new SFPoint(sFGuiDarkfall.annr.anjp.X + sFGuiDarkfall.annr.anjq.W - 16, sFGuiDarkfall.annr.anjp.Y + sFGuiDarkfall.annr.anjq.H - 16), new SFSize(16, 16), nkh.btxu);
        this.asbv = new iuk(sFGuiDarkfall, null, sFGuiDarkfall.annr.anjt, sFGuiDarkfall.annr.anjv, this.nmw().anod, 0.0f, 10.0f, 5.0f, nfb.bqso);
        this.aal(this.asbv);
        this.chbn = new iuk(sFGuiDarkfall, null, sFGuiDarkfall.annr.cgya, sFGuiDarkfall.annr.cgyb, this.nmw().anoe, 0.0f, 10.0f, 5.0f, nfb.bqsp);
        this.aal(this.chbn);
        this.chbo = new iuk(sFGuiDarkfall, null, sFGuiDarkfall.annr.cgyc, sFGuiDarkfall.annr.cgyd, this.nmw().anof, 0.0f, 10.0f, 5.0f, nfb.bqsq);
        this.aal(this.chbo);
    }

    public nlg nmt() {
        return this.asby.aooe;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.ovj().aal(this.asbu);
        this.ovj().aal(this.ckqh);
        this.Initialized = true;
        this.nmu();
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

    void nmu() {
        this.asbu.aag(this.asby.mod());
        this.ckqh.aag(this.asby.wbc() ? hue.ckps : nkh.btxu);
        this.asbv.abh(0.0f, this.asby.moh());
        this.asbv.ahn(this.asby.mog());
        this.chbn.abh(0.0f, this.asby.vfw());
        this.chbn.ahn(this.asby.vfv());
        this.chbo.abh(0.0f, this.asby.vfy());
        this.chbo.ahn(this.asby.vfx());
    }

    void nmv() {
        boolean bl = false;
        boolean bl2 = this.asbv instanceof iun;
        if (bl == bl2) {
            return;
        }
        if (this.asbv.ouu()) {
            this.asbv.ous();
        }
        this.asbv = null;
        this.asbv = bl ? new iun(this.nmw(), null, this.nmw().annr.anju, this.nmw().annr.amvb, this.nmw().annz, 0.0f, 10.0f, 5.0f, nfb.bqso) : new iuk(this.nmw(), null, this.nmw().annr.anjt, this.nmw().annr.anjv, this.nmw().anod, 0.0f, 10.0f, 5.0f, nfb.bqso);
        this.aal(this.asbv);
    }

    protected final SFGuiDarkfall nmw() {
        return (SFGuiDarkfall)this.axfv;
    }

    private hus mxn() {
        return (hus)this.ovj();
    }

    private void bal(boolean bl) {
        this.asby.mnz().aaa(bl, this.asbw);
        this.nmw().anvb.meb().sqw().aaa(bl, this.asbx);
    }
}

