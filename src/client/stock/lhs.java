// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gui.spenefett.SFApplicationWindow;
import spenefett.util.SFCursor;
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;

public abstract class lhs {
    public static final hhq bcak = hhq.akxy;
    public final nde bcal;
    public final nkr bcam;
    public final SFGUID bcan;
    public final nda bcao;
    public final lnd bcap;
    public final SFApplicationWindow bcaq;
    public final njj bcar;
    public final njj bcas;
    public final lmc bcat;
    final SFGUID bcau;
    private boolean bcav = false;
    private final ndf bcaw = new lht(this);
    private final ndf bcax = new lhu(this);
    public final ndv bcay = new lhv(this);
    private final ndf bcaz = new lhw(this);
    public final kab bcba = new lhx(this);
    boolean amkw;
    ndf bcbb;
    double bcbc = 0.25;
    double bcbd = 0.033;
    int bcbe;
    double bcbf;

    public lhs(SFGUID sFGUID, nda nda2, nde nde2, lnd lnd2, SFApplicationWindow sFApplicationWindow, lmc lmc2, njj njj2, njj njj3) {
        this.bcal = nde2;
        this.bcan = sFGUID;
        this.bcao = nda2;
        this.bcap = lnd2;
        this.bcat = lmc2;
        this.bcaq = sFApplicationWindow;
        this.bcar = njj2;
        this.bcas = njj3;
        this.bcam = new nkr(nde2);
        this.bcau = this.bcao.lwl();
        this.amkw = true;
        this.bal(true);
        this.bcar.btqb.aah(fsz.aai(this.bcar.btqa, net.boyt));
        this.bcaq.aad(null);
    }

    public final void pxx() {
        assert (this.amkw);
        this.lxh();
        assert (!this.amkw);
    }

    public final void aae(SFCursor sFCursor) {
        assert (this.amkw);
        this.bcaq.aad(sFCursor);
    }

    public final double pxy() {
        assert (this.amkw);
        return this.bcbf;
    }

    public final int pxz() {
        assert (this.amkw);
        return this.bcbe;
    }

    public final void bhj(boolean bl) {
        assert (this.amkw);
        this.bcaq.bgt(bl);
    }

    public final void bhk(boolean bl) {
        assert (this.amkw);
        this.bcaq.bgu(bl);
    }

    public final boolean pya() {
        assert (this.amkw);
        return this.bcaq.pwx();
    }

    public final void bhl(boolean bl) {
        assert (this.amkw);
        this.bcaq.bgv(bl);
    }

    public final void aac(njs njs2) {
        assert (this.amkw);
        if (njs2 == njs.btwu) {
            return;
        }
        int n = SFSpecialEffectConstants.ago(njs2.skb());
        if (n > 0) {
            this.atg(n);
        }
    }

    private void atg(int n) {
        assert (n > 0);
        this.bcar.btqb.aah(gsk.aaa(this.bcar.btqa, net.bpfw, n, null, null));
    }

    public void lxh() {
        assert (this.amkw);
        this.bal(false);
        this.bcao.bjy(this.bcau);
        this.bcam.dispose();
        this.amkw = false;
    }

    private void bhm(boolean bl) {
        mes mes2 = new mes();
        mes2.dmz(bl ? 1 : 2);
        mes2.blt(this.bcao.lwl());
        mes2.bls(this.bcau);
        this.bcas.btqb.aah(mes2);
    }

    protected void aaa(boolean bl, SFRectangle sFRectangle) {
    }

    public final boolean pyb() {
        return this.amkw;
    }

    private void bal(boolean bl) {
        this.bhm(bl);
        this.bcas.btpz.aab(bl, mfk.class, this.bcaw);
        this.bcar.btpz.aab(bl, fsy.class, this.bcax);
        this.bcar.btpz.aab(bl, fta.class, this.bcaz);
    }
}

