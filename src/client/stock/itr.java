// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.jni.SFJNIUtils;

public class itr
extends kay {
    public static final nkh asah = new nkh(88, 26, "gui/vendor/vendor_value_field.dds");
    public static final nkh asai = new nkh(16, 11, "gui/vendor/vendor_button_up_normal.dds");
    public static final nkh asaj = new nkh(16, 11, "gui/vendor/vendor_button_up_pressed.dds");
    public static final nkh asak = new nkh(16, 11, "gui/vendor/vendor_button_down_normal.dds");
    public static final nkh asal = new nkh(16, 11, "gui/vendor/vendor_button_down_pressed.dds");
    public final SFGuiDarkfall asam;
    private final itz asan;
    private kvo arze;
    private kvo asao;
    private kvo asap;
    private SFComponentText asaq;
    private SFComponentText alpr;
    kxb asar;
    private final int asas;
    private final int asat;
    private final int asau;
    private final int asav;
    private int aowi;
    private kam asaw;
    private kwy asax;
    private kwy asay;
    private kyn asaz;
    private boolean asba;
    private boolean asbb;
    private int asbc = 5;
    private int asbd = 18;
    private ndk asbe = new its(this);
    private ndk asbf = new itt(this);
    private ndk asbg = new itu(this);
    private ndk asbh = new itv(this);
    private ndk asbi = new itw(this);
    private ndk asbj = new itx(this);

    public itr(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, itz itz2, int n, int n2, int n3, int n4, String string2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.asam = sFGuiDarkfall;
        this.asan = itz2;
        this.asax = this.asam.awub;
        this.asay = this.asam.awub;
        this.asaz = this.asam.axag.bbrk;
        this.asas = n;
        this.asat = n2;
        this.aowi = 0;
        this.asau = n3;
        this.asav = n4;
        this.asbd = SFJNIUtils.bvkt.getSinglelineTextSize((String)this.asax.bapz.axka, (int)this.asax.bapz.axkb, (int)this.asax.bapz.axkc, (boolean)this.asax.bapz.axkd, (String)string2).W + this.asbc;
        this.arze = new kvo((kbr)sFGuiDarkfall, string, SFPoint.ZERO, itr.asah.btxx, asah);
        this.aal(this.arze);
        this.asaq = new SFComponentText(sFGuiDarkfall, "Prefix", this.nlw(), this.nlx(), this.asax, string2);
        this.aal(this.asaq);
        this.nmg();
    }

    public SFSize nlv() {
        return itr.asah.btxx;
    }

    private SFPoint nlw() {
        return new SFPoint(this.asbc, (itr.asah.btxx.H - this.asax.bapz.axkb - 6) / 2);
    }

    private SFSize nlx() {
        return new SFSize(this.asbd - this.asbc, this.asax.bapz.axkb + 6);
    }

    private SFPoint nly() {
        return new SFPoint(this.asbd, (itr.asah.btxx.H - this.asax.bapz.axkb - 4) / 2);
    }

    private SFSize nlz() {
        return new SFSize(itr.asah.btxx.W - this.asbd - 5 - itr.asak.btxx.W, this.asax.bapz.axkb + 4);
    }

    private SFPoint nma() {
        return new SFPoint(this.asbd + 2, 6);
    }

    private SFSize nmb() {
        return new SFSize(itr.asah.btxx.W - 2 - itr.asak.btxx.W - this.asbd, this.ovu() - 4);
    }

    private SFPoint nmc() {
        return new SFPoint(itr.asah.btxx.W - itr.asai.btxx.W, 1);
    }

    private SFPoint nmd() {
        return new SFPoint(itr.asah.btxx.W - itr.asak.btxx.W, itr.asah.btxx.H - itr.asak.btxx.H - 2);
    }

    public boolean nme() {
        return this.asar == null;
    }

    @Override
    public void cne() {
        this.nml();
        this.nmf();
        super.cne();
    }

    private void nmf() {
        if (this.asar != null) {
            this.asaw.ouj().oua().aaa(false, this.asbe);
            this.asar.ous();
            this.asar = null;
            this.asaw = null;
        }
        if (this.asao != null) {
            this.asao.ova().aaa(false, this.asbf);
            this.asao.ovd().aaa(false, this.asbg);
            this.asao.ous();
            this.asao = null;
        }
        if (this.asap != null) {
            this.asap.ova().aaa(false, this.asbh);
            this.asap.ovd().aaa(false, this.asbi);
            this.asap.ous();
            this.asap = null;
        }
        if (this.alpr != null) {
            this.alpr.ous();
            this.alpr = null;
        }
    }

    private void nmg() {
        this.nmf();
        this.alpr = new SFComponentText(this.axfv, "Label", this.nly(), this.nlz(), this.asax, "");
        this.aal(this.alpr);
    }

    private void nmh() {
        this.nmf();
        this.asao = new kvo((kbr)this.asam, "Up", this.nmc(), itr.asai.btxx, asai);
        this.aal(this.asao);
        this.asao.ova().aaa(true, this.asbf);
        this.asao.ovd().aaa(true, this.asbg);
        this.asap = new kvo((kbr)this.asam, "Down", this.nmd(), itr.asak.btxx, asak);
        this.aal(this.asap);
        this.asap.ova().aaa(true, this.asbh);
        this.asap.ovd().aaa(true, this.asbi);
        this.asar = new kxb(this.asam, "Editor", this.nma(), this.nmb(), this.asaz, 10);
        this.asaw = new kam(this.asar, (double)this.asas / 10.0, (double)this.asat / 10.0, (double)this.aowi / 10.0, this.asau);
        this.asar.aaa(this.asaw.oui());
        this.asaw.ouj().oua().aaa(true, this.asbe);
        this.aal(this.asar);
    }

    public void bcu(boolean bl) {
        if (bl == this.nme()) {
            return;
        }
        if (bl) {
            this.nmg();
        } else {
            this.nmh();
        }
    }

    void nmi() {
        int n = (int)(this.asaw.ouj().oub() * 10.0);
        if (n != this.aowi) {
            this.aowi = n;
            this.asan.aaa(this);
        }
    }

    public int nmj() {
        return this.asav;
    }

    public int nmk() {
        return this.aowi;
    }

    public void czx(int n) {
        if (n != this.aowi) {
            if (n < this.asas) {
                n = this.asas;
            }
            if (n > this.asat) {
                n = this.asat;
            }
            this.aowi = n;
            if (this.asar != null) {
                this.asaw.ouj().ahg((double)this.aowi / 10.0);
            }
            if (this.alpr != null) {
                if (this.asau == 0) {
                    this.alpr.bdx("" + this.aowi / 10);
                } else {
                    this.alpr.bdx(this.aowi / 10 + "." + this.aowi % 10);
                }
            }
            this.asan.aaa(this);
        }
    }

    private void nml() {
        if (this.asbb) {
            this.asam.axlm.aab(false, this.asbj);
        }
        this.asbb = false;
    }

    private void bcv(boolean bl) {
        this.nml();
        this.asba = bl;
        this.asam.axlm.aab(true, this.asbj);
        this.asbb = true;
    }

    @Override
    public void lyq() {
        super.lyq();
        if (this.asar != null && !this.asar.owp()) {
            kay kay2 = this;
            for (kay kay3 = this.ovj(); kay3 != null; kay3 = kay3.ovj()) {
                kay3.aar(kay2);
                kay2 = kay3;
            }
            this.asam.axkj.aag(new ity(this));
        }
    }

    void nmm() {
        if (!this.asbb) {
            return;
        }
        if (this.asba) {
            this.czx(this.nmk() + this.nmj());
        } else {
            this.czx(this.nmk() - this.nmj());
        }
    }

    void nmn() {
        if (this.asao != null) {
            this.asao.aag(asai);
        }
        this.nml();
    }

    void nmo() {
        if (this.asap != null) {
            this.asap.aag(asak);
        }
        this.nml();
    }

    void nmp() {
        if (this.asao == null) {
            return;
        }
        if (this.asam.pad()) {
            this.asao.aag(asaj);
            this.czx(this.nmk() + this.nmj());
            this.bcv(true);
        } else {
            this.asao.aag(asai);
            this.nml();
        }
    }

    void nmq() {
        if (this.asap == null) {
            return;
        }
        if (this.asam.pad()) {
            this.asap.aag(asal);
            this.czx(this.nmk() - this.nmj());
            this.bcv(false);
        } else {
            this.asap.aag(asak);
            this.nml();
        }
    }
}

