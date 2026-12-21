// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityElementAddOnAdditionValidationResult;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.structure.SFBuildingStructure;
import spenefett.gamelogic.framework.object.structure.SFObeliskAltarStructure;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bmi {
    public bmk kwc = null;
    private int kwd = -1;
    private dqd kwe = null;
    private ekm MessageDelegator = null;
    private SFCityServer kwf = null;
    private double kwg = -1.7976931348623157E308;
    private static final double kwh = 1.0;

    public bmi(bmk bmk2) {
        this.kwc = bmk2;
    }

    public void dxo() {
        if (this.kwe != null) {
            this.kwc.afq(this.dyj());
            this.kwc.aue(this.dxx());
            this.kwc.setEnabled(this.isEnabled());
            this.kwc.dyt();
            this.kwc.aau(this.dxy());
            this.kwc.afr(this.dxz());
        }
    }

    public boolean dxp() {
        if (this.kwc == null) {
            return false;
        }
        return this.kwe.dxx() == this.kwc.dya();
    }

    public int atv(int n) {
        return this.kwc.dyx();
    }

    public int dxq() {
        return this.kwd;
    }

    public void atw(int n) {
        this.kwd = n;
    }

    public bmk dxr() {
        return this.kwc;
    }

    public void aab(bmk bmk2) {
        this.kwc = bmk2;
    }

    public void dxs() {
        assert (this.MessageDelegator != null);
        this.kwe = this.dxu();
        assert (this.dxv() != null);
        this.kwe.aab(this.dxv());
        assert (this.kwe != null);
        this.kwe.setGUID(this.MessageDelegator.kbu());
        this.kwe.aab(this.kwc);
        this.kwe.atw(this.kwd);
        this.MessageDelegator.aaa(this.kwe);
        this.kwe.jiv();
    }

    public void dxt() {
        assert (this.MessageDelegator != null);
        this.kwe = this.dxu();
        assert (this.dxv() != null);
        this.kwe.aab(this.dxv());
        assert (this.kwe != null);
        this.kwe.setGUID(this.MessageDelegator.kbu());
        this.kwe.aab(this.kwc);
        this.kwe.atw(this.kwd);
        this.MessageDelegator.aaa(this.kwe);
        this.kwe.dxt();
    }

    public ekm getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    private dqd dxu() {
        assert (this.kwc.dyx() > 0);
        if (SFGamelogicInfo.sby().adz(this.kwc.dyx(), SFResourceConstants.uxq)) {
            return new dqb();
        }
        if (SFGamelogicInfo.sby().adz(this.kwc.dyx(), SFResourceConstants.utv)) {
            return new dqc();
        }
        if (SFGamelogicInfo.sby().adz(this.kwc.dyx(), SFResourceConstants.urw)) {
            return new dqa();
        }
        if (SFGamelogicInfo.sby().adz(this.kwc.dyx(), SFResourceConstants.uuo)) {
            return new SFObeliskAltarStructure();
        }
        if (SFGamelogicInfo.sby().adz(this.kwc.dyx(), SFResourceConstants.uue)) {
            return new dqj();
        }
        return new SFBuildingStructure();
    }

    public SFCityServer dxv() {
        return this.kwf;
    }

    public void aab(SFCityServer sFCityServer) {
        this.kwf = sFCityServer;
    }

    public boolean dxw() {
        return this.kwe.dxx() >= 0;
    }

    public int dxx() {
        return this.kwe.dxx();
    }

    public long dxy() {
        return this.kwe.dxy();
    }

    public float dxz() {
        return this.kwe.dxz();
    }

    public int dya() {
        return this.kwc.dya();
    }

    public boolean dyb() {
        return this.kwc.dyb();
    }

    public void ahu(boolean bl) {
        this.kwc.ahu(bl);
    }

    public boolean acr(double d) {
        return this.kwg + 1.0 < d;
    }

    public float acs(double d) {
        return (float)(this.kwg + 1.0 - d);
    }

    public double dyc() {
        return this.kwg;
    }

    public void act(double d) {
        this.kwg = d;
    }

    public void dyd() {
        assert (this.kwe != null);
        assert (this.kwe.dxx() + 1 <= this.kwc.dya());
        if (this.kwe.dxx() + 1 == 0) {
            this.kwe.jik();
        } else {
            this.kwe.ccz(this.kwe.dxx() + 1);
        }
    }

    public void dye() {
        assert (this.kwe != null);
        assert (this.kwe.dxx() >= 0);
        if (this.kwe.dxx() - 1 == -1) {
            this.dyf();
        } else {
            this.kwe.ccz(this.kwe.dxx() - 1);
        }
    }

    public void dyf() {
        this.kwe.dyf();
    }

    public int dyg() {
        return this.kwe.dyg();
    }

    public boolean isEnabled() {
        return this.kwe.isEnabled();
    }

    public bbk[] dyh() {
        if (this.kwe.gwy() == null) {
            return null;
        }
        bbk[] bbkArray = new bbk[this.kwe.gwy().cor().size()];
        this.kwe.gwy().cor().toArray(bbkArray);
        return bbkArray;
    }

    public dqd dyi() {
        return this.kwe;
    }

    public void ajy(SFGUID sFGUID) {
        if (this.kwe != null) {
            this.kwe.ajy(sFGUID);
        }
    }

    public float dyj() {
        if (this.kwe == null) {
            return 0.0f;
        }
        return this.kwe.dyj();
    }

    public float getMaxHealth() {
        if (this.kwe == null) {
            return 0.0f;
        }
        return this.kwe.getMaxHealth();
    }

    public void aab(dqd dqd2) {
        this.kwe = dqd2;
    }

    public void aah(int n, SFGUID sFGUID) {
        bmj bmj2 = new bmj(n, sFGUID);
        this.kwc.aaa(bmj2);
    }

    public SFCityElementAddOnAdditionValidationResult dyk() {
        return this.kwe.dyk();
    }

    public boolean dyl() {
        if (this.kwe == null) {
            return false;
        }
        return this.kwe.dyl();
    }

    public boolean dym() {
        if (this.kwe == null) {
            return false;
        }
        return this.kwe.dym();
    }

    public boolean dyn() {
        if (this.kwe == null) {
            return false;
        }
        return this.kwe.dyn();
    }
}

