// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ita
extends koc {
    public static final nkh arxx = new nkh(335, 36, "gui/vendor/vendor_bar_category.dds");
    public static final nkh arxy = new nkh(335, 36, "gui/vendor/vendor_bar_category.dds");
    public static final nki arxz = new nki(25, 25, "gui/vendor/vendor_button_edit_normal.dds", "gui/vendor/vendor_button_edit_pressed.dds");
    private static final int arya = 10;
    private static final int aryb = 8;
    private static final int aryc = 8;
    private static final int aryd = 6;
    private final ist arye;
    private kvo aoyk;
    private lft aryf;
    private SFComponentText aryg;
    let aryh;
    private final SFGuiDarkfall aryi;
    private final boolean aryj;
    private boolean aryk = false;
    private String aryl;
    private ndk arym = new itb(this);
    private ndn aryn = new itc(this);

    public ita(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ist ist2, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.awym);
        this.aryi = sFGuiDarkfall;
        this.arye = ist2;
        this.aryj = bl;
        this.aryl = "";
        this.aoyk = new kvo((kbr)this.aryi, "Background", SFPoint.ZERO, ita.arxx.btxx, arxx);
        this.aal(this.aoyk);
        this.aryg = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.awub, "");
        this.aal(this.aryg);
        if (this.aryj) {
            this.aryf = new lft((kbr)sFGuiDarkfall, "Edit Button", SFPoint.ZERO, ita.arxz.btyc, SFControlButton$Mode.Click, this.aryi.awyr, arxz);
            this.aryf.pti().aaa(true, this.arym);
            this.aal(this.aryf);
        }
        this.nli();
    }

    @Override
    public void cne() {
        this.nlk();
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.nli();
    }

    @Override
    public void lyq() {
        super.lyq();
        this.arye.aaa(this);
    }

    public String getLabel() {
        return this.aryl;
    }

    public void bbl(String string) {
        if (this.aryg != null) {
            this.aryg.bdx(string);
        }
        if (this.aryh != null && !this.aryh.pvj().mvl().equals(string)) {
            this.aryh.pvj().bao(string);
        }
        this.aryl = string;
    }

    void nli() {
        int n;
        SFComponent sFComponent;
        if (this.ovt() < 50) {
            return;
        }
        if (this.ovu() < 10) {
            return;
        }
        int n2 = 8;
        if (this.aryf != null) {
            this.aryf.ahl(n2, (this.ovu() - ita.arxz.btyc.H) / 2);
            n2 += ita.arxz.btyc.W + 2;
        }
        if (this.aryh != null) {
            sFComponent = this.aryh;
            n = 6;
        } else if (this.aryg != null) {
            sFComponent = this.aryg;
            n = 8;
        } else {
            return;
        }
        sFComponent.aaj(n2, n, this.ovt() - 2 * n2, this.ovu() - 2 * n);
    }

    private void nlj() {
        if (this.aryg != null) {
            this.aryg.ous();
            this.aryg = null;
        }
        if (this.aryh == null) {
            this.aryh = new let(this.aryi, null, SFPoint.ZERO, SFSize.btwg, this.aryi.axag, 50);
            this.aryh.pvj().bao(this.getLabel());
            this.aryh.pvm().aaa(true, this.aryn, 13, SFKeyModifier.SetOfNone);
            this.aal(this.aryh);
            this.aryh.pvj().mvn();
            kay kay2 = this.ovj();
            kay kay3 = this;
            while (kay2 != null) {
                kay2.aar(kay3);
                kay3 = kay2;
                kay2 = kay3.ovj();
            }
            this.aryi.axkj.aag(new itd(this));
        }
        this.nli();
    }

    private void nlk() {
        if (this.aryh != null) {
            this.aryh.pvm().aaa(false, this.aryn, 13, SFKeyModifier.SetOfNone);
            this.aryh.ous();
            this.aryh = null;
        }
        if (this.aryg == null) {
            this.aryg = new SFComponentText(this.aryi, "Catgeory Name", SFPoint.ZERO, SFSize.btwg, this.aryi.awub, this.getLabel());
            this.aal(this.aryg);
        }
        this.nli();
    }

    void nll() {
        if (!this.aryj) {
            return;
        }
        if (this.aryh == null) {
            this.nlj();
        } else {
            String string = this.aryh.pvj().mvl().trim();
            this.nlk();
            if (string.length() > 0) {
                this.bbl(string);
                this.arye.aab(this);
            }
        }
    }

    public void bcs(boolean bl) {
        if (this.aryk == bl) {
            return;
        }
        this.aryk = bl;
        this.aoyk.aag(this.aryk ? arxy : arxx);
        if (this.aryk) {
            this.aoyk.abw(this.aryi.annr.amrb);
        } else {
            this.nlk();
            this.aoyk.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        }
    }
}

