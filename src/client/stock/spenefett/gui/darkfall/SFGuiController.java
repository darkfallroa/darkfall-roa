// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import spenefett.gui.darkfall.SFGuiController$ModeEnum;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.spenefett.SFApplicationWindow;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.jni.SFJNStub;

public class SFGuiController {
    public static final hhq anlz = hhq.akxy;
    public final SFGUID anma;
    public final nda anmb;
    public final njj anmc;
    public final njj anmd;
    public final njj anme;
    private final SFApplicationWindow anmf;
    private final lid anmg;
    private final loh anmh;
    private final neq anmi = new neq();
    private final ndk anmj = new hpk(this);
    private final ndf anmk = new hpl(this);
    private final ndf anml = new hpm(this);
    private final ndf anmm = new hpn(this);
    private final lmh anmn = new hpo(this);
    public boolean amkw;
    private SFGUID aom;
    private int dfe;
    private SFGUID aaea;
    private SFGUID aaef;
    private SFGUID aaed;
    private SFGUID anmo;
    private SFGUID anmp;
    private SFGUID aaee;
    private boolean Playing;
    public boolean anmq = true;
    public String[] anmr;
    private lhs anms;
    public lnd anmt;
    public lms anmu;
    private SFGuiController$ModeEnum anmv = SFGuiController$ModeEnum.NONE;
    public boolean anmw;
    private int anmx;
    public boolean dvo = false;
    private float crhp = -1.0f;

    public SFGuiController(SFGUID sFGUID, nda nda2, njj njj2, njj njj3, njj njj4, njj njj5) {
        assert (SFDarkfallConfig.bpki.x < SFDarkfallConfig.bpkj.x);
        assert (SFDarkfallConfig.bpki.y < SFDarkfallConfig.bpkj.y);
        assert (SFDarkfallConfig.bpki.z < SFDarkfallConfig.bpkj.z);
        this.anma = sFGUID;
        this.anmb = nda2;
        this.anmc = njj2;
        this.anmd = njj3;
        this.anme = njj4;
        this.anmh = new loh(net.boyt, this.anmc);
        this.anmf = new SFApplicationWindow(this.anmi, this.anmc, this.anmd);
        Object object = nfb.bqdo.fjh();
        if (SFDarkfallConfig.sah()) {
            object = (String)object + " (Standalone)";
        }
        this.anmf.beg((String)object);
        this.anmg = new lid(this.anma, this.anmb, this.anmi, njj5, "gui/generic_error.dds");
        this.amkw = true;
        this.bal(true);
        this.anmc.btqb.aah(gwg.aas(this.anmc.btqa, net.bowd));
    }

    public final void mfs() {
        assert (this.amkw);
        this.aaa(SFGuiController$ModeEnum.NONE);
        this.anmf.pwn();
        this.anmh.qjs();
        this.bal(false);
        this.amkw = false;
    }

    public final void aac(double d, double d2, int n) {
        assert (this.amkw);
        this.anmi.aaf(d, d2, n);
        this.anmg.pyg();
    }

    public void baz(boolean bl) {
        if (bl == this.Playing) {
            return;
        }
        this.Playing = bl;
        this.mft();
    }

    public void bba(boolean bl) {
        if (bl == this.anmq) {
            return;
        }
        this.anmq = bl;
        this.mfu();
    }

    private void mft() {
        if (this.Playing && this.anmr == null) {
            this.anmc.btqb.aah(etu.aab(this.anmc.btqa, net.bpda));
        }
        this.mfv();
    }

    private void mfu() {
        this.mfv();
    }

    public void mfv() {
        SFGuiController$ModeEnum sFGuiController$ModeEnum = this.mfw();
        this.aaa(sFGuiController$ModeEnum);
    }

    private SFGuiController$ModeEnum mfw() {
        if (!this.anmq) {
            return SFGuiController$ModeEnum.NONE;
        }
        if (this.anmt == null) {
            return SFGuiController$ModeEnum.NONE;
        }
        if (SFDarkfallConfig.aat && !this.anmw) {
            return SFGuiController$ModeEnum.CHCR;
        }
        if (this.anmr == null) {
            return SFGuiController$ModeEnum.NONE;
        }
        if (!this.Playing) {
            return SFGuiController$ModeEnum.NONE;
        }
        return SFGuiController$ModeEnum.GAME;
    }

    private void aaa(SFGuiController$ModeEnum sFGuiController$ModeEnum) {
        if (sFGuiController$ModeEnum == this.anmv) {
            return;
        }
        this.anmv = sFGuiController$ModeEnum;
        this.mfx();
    }

    private void xtq() {
        if (SFDarkfallConfig.bpjd || this.crhp >= 0.0f) {
            return;
        }
        float f = SFDarkfallConfig.bpjc;
        float f2 = Math.max(1.0f, Math.min(2.0f, (float)SFDarkfallConfig.bpjb / 1080.0f));
        float f3 = Math.max(f, f2);
        if (f3 == f) {
            return;
        }
        this.crhp = f;
        SFDarkfallConfig.cxie = f3;
        SFDarkfallConfig.bpjc = f3;
        SFJNStub.setGUIScaling(f3, false);
    }

    private void xtr() {
        if (this.crhp < 0.0f) {
            return;
        }
        float f = this.crhp;
        this.crhp = -1.0f;
        SFDarkfallConfig.cxie = 0.0f;
        SFDarkfallConfig.bpjc = f;
        SFJNStub.setGUIScaling(f, false);
    }

    private void mfx() {
        switch (this.anmv.ordinal()) {
            case 0: {
                assert (this.anms != null);
                if (this.anms != null) {
                    this.anms.pxx();
                }
                this.anms = null;
                this.xtr();
                assert (this.anmc.btpz.ryn() == this.anmx);
                break;
            }
            case 1: {
                assert (this.anms == null);
                this.xtr();
                this.anmx = this.anmc.btpz.ryn();
                this.anms = new SFGuiManagerDarkfall(this.anma, this.anmb, this.anmi, this.anmt, this.anmu, this.anmf, this.anmh.becc, this.anmc, this.anme, this.anmg, this.aom, this.dfe, this.aaea, this.aaef, this.aaed, this.aaee, this.anmo, this.anmp, this.anmr, this.dvo);
                this.anmc.btqb.aah(fpr.aaf(this.anmc.btqa, net.bowd));
                break;
            }
            case 2: {
                assert (this.anms == null);
                this.anmx = this.anmc.btpz.ryn();
                this.xtq();
                this.anms = new hij(this.anma, this.anmb, this.anmi, this.anmt, this.anmf, this.anmh.becc, this.anmc, this.anme, this.anmg, this.anmj);
                break;
            }
            default: {
                assert (false) : this.anmv;
                break;
            }
        }
    }

    private void aab(boolean bl, SFGUID sFGUID, int n) {
        this.anmc.btqb.aah(bl ? fza.aae(this.anmc.btqa, sFGUID, n) : fzd.aaf(this.anmc.btqa, sFGUID, n));
    }

    public void aah(dxb dxb2) {
        this.aom = dxb2.aadx;
        this.dfe = dxb2.dfe;
        this.aaea = dxb2.aaea;
        this.aaef = dxb2.aaef;
        this.aaed = dxb2.aaed;
        this.aaee = dxb2.aaee;
        this.anmo = dxb2.aaeb;
        this.anmp = dxb2.aaec;
    }

    private void bal(boolean bl) {
        this.aab(bl, net.bowd, 1);
        lmc lmc2 = this.anmh.becc;
        lmc2.aaa(bl, lll.bdbr, this.anmn);
        this.anmc.btpz.aab(bl, gwh.class, this.anml);
        this.anmc.btpz.aab(bl, etv.class, this.anmm);
        this.anmc.btpz.aab(bl, ftf.class, this.anmk);
    }
}

