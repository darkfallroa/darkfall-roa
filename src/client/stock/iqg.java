// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFCursor;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;

public class iqg
extends iot {
    private final seq ctoy = new iqh(this);
    private boolean Initialized;
    private seo ctoz;

    public iqg(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, hsa hsa2, hsf hsf2, boolean bl, boolean bl2) {
        super(sFGuiDarkfall, string, sFPoint, null, hsf2, hsa2, false, bl, bl2);
        this.ctoz = new seo(sFGuiDarkfall, this, this.ctoy);
        this.imx();
    }

    public hsf nhb() {
        return (hsf)this.aric;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.ctoz.abg();
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected boolean aab(kay kay2, boolean bl) {
        if (!super.aab(kay2, bl)) {
            return false;
        }
        if (kay2 instanceof ihr) {
            ihr ihr2 = (ihr)kay2;
            return ihr2.aab(this, bl);
        }
        if (kay2 instanceof iav) {
            iav iav2 = (iav)kay2;
            return iav2.aaa(this, bl);
        }
        return false;
    }

    @Override
    protected void nfk() {
        this.imx();
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        return this.axfv.axkp;
    }

    @Override
    public void lzu() {
        if (!(this.arip instanceof hsa)) {
            super.lzu();
            return;
        }
        this.ovx();
        this.axfv.aaa((nkh)null, sdt.aaa(this.nfs(), (hsa)this.arip, null));
    }

    @Override
    protected void adl(List list) {
        this.nfs().aaa(this.aric, this.arip, list);
        if (SFGamelogicInfo.sbz().adz(this.arip.Type, SFSkillConstants.wdl)) {
            this.adn(list);
        }
    }

    private void adn(List list) {
        hsf hsf2 = this.nft().aofz.aag((hsa)this.arip);
        if (hsf2 == null) {
            return;
        }
        dhf dhf2 = hsf2.mkl();
        if (dhf2 == null) {
            return;
        }
        if (!(dhf2 instanceof SFActiveSkill)) {
            return;
        }
        axn[] axnArray = ((SFActiveSkill)dhf2).ilz();
        if (axnArray == null) {
            return;
        }
        for (axn axn2 : axnArray) {
            if (!(axn2 instanceof aym)) continue;
            aym aym2 = (aym)axn2;
        }
    }

    private void imx() {
        hsf hsf2 = this.nhb();
        if (hsf2 != null) {
            this.ctoz.aat(hsf2.mks(), hsf2.mkt());
        }
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

