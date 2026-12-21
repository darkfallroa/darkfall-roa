// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class itg
extends kay
implements itf,
itz,
jzv {
    public duf odw;
    public final boolean aryy;
    public final SFGuiDarkfall aryz;
    public static final nkh arza = new nkh(449, 61, "gui/vendor/vendor_bar_item.dds");
    public static final nkh arzb = new nkh(102, 33, "gui/vendor/vendor_value_field.dds");
    public static final nki arzc = new nki(25, 25, "gui/vendor/vendor_button_default_normal.dds", "gui/vendor/vendor_button_default_pressed.dds");
    private final itj arzd;
    private kvo arze;
    private lez arzf;
    private ite arzg;
    private itr arzh;
    private itr arzi;
    private lft arzj;
    private SFComponentText arzk;
    private SFComponentText arzl;
    private ndk arzm = new ith(this);
    private ndk arzn = new iti(this);

    public itg(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, itj itj2, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.aryz = sFGuiDarkfall;
        this.arzd = itj2;
        this.aryy = bl;
        this.arze = new kvo((kbr)this.aryz, "Background", SFPoint.ZERO, itg.arza.btxx, arza);
        this.aal(this.arze);
        if (!this.aryy) {
            this.arzf = new lez((kbr)this.aryz, "Checkbox", SFPoint.ZERO, this.aryz.awys.bbse.btyc, this.aryz.awys, "");
            this.arzf.pti().aaa(true, this.arzm);
            this.aal(this.arzf);
        }
    }

    public void czt(int n) {
        if (this.arzh != null) {
            this.arzh.czx(n);
        }
    }

    public void akx(int n) {
        if (this.arzi != null) {
            this.arzi.czx(n * 10);
        }
    }

    public void aag(duf duf2) {
        if (this.arzg != null) {
            this.arzg.ous();
            this.arzg = null;
        }
        if (this.arzh != null) {
            this.arzh.ous();
            this.arzh = null;
        }
        if (this.arzi != null) {
            this.arzi.ous();
            this.arzi = null;
        }
        if (this.arzl != null) {
            this.arzl.ous();
            this.arzl = null;
        }
        if (this.arzj != null) {
            this.arzj.pti().aaa(false, this.arzn);
            this.arzj.ous();
            this.arzj = null;
        }
        this.odw = duf2;
        if (this.odw == null) {
            return;
        }
        this.arzg = new ite(this.aryz, "Item", SFPoint.ZERO, SFSize.btwg, this.odw, this, this.aryy);
        this.aal(this.arzg);
        this.arzh = this.odw.fnz() ? new itr(this.aryz, "Price Editor", SFPoint.ZERO, SFSize.btwg, this, 0, 5000000, 1, 1, "") : new itr(this.aryz, "Price Editor", SFPoint.ZERO, SFSize.btwg, this, 0, 100000000, 0, 10, "");
        this.arzh.aak(this.arzh.nlv());
        this.aal(this.arzh);
        this.arzh.bcu(!this.aryy);
        this.arzh.czx(this.odw.jol());
        if (this.aryy) {
            this.arzj = new lft((kbr)this.aryz, "Default Price", SFPoint.ZERO, itg.arzc.btyc, SFControlButton$Mode.Click, this.aryz.awyr, arzc);
            this.aal(this.arzj);
            this.arzj.pti().aaa(true, this.arzn);
        }
        if (this.odw.fnz() && !this.aryy) {
            this.arzi = new itr(this.aryz, "Quantity Editor", SFPoint.ZERO, SFSize.btwg, this, 0, this.odw.byd() * 10, 0, 10, "Qt");
            this.arzi.aak(this.arzi.nlv());
            this.aal(this.arzi);
            this.arzi.bcu(this.aryy);
            this.arzi.czx(this.odw.byd() * 10);
        }
        this.arzl = new SFComponentText(this.aryz, "Item Name", SFPoint.ZERO, SFSize.btwg, this.aryz.axbn.axth, SFResourceConstants.brt(this.odw.getResourceType()));
        this.aal(this.arzl);
        this.nlt();
    }

    public duf nln() {
        return this.odw;
    }

    public int nlo() {
        if (this.arzh == null) {
            return 0;
        }
        return this.arzh.nmk();
    }

    public void bct(boolean bl) {
        if (this.arzf != null) {
            this.arzf.bgn(bl);
        }
    }

    public boolean nlp() {
        if (this.arzf == null) {
            return false;
        }
        return this.arzf.ptk();
    }

    public int nlq() {
        if (this.arzi != null) {
            return this.arzi.nmk() / 10;
        }
        if (this.odw == null) {
            return 0;
        }
        return 1;
    }

    void nlr() {
        if (this.odw == null) {
            return;
        }
        this.arzd.aad(this.odw, this.nlo());
    }

    void nls() {
        this.arzf.bgn(!this.arzf.ptk());
        if (this.odw != null) {
            this.arzd.aab(this.odw, this.arzf.ptk());
        }
    }

    @Override
    public void cne() {
        if (this.arzf != null) {
            this.arzf.pti().aaa(false, this.arzm);
        }
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.nlt();
    }

    @Override
    public void lyq() {
        super.lyq();
        this.arzd.aaa(this);
    }

    void nlt() {
        this.arze.aaj(0, 0, itg.arza.btxx.W, itg.arza.btxx.H);
        if (this.arzf != null) {
            this.arzf.ahl(4, 4);
        }
        if (this.arzg != null) {
            this.arzg.aaj(27, 6, 48, 48);
        }
        int n = this.ovt() - 9;
        if (this.arzj != null) {
            this.arzj.ahl(n - this.arzj.ovt(), 18);
            n -= this.arzj.ovt() + 2;
        }
        if (this.arzh != null) {
            this.arzh.ahl(n - this.arzh.ovt(), 18);
            n -= this.arzh.ovt() + 2;
        }
        if (this.arzi != null) {
            this.arzi.ahl(n - this.arzi.ovt(), 18);
            n -= this.arzi.ovt() + 2;
        }
        int n2 = 85;
        if (this.arzl != null) {
            this.arzl.aaj(n2, 22, n - n2, 20);
        }
    }

    void bcs(boolean bl) {
    }

    public void nlu() {
        if (this.odw != null) {
            this.arzd.aae(this.odw);
        }
    }

    public final boolean aag(ipi ipi2, boolean bl) {
        if (this.arzg != null) {
            return false;
        }
        if (bl) {
            return true;
        }
        SFGUID sFGUID = ipi2.ngb().aobr;
        this.arzd.aaa(sFGUID, this);
        return false;
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        if (sFComponent instanceof ipi && this.arzg == null) {
            ipi ipi2 = (ipi)sFComponent;
            int n = ipi2.ngb().mkj().getResourceType();
            if (n == SFResourceConstants.ukv) {
                return false;
            }
            if (SFResourceConstants.bup(n)) {
                return false;
            }
            if (SFResourceConstants.erl(n)) {
                return false;
            }
            agi agi2 = ipi2.ngb().adl(4100);
            if (agi2 != null && rnc.clx(agi2.aqc())) {
                return false;
            }
            return !ipi2.nga().mjd();
        }
        return false;
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }

    @Override
    public void aaa(itr itr2) {
        if (this.odw == null) {
            return;
        }
        if (itr2 == this.arzh && !itr2.nme()) {
            this.arzd.aac(this.odw, itr2.nmk());
        } else {
            this.arzd.aaa(this.odw, itr2.nmk() / 10);
        }
    }

    @Override
    public void aae(duf duf2) {
        this.arzd.aae(duf2);
    }
}

