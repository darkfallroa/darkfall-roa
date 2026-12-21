// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public final class rlu {
    private static final double cnwu = 1.0;
    private static final double cnwv = 5.0;
    private final cux cnww;
    private double cbd = 0.0;
    private int cnwx = 0;
    private SFGUID cnwy = null;
    private SFGUID cnwz = null;

    public rlu(cux cux2) {
        this.cnww = cux2;
    }

    public void doTick(SFGameTime sFGameTime) {
        int n;
        cdl cdl2;
        if (sFGameTime.TotalTime < this.cbd) {
            return;
        }
        this.cbd = sFGameTime.TotalTime + 1.0;
        if (bsb.mqj <= 0 || SFSkillConstants.vxx <= 0) {
            return;
        }
        if (!this.cnww.fnf() || this.cnww.gdz() == null || this.cnww.bes() == null) {
            this.cnwy = null;
            return;
        }
        if (this.cnww.gvx() == null) {
            return;
        }
        afx afx2 = this.cnww.gvx().adi(4720);
        if (afx2 != null && afx2.aop() != 0) {
            this.cnwy = null;
            return;
        }
        if (bsb.mqr > 0 && !this.cnww.gvx().acq(bsb.mqr)) {
            this.cnwy = null;
            return;
        }
        if (this.cnww.gvx().acq(bsb.mqj)) {
            this.cnwy = null;
            return;
        }
        if (this.cnwy != null) {
            nhv.aav(5, "SFAutoEatHandler", "doTick() No Nourishment after eating from " + String.valueOf(this.cnwy) + " for " + String.valueOf(this.cnww.getGUID()) + "; auto-eat stops for that stack.");
            this.cnwz = this.cnwy;
            this.cnwy = null;
        }
        if ((cdl2 = this.cnww.hag()) == null || !(cdl2.fgb() instanceof cdx)) {
            return;
        }
        cdx cdx2 = (cdx)cdl2.fgb();
        cdi cdi2 = cdx2.aaj(SFPaperdollConstants$LayerTypes.LAYER_FOOD);
        if (cdi2 == null || cdi2.byd() <= 0 || !cdi2.fnz()) {
            return;
        }
        if (this.cnwz != null) {
            if (this.cnwz.equals(cdi2.getGUID())) {
                return;
            }
            this.cnwz = null;
        }
        if (!rlu.faa(n = cdi2.getResourceType())) {
            return;
        }
        if (cdx2.fmj() == null || !cdx2.fmj().aso(cdi2.getGUID())) {
            return;
        }
        int n2 = this.xaq();
        if (n2 <= 0) {
            return;
        }
        float f = cuq.aaa(this.cnww, n);
        if (f <= 0.0f) {
            return;
        }
        this.aab(n2, cdi2.getGUID(), f);
        this.cbd = sFGameTime.TotalTime + 5.0;
        this.cnwy = cdi2.getGUID();
        if (!cdx2.abk(cdi2.getGUID(), 1)) {
            nhv.aav(5, "SFAutoEatHandler", "doTick() Could not take the meal " + String.valueOf(cdi2.getGUID()) + " from the food slot of " + String.valueOf(this.cnww.getGUID()));
            return;
        }
        aiq aiq2 = this.cnww.bes();
        if (aiq2 != null) {
            aiq2.aaa(SFSkillConstants.vxx, n, (SFVector3)null);
        }
    }

    public static boolean faa(int n) {
        if (n <= 0) {
            return false;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree.adz(n, SFResourceConstants.ukd)) {
            return false;
        }
        return sFListItemTree.adz(n, SFResourceConstants.ukq) || sFListItemTree.adz(n, SFResourceConstants.ukr);
    }

    public static afx aaa(afq afq2) {
        if (afq2 == null) {
            return null;
        }
        afx afx2 = afq2.adi(4720);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(4720);
            afq2.aab(afx2);
        }
        return afx2;
    }

    private int xaq() {
        if (this.cnwx <= 0) {
            this.cnwx = SFGamelogicInfo.sbw().arm("f_Consume Food");
        }
        return this.cnwx;
    }

    private void aab(int n, SFGUID sFGUID, float f) {
        ekm ekm2 = this.cnww.getMessageDelegator();
        fnm fnm2 = (fnm)ekm2.aap(9225, this.cnww.getGUID(), ekm2.getGUID());
        fnm2.hig = n;
        fnm2.ahvp = 0;
        fnm2.SourceObjectGUID = this.cnww.getGUID();
        fnm2.TargetObjectGUID = sFGUID;
        fnm2.hjk = this.cnww.getGUID();
        fnm2.hjl = this.cnww.getResourceType();
        fnm2.hjm = SFSkillConstants.vxx;
        fnm2.hjo = ekm2.fcs().TickCount;
        fnm2.ahud = f;
        ekm2.abf(fnm2);
    }
}

