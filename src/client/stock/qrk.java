// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qrk
extends kuh {
    private static final int chhd = 8;
    private final qqv chhe;
    private boolean Initialized;
    private final ndk chhf = new qrl(this);

    public qrk(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        this.chhe = new qqv(sFGuiDarkfall, null, new SFPoint(8, 8), new SFSize(sFSize.W - 16, sFSize.H - 16));
        this.aal(this.chhe);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.chhe.aaj(8, 8, this.ovt() - 16, this.ovu() - 16);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.lyt().mfz().aogl.omt().aaa(true, this.chhf);
        this.vhn();
        super.cnd();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.Initialized = false;
        this.lyt().mfz().aogl.omt().aaa(false, this.chhf);
        super.cne();
    }

    void vhn() {
        jpo jpo2 = this.lyt().mfz().aogl;
        SFGUID sFGUID = jpo2.vgr();
        SFGUID sFGUID2 = jpo2.vgs();
        boolean bl = sFGUID != null && sFGUID.equals(sFGUID2);
        this.chhe.btq(bl);
        this.chhe.bts(jpo2.vgw());
        this.chhe.acg(jpo2.vgx());
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

