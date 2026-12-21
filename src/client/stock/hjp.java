// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.HotbarEntry;
import spenefett.gui.darkfall.managers.HotbarEntry$EntryMode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hjp
extends hjk {
    private final jus alig;

    public hjp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lcp lcp2, int n, int n2, jus jus2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, lcp2, n, n2);
        this.alig = jus2;
    }

    @Override
    protected hzk lym() {
        return this.lyu().aogg;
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

    @Override
    public boolean aaa(kay kay2, boolean bl) {
        if (kay2 instanceof ifm) {
            if (!bl) {
                this.aad(this.lyt().anuw.otp());
                this.afu(this.alhk, this.alhl);
                return false;
            }
        } else {
            if (kay2 instanceof ihr) {
                ihr ihr2 = (ihr)kay2;
                return ihr2.aaa(this, bl);
            }
            return false;
        }
        return true;
    }

    @Override
    public void aaa(iot iot2, boolean bl) {
        if (((HotbarEntry)this.lyy()).aas(iot2.aric)) {
            return;
        }
        if (((HotbarEntry)this.lyy()).nzr() == HotbarEntry$EntryMode.HANDER_SHIELD) {
            return;
        }
        this.lzh();
    }

    @Override
    public void lyr() {
        if (this.lyt().anuw.otn() != this) {
            this.lzh();
        }
    }

    public void lzh() {
        if (this.alig == null) {
            return;
        }
        HotbarEntry hotbarEntry = (HotbarEntry)this.afw(this.alhk, this.alhl);
        SFPoint sFPoint = this.ovk();
        SFPoint sFPoint2 = this.axfv.pah();
        SFPoint sFPoint3 = new SFPoint(sFPoint2.X - sFPoint.X, sFPoint2.Y - 9 - sFPoint.Y);
        this.alig.mfo();
        this.alig.aaf(sFPoint3, hotbarEntry.nyn().size());
        this.alig.aad(hotbarEntry);
        if (hotbarEntry.nzr() == HotbarEntry$EntryMode.HANDER_SHIELD) {
            this.alig.ors().naj();
            this.alig.mfp();
        }
    }

    @Override
    public void lys() {
        super.lys();
    }
}

