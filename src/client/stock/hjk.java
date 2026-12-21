// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.HotbarEntry$EntryMode;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class hjk
extends SFControlButton
implements jzw {
    protected final kau alhi = new kau(null);
    protected final kau alhj = new kau(null);
    public final int alhk;
    public final int alhl;
    public final ndk alhm = new hjl(this);
    protected boolean Initialized;
    protected iot alhn;
    protected iot alho;

    public hjk(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lcp lcp2, int n, int n2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, SFControlButton$Mode.Click, lcp2, null);
        this.alhk = n;
        this.alhl = n2;
    }

    protected abstract hzk lym();

    public void imx() {
        boolean bl;
        SFGuiItemClass sFGuiItemClass = this.lym().agj(this.alhk, this.alhl);
        assert (sFGuiItemClass != null);
        hrv hrv2 = this.lym().afv(this.alhk, this.alhl);
        jjn jjn2 = this.lym().afw(this.alhk, this.alhl);
        HotbarEntry$EntryMode hotbarEntry$EntryMode = jjn2.nzr();
        boolean bl2 = bl = hotbarEntry$EntryMode == HotbarEntry$EntryMode.HANDER_SHIELD;
        if (this.alhn != null && (sFGuiItemClass != this.alhn.arip || hrv2 != this.alhn.aric) || this.alhn != null && bl) {
            this.lzb();
        }
        if (this.alhn == null) {
            this.aaa(sFGuiItemClass, hrv2, false, bl);
        }
        this.lyx();
    }

    @Override
    public void lyn() {
        assert (this.Initialized);
        assert (this.lyt().anuw.otu());
        if (this.ptl()) {
            this.ptq();
        }
    }

    @Override
    public void lyo() {
        this.lyv();
    }

    protected void afu(int n, int n2) {
        this.lym().afu(n, n2);
    }

    @Override
    public abstract boolean aaa(kay var1, boolean var2);

    @Override
    public void lyp() {
    }

    public void aaa(iot iot2, boolean bl) {
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.ahp(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.alhn != null) {
            this.baq(false);
        }
        this.ahp(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        super.lyq();
        this.lyt().anuw.aaa(this, this.axfv.ozi());
    }

    @Override
    public void lyr() {
    }

    @Override
    public void lys() {
        super.lys();
        this.lym().agk(this.alhk, this.alhl);
        this.lym().bbq(true);
        jjn jjn2 = this.afw(this.alhk, this.alhl);
        if (jjn2 != null && jjn2.nzr() == HotbarEntry$EntryMode.HANDER_SHIELD && this.alhn != null) {
            this.alhn.ovx();
        }
    }

    protected final SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall lyu() {
        return this.lyt().mfz();
    }

    protected void lyv() {
        assert (this.Initialized);
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.alhn.aric == null) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.lyt().annr.amre);
        } else if (this.alhn.aric.mht() && !this.alhn.aric.mic()) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.lyt().awtk.awkj);
        }
        if (this.lyt().anuw.otu() && this.lyt().anuw.otn() == this) {
            if (!this.lyt().anuw.oto()) {
                sFColorRGBA = sFColorRGBA.newShiftedBy(this.lyt().annr.amrb);
            }
        } else if (this.own()) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.lyt().awtk.awkl);
        }
        this.alhi.abn(sFColorRGBA);
    }

    protected void lyw() {
        assert (this.Initialized);
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        SFColorRGBA sFColorRGBA2 = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.alho == null) {
            return;
        }
        if (this.alho.aric == null) {
            sFColorRGBA2 = sFColorRGBA2.newShiftedBy(this.lyt().annr.amrf);
        } else if (this.alho.aric.mht() && !this.alho.aric.mic()) {
            sFColorRGBA2 = sFColorRGBA2.newShiftedBy(this.lyt().awtk.awkj);
        }
        this.alhj.abn(sFColorRGBA2);
        if (this.alhn.aric == null) {
            sFColorRGBA = this.alho.aric != null ? sFColorRGBA.newShiftedBy(this.lyt().annr.amrf) : sFColorRGBA.newShiftedBy(this.lyt().annr.amre);
        } else if (this.alhn.aric.mht() && !this.alhn.aric.mic()) {
            sFColorRGBA = this.alho.aric == null ? sFColorRGBA.newShiftedBy(this.lyt().awtk.awkk) : sFColorRGBA.newShiftedBy(this.lyt().awtk.awkj);
        }
        if (this.lyt().anuw.otu() && this.lyt().anuw.otn() == this) {
            if (!this.lyt().anuw.oto()) {
                sFColorRGBA = sFColorRGBA.newShiftedBy(this.lyt().annr.amrb);
            }
        } else if (this.own()) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.lyt().awtk.awkl);
        }
        this.alhi.abn(sFColorRGBA);
    }

    protected void lyx() {
        jjn jjn2 = this.afw(this.alhk, this.alhl);
        if (jjn2.nzr() == HotbarEntry$EntryMode.HANDER_SHIELD) {
            ArrayList arrayList = jjn2.nyn();
            if (arrayList.size() == 2) {
                boolean bl;
                hrv hrv2 = (hrv)arrayList.get(0);
                if (hrv2 != null && ((hry)hrv2.aobs).mjg()) {
                    hrv hrv3 = (hrv)arrayList.get(1);
                    arrayList.clear();
                    arrayList.add(hrv3);
                    arrayList.add(hrv2);
                    jjn2.nzo().clear();
                    jjn2.nzo().add(hrv3.aobs);
                    jjn2.nzo().add(hrv2.aobs);
                    this.lym().mtu();
                    return;
                }
                hrv hrv4 = (hrv)arrayList.get(0);
                hrv hrv5 = (hrv)arrayList.get(1);
                boolean bl2 = false;
                boolean bl3 = false;
                boolean bl4 = bl = hrv4 == null || hrv5 == null;
                if (!bl) {
                    bl2 = !hrv4.mht() || !hrv5.mht();
                    bl3 = !hrv4.mic() || !hrv5.mic();
                }
                this.bga(bl || bl2 || bl3);
                this.lyw();
            }
            return;
        }
        hrv hrv6 = jjn2.nym();
        this.bga(hrv6 == null || !hrv6.mht() || !hrv6.mic());
        this.lyv();
    }

    protected hrv afv(int n, int n2) {
        return this.lym().afv(n, n2);
    }

    protected jjn afw(int n, int n2) {
        return this.lym().afw(n, n2);
    }

    public jjn lyy() {
        return this.lym().afw(this.alhk, this.alhl);
    }

    public iot lyz() {
        return this.alhn;
    }

    public iot lza() {
        return this.alho;
    }

    protected void aaa(SFGuiItemClass sFGuiItemClass, hrv hrv2, boolean bl, boolean bl2) {
        assert (this.alhn == null);
        if (bl2) {
            hrv hrv3;
            jjn jjn2 = this.afw(this.alhk, this.alhl);
            ArrayList arrayList = jjn2.nyn();
            hrv hrv4 = arrayList.size() > 1 ? (hrv)arrayList.get(0) : null;
            hrv hrv5 = hrv3 = arrayList.size() > 1 ? (hrv)arrayList.get(1) : null;
            if (hrv3 != null && !(hrv3 instanceof hsc) || hrv4 != null && !(hrv4 instanceof hsc)) {
                return;
            }
            this.alhn = new ipi(this.lyt(), null, SFPoint.ZERO, this.ovl(), (hsc)hrv4, (hry)(hrv4 != null ? hrv4.aobs : (SFGuiItemClass)jjn2.nzo().get(0)), true, false, false, true);
            this.alho = new ipi(this.lyt(), null, SFPoint.ZERO, this.ovl(), (hsc)hrv3, (hry)(hrv3 != null ? hrv3.aobs : (SFGuiItemClass)jjn2.nzo().get(1)), true, false, false, true);
            this.aal(this.alho);
            this.aal(this.alhn);
            this.baq(true);
            return;
        }
        if (sFGuiItemClass instanceof hry) {
            this.alhn = new ipi(this.lyt(), null, SFPoint.ZERO, this.ovl(), (hsc)hrv2, (hry)sFGuiItemClass, true, false, false, true);
        } else if (sFGuiItemClass instanceof hsa) {
            this.alhn = new iqg(this.lyt(), null, SFPoint.ZERO, (hsa)sFGuiItemClass, (hsf)hrv2, false, false);
        } else assert (false) : hrv2;
        this.aal(this.alhn);
        this.baq(true);
    }

    protected void lzb() {
        assert (this.alhn != null);
        this.baq(false);
        if (this.alhn.ouu()) {
            this.alhn.ous();
        }
        if (this.alho != null && this.alho.ouu()) {
            this.alho.ous();
        }
        this.alhn = null;
        this.alho = null;
    }

    protected void baq(boolean bl) {
        this.alhi.aaa(bl, this.alhn.arik);
        if (this.alho != null) {
            this.alhj.aaa(bl, this.alho.arik);
        }
        if (this.alhn.aric != null) {
            this.alhn.aric.mih().aaa(bl, this.alhm);
        }
        if (this.alho != null && this.alho.aric != null) {
            this.alho.aric.mih().aaa(bl, this.alhm);
        }
    }

    protected void ahp(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

