// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.components.SFHideBackgroundBinding;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sed
extends lay {
    public static final int cuyr = jqw.avoo.W;
    private static final int cuys = 40;
    private static final int cuyt = 6;
    private static final int cuyu = 18;
    private static final int cuyv = 16;
    private static final int cuyw = 14;
    private static final int cuyx = 4;
    private static final int cuyy = 16;
    private static final int cuyz = 1;
    private final SFGuiDarkfall cuza;
    private final kvo cuzb;
    private final SFComponentBorder cuzc;
    private final kyo cuzd;
    private final SFControlButton cuze;
    private final jbe cuzf;
    private final kvo[][] cuzg = new kvo[cuyr][];
    private final SFComponentText[] cuzh = new SFComponentText[cuyr];
    private final SFHideBackgroundBinding cuzi;
    private final ndk cuzj = new see(this);
    private final ndk cuzk = new sef(this);
    private final ndk cuzl = new seg(this);

    public static SFSize aat(SFGuiDarkfall sFGuiDarkfall) {
        int n = 10 + sed.aau(sFGuiDarkfall) + 4 + 16 + 6;
        return new SFSize(Math.max(6 + cuyr * 40 + 6, n), 78);
    }

    private static int aau(SFGuiDarkfall sFGuiDarkfall) {
        return sFGuiDarkfall.aaa((kbp)sFGuiDarkfall.awtk.awin, (String)nfb.brsj.fjh()).W + 4;
    }

    public sed(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint) {
        super(sFGuiDarkfall, string, sFPoint, sed.aat(sFGuiDarkfall));
        int n;
        this.cuza = sFGuiDarkfall;
        int n2 = this.ovt();
        int n3 = this.ovu();
        this.cuzb = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n2, n3), sFGuiDarkfall.awtk.awmg);
        this.cuzb.abw(qyi.ckbm);
        this.aal(this.cuzb);
        qyi.aaa(this.cuzb, n2, n3);
        this.cuzc = new SFComponentBorder(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n2, n3), sFGuiDarkfall.axcr);
        this.aal(this.cuzc);
        int n4 = 6;
        int n5 = 32;
        for (n = 0; n < cuyr; ++n) {
            int n6 = 6 + n * 40;
            int n7 = 16;
            int n8 = 40;
            int n9 = 56;
            int n10 = n6;
            int n11 = 18;
            int n12 = 40;
            int n13 = 14;
            this.cuzg[n] = new kvo[]{this.aac(n6, n7, n8, n9, sjj.cwck), this.aac(n6, n7, n8, 1, sjj.cwby), this.aac(n6, n7 + n9 - 1, n8, 1, sjj.cwby), this.aac(n6, n7, 1, n9, sjj.cwby), this.aac(n6 + n8 - 1, n7, 1, n9, sjj.cwby)};
            SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n10, n11), new SFSize(n12, n13), new kxa(sFGuiDarkfall.awtk.awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE), "");
            this.aal(sFComponentText);
            this.cuzh[n] = sFComponentText;
        }
        this.cuzf = new seh(this, sFGuiDarkfall, null, new SFPoint(n4, n5), cuyr, 1, new SFSize(40, 40), new nkh(32, 32, "gui/hotbar_tile.dds", true, true), false, sFGuiDarkfall);
        this.aal(this.cuzf);
        n = sed.aau(sFGuiDarkfall);
        this.cuzd = new kyo(sFGuiDarkfall, null, new SFPoint(10, 3), new SFSize(n, 16), new kyp(sFGuiDarkfall.awtk.awin, sjj.cwcb, sjj.cwcb.newShiftedBy(sFGuiDarkfall.awtk.awnm), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false, new SFSize(1, 1)), nfb.brsj.fjh());
        this.aal(this.cuzd);
        this.cuze = new lft((kbr)sFGuiDarkfall, null, new SFPoint(n2 - 6 - 16, 1), new SFSize(16, 16), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.anil);
        this.aal(this.cuze);
        this.cuzi = new SFHideBackgroundBinding(sFGuiDarkfall, SFDocumentOptionsGui$HideBackgroundWindow.WeaponBar).abz(this.cuzb).abz(this.cuzc).aca(this.cuzd);
    }

    private kvo aac(int n, int n2, int n3, int n4, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo((kbr)this.cuza, null, new SFPoint(n, n2), new SFSize(n3, n4), this.cuza.awtk.awhl);
        kvo2.abi((float)n3 / 32.0f, (float)n4 / 32.0f);
        kvo2.abw(sFColorRGBA);
        this.aal(kvo2);
        return kvo2;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.cuzi.bdb(true);
        this.yjw();
        this.yjv();
    }

    @Override
    public void cne() {
        this.cuzi.bdb(false);
        this.bal(false);
        super.cne();
    }

    @Override
    public void lzu() {
        if (this.aab((SFComponent)this.cuze, this.ovk())) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.cuza.axba, this.yjx() >= 0 ? nfb.bqvh.fjh() : nfb.bqte.fjh()));
            this.cuza.aaa(null, linkedList);
            return;
        }
        super.lzu();
    }

    void yjv() {
        for (int i = 0; i < cuyr; ++i) {
            this.cuzh[i].bdx(jbe.fpo(i));
        }
    }

    void yjw() {
        for (int i = 0; i < cuyr; ++i) {
            boolean bl = this.fpp(i);
            for (kvo kvo2 : this.cuzg[i]) {
                kvo2.bew(!bl);
            }
        }
    }

    private boolean fpp(int n) {
        hsc hsc2 = this.cuza.mfz().aofz.oeo();
        if (hsc2 == null || hsc2.aobs == null) {
            return false;
        }
        jrc jrc2 = (jrc)this.nse().afw(0, n);
        if (jrc2 == null) {
            return false;
        }
        SFGuiItemClass sFGuiItemClass = jrc2.oqe();
        return sFGuiItemClass != null && sFGuiItemClass == hsc2.aobs;
    }

    private int yjx() {
        for (int i = 0; i < cuyr; ++i) {
            if (!this.fpp(i)) continue;
            return i;
        }
        return -1;
    }

    void yjy() {
        hjr hjr2;
        int n = this.yjx();
        hjr hjr3 = hjr2 = n >= 0 ? this.cuzf.aro(0, n) : null;
        if (hjr2 != null) {
            hjr2.lzi();
        } else {
            hmb.aao(this.cuza);
        }
    }

    private jqw nse() {
        return this.cuza.mfz().aogh;
    }

    private void bal(boolean bl) {
        this.nse().oph().aaa(bl, this.cuzj);
        this.cuza.mfz().aofz.odx().aaa(bl, this.cuzj);
        this.cuze.pti().aaa(bl, this.cuzl);
        this.nse().opj().aaa(bl, this.cuzk);
    }
}

