// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cvm
extends cvl {
    private cki qvw = new cki(false);
    protected ckg qvx = null;
    private gdl qvy = null;
    private static final float cnyj = 10.0f;
    private static final double cnyk = 1.0;
    private static final double cnyl = 1.6;
    private static final String cnym = "se_tower_range_ring";
    private double cnyn = 0.0;
    private static final int cnyo = -2;
    private int cnyp = -2;

    public cvm() {
        super(false);
        this.ObjectType = 103;
    }

    @Override
    public void cleanUp() {
        this.qvw.cleanUp();
        if (this.qvx != null) {
            this.qvx.cleanUp();
        }
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.adn(sFGameTime);
        if (this.qvx != null) {
            this.qvx.doTick(sFGameTime);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1038: {
                this.aaa((gdl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gdl gdl2) {
        if (this.gdz() == null) {
            this.qvy = gdl2;
            return;
        }
        this.aab(gdl2);
    }

    @Override
    public void aad(afu afu2, float f) {
        if (afu2.getType() == 352) {
            this.aag(afu2);
        }
        super.aad(afu2, f);
    }

    private void aag(afu afu2) {
        float f = this.gvx().adc(352);
        this.qvw.aab(afu2, f);
    }

    @Override
    public void gwm() {
        super.gwm();
        if (this.qvu != null && !this.qvu.col().isEmpty()) {
            this.qvw.setMessageDelegator(this.MessageDelegator);
            this.qvw.aad(this.gdz());
            this.qvw.aaf("AttachPoint_Structure Damage 01", 20, (Integer)this.qvu.col().get(0));
            float f = this.gvx().adc(352);
            afu afu2 = this.gvx().adb(352);
            if (afu2 != null) {
                this.qvw.aab(afu2, f);
            }
        }
        if (this.qvy != null) {
            this.aab(this.qvy);
            this.qvy = null;
        }
    }

    private void aab(gdl gdl2) {
        assert (this.gdz() != null);
        assert (this.qvu != null);
        int n = -1;
        int n2 = -1;
        int n3 = -1;
        int n4 = -1;
        if (gdl2.EndPosition.y > gdl2.StartPosition.y) {
            n = this.qvu.coq();
            n2 = this.qvu.cot();
            n3 = this.qvu.coo();
            n4 = this.qvu.cou();
        } else {
            n = this.qvu.cop();
            n2 = this.qvu.cos();
            n3 = this.qvu.cox();
            n4 = this.qvu.cov();
        }
        if (this.qvx != null) {
            this.qvx.cleanUp();
        }
        this.qvx = new ckg();
        this.qvx.ams(false);
        this.qvx.amt(false);
        this.qvx.aad(this.gdz());
        this.qvx.setMessageDelegator(this.MessageDelegator);
        this.qvx.aeh(gdl2.Duration);
        this.qvx.adw(gdl2.StartPosition);
        this.qvx.aan(gdl2.aivs);
        this.qvx.ady(gdl2.EndPosition);
        this.qvx.aao(gdl2.aivt);
        this.qvx.setStartTime(gdl2.StartTime);
        this.qvx.aac(n, n2, n3, n4);
        this.qvx.aaa("AttachPoint_Structure Spawn 01", 20, "AttachPoint_Structure Big Spawn 01", 10);
        this.qvx.initialize();
    }

    private void adn(SFGameTime sFGameTime) {
        try {
            if (sFGameTime == null || sFGameTime.TotalTime < this.cnyn) {
                return;
            }
            this.cnyn = sFGameTime.TotalTime + 1.0;
            SFAIGuardTowerInfo sFAIGuardTowerInfo = this.hii();
            if (sFAIGuardTowerInfo == null) {
                return;
            }
            float f = sFAIGuardTowerInfo.getRadius();
            if (f <= 0.0f || this.gdz() == null) {
                return;
            }
            dou dou2 = SFSpecialEffect.getSpecialEffectCameraManager();
            if (dou2 == null || dou2.jcs() == null) {
                return;
            }
            SFVector3 sFVector3 = dou2.getCameraReadOnlyPosition();
            SFVector3 sFVector32 = this.gdz().gav();
            if (sFVector3 == null || sFVector32 == null) {
                return;
            }
            float f2 = f * this.amx(sFVector32);
            if (Math.abs(sFVector32.distanceLength(sFVector3) - f2) > 10.0f) {
                return;
            }
            if (!this.aab(sFAIGuardTowerInfo)) {
                return;
            }
            this.aav(sFVector32, f2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private float amx(SFVector3 sFVector3) {
        if (this.cnyp == -2) {
            ngk ngk2;
            this.cnyp = -1;
            int n = this.getResourceType();
            if ((SFResourceConstants.adz(n, SFResourceConstants.uxq) || SFResourceConstants.adz(n, SFResourceConstants.uyz)) && (ngk2 = SFDarkfallConfig.ajg(sFVector3)) != null) {
                this.cnyp = qci.akr(ngk2.qdc(), ngk2.qdd());
            }
        }
        if (this.cnyp < 0) {
            return 1.0f;
        }
        return rhd.aaa(rhd.ewn(qcv.fqj(this.cnyp)), 2.0f);
    }

    private boolean aab(SFAIGuardTowerInfo sFAIGuardTowerInfo) {
        int n = SFClientStateInfo.kaj().axs();
        if (n <= 0 || !sFAIGuardTowerInfo.ari(n)) {
            return false;
        }
        for (SFAIGuardTowerAttackInfo sFAIGuardTowerAttackInfo : sFAIGuardTowerInfo.dlq()) {
            if (sFAIGuardTowerAttackInfo == null || sFAIGuardTowerAttackInfo.dlo() == null) continue;
            switch (sFAIGuardTowerAttackInfo.dlo()) {
                case ANY: {
                    return true;
                }
                case LAWFUL: {
                    return true;
                }
                case LAWLESS: {
                    return true;
                }
            }
        }
        return false;
    }

    private void aav(SFVector3 sFVector3, float f) {
        int n = SFSpecialEffectConstants.ago(cnym);
        if (n <= 0) {
            return;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        if (gsk2 == null) {
            return;
        }
        gsk2.setSpecialEffectType(n);
        gsk2.setSourceObjectGUID(null);
        gsk2.setTargetObjectGUID(net.bpgj);
        gsk2.TargetResourceType = SFResourceConstants.ulj;
        gsk2.adm(new SFVector3(sFVector3));
        gsk2.adl(new SFVector3(sFVector3));
        gsk2.abu(1.0f);
        gsk2.setPowerRadius(f);
        gsk2.setDuration(1.6);
        gsk2.ctm(58);
        gsk2.aix(this.MessageDelegator.azx(net.bpfw));
        this.MessageDelegator.abd(gsk2);
    }
}

