// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.darkfall.SFInputRouterForDarkfall;
import spenefett.input.darkfall.SFInputRouterForDarkfall$WindowState;
import spenefett.inputresponse.SFInputResponse;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class lkv
extends mav {
    protected static final llk bczk = llk.bdbh;
    private final neq bczl = new neq();
    final SFGUID bczm = net.boyt;
    private final nfg bczn = new nfg();
    private final nfg bczo = new nfg();
    private final lok bczp;
    private final lmo bczq;
    private final ndf bczr = new lkw(this);
    private final ndf bczs = new lkx(this);
    private final ndf bczt = new lky(this);
    private final ndj bczu = new lkz(this);
    private final ndj bczv = new lla(this);
    private final ndf bczw = new llb(this);
    private final ndf bczx = new llc(this);
    private final njj bczy;
    final njj bczz;
    boolean aidy;
    boolean aidz;
    boolean aiea;
    boolean aidv;
    SFInputRouterForDarkfall$WindowState aidw;
    boolean Initialized;
    SFInputRouterForDarkfall bdaa;
    lpe bdab;
    lpq[] bdac;
    mdf bdad;
    private mdp bdae;
    mef bdaf;
    private final ndf bdag;
    private final ndf bdah;

    public lkv() {
        this.bczy = new njj(this.bczn.bsyj, this.bczu, this.bczw);
        this.bczz = new njj(this.bczo.bsyj, this.bczv, this.bczx);
        this.bdag = new lld(this);
        this.bdah = new lle(this);
        this.bczq = new lmo();
        this.bczp = new lok(this.bczq.bdkm, this.bczy);
        assert (nfe.ahn(this.bczp));
    }

    public final void qfq() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.bczz.btqb.aah(lpv.aam(this.bczz.btqa));
        this.ahp(true);
    }

    public final void qfr() {
        assert (this.Initialized);
        this.ahp(false);
        if (this.bdaa != null) {
            this.bdaa.qgg();
            this.bdaa = null;
        }
        if (this.bdab != null) {
            this.bdab.qko();
            this.bdab = null;
        }
        this.Initialized = false;
    }

    public final boolean qfs() {
        return this.Initialized;
    }

    public final void aad(double d, double d2, int n) {
        assert (this.Initialized);
        if (SFDarkfallConfig.bpli) {
            return;
        }
        this.abk();
        if (this.bdaa == null && this.bdab != null) {
            this.bdaa = new SFInputRouterForDarkfall(this.bczl, this.bdab, this.bczy, this.bczq);
            this.bdaa.aac(this.aidy, this.aidz, this.aiea);
            this.bdaa.bhv(this.aidv);
            this.bdaa.aaa(this.aidw);
        }
        if (this.bdab != null) {
            this.bdab.aae(d, d2, n);
        }
        this.bczl.aaf(d, d2, n);
        this.qft();
    }

    @Override
    public void aaa(mcz mcz2) {
        assert (!this.Initialized);
        switch (mcz2.qtc()) {
            case 221: {
                this.bdae = (mdp)mcz2;
                break;
            }
            case 22: {
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        super.aaa(mcz2);
    }

    @Override
    public void aab(mcz mcz2) {
        assert (!this.Initialized);
        switch (mcz2.qtc()) {
            case 126: {
                this.bdad = (mdf)mcz2;
                break;
            }
            case 22: {
                this.bdaf = (mef)mcz2;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        super.aab(mcz2);
    }

    public final void finalize() {
        assert (!this.Initialized);
    }

    private void qft() {
        this.bdad.qti();
    }

    private void abk() {
        boolean bl;
        Object object;
        int n;
        assert (this.Initialized);
        SFInputResponse[] sFInputResponseArray = this.bdae.qtn();
        if (sFInputResponseArray != null && sFInputResponseArray.length > 0) {
            int n2 = sFInputResponseArray.length;
            for (n = 0; n < n2; ++n) {
                object = sFInputResponseArray[n];
                if (object == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "readPipes() : Response is null");
                    assert (false);
                    continue;
                }
                bl = this.bczo.abs(object);
                assert (bl) : object;
            }
        }
        for (n = 0; n < this.biyu.size(); ++n) {
            mcz mcz2 = (mcz)this.biyu.get(n);
            while (!mcz2.isEmpty()) {
                object = (SFMessageBase)mcz2.qth();
                bl = this.bczn.abs(object);
                if (bl) continue;
            }
        }
    }

    void qfu() {
        for (lpq lpq2 : this.bdac) {
            if (lpq2.behh != null) continue;
            return;
        }
        this.bdab = new lpe(this.bczl, this.bczy, this.bczz, this.bdac);
    }

    private lpq blc(SFGUID sFGUID) {
        for (lpq lpq2 : this.bdac) {
            if (!lpq2.behg.getGUID().equals(sFGUID)) continue;
            return lpq2;
        }
        return null;
    }

    void aaa(lqc lqc2) {
        lpq lpq2 = this.blc(lqc2.qks());
        if (lpq2 == null) {
            assert (false);
            return;
        }
        if (lqc2.lrj() != 0) {
            assert (false);
            return;
        }
        lpq2.behh = lqc2.qky();
        this.qfu();
    }

    private void ahp(boolean bl) {
        this.bczz.btpz.aab(bl, lqi.class, this.bdag);
        this.bczz.btpz.aab(bl, lqc.class, this.bdah);
        this.bczy.btpz.aab(bl, fte.class, this.bczr);
        this.bczy.btpz.aab(bl, ftc.class, this.bczs);
        this.bczy.btpz.aab(bl, ftd.class, this.bczt);
    }
}

