// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo$ValidTargets;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class dqb
extends dqd
implements bss {
    private cvn yrm = null;
    private float yrn = 0.0f;
    private double yro = 0.0;
    private double yrp = 1.0;
    private final rey cpgv = new rey();
    public static final float cpgw = 0.5f;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.abx(sFGameTime);
    }

    public static float aaj(float f, boolean bl) {
        return bl ? f * 0.5f : f;
    }

    public void ack(float f, float f2) {
        this.cpgv.acm(f, f2);
        this.xjj();
    }

    public float xjh() {
        return this.cpgv.wnm();
    }

    public float xji() {
        return this.cpgv.wnn();
    }

    private void xjj() {
        if (this.yrm != null) {
            this.yrm.ack(this.cpgv.wnm(), this.cpgv.wnn());
        }
    }

    private void abx(SFGameTime sFGameTime) {
        if (this.yrm == null) {
            return;
        }
        if (this.yrn <= 0.0f) {
            return;
        }
        if (this.dyj() == this.getMaxHealth()) {
            return;
        }
        if (this.yro + this.yrp >= sFGameTime.TotalTime) {
            return;
        }
        this.yro = sFGameTime.TotalTime;
        afu afu2 = (afu)this.yrm.gvz().acx(352);
        if (afu2 == null) {
            return;
        }
        boolean bl = this.kwf != null && this.kwf.wqp();
        afu2.aak(afu2.aom() + dqb.aaj(this.yrn, bl));
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        return false;
    }

    @Override
    public bbl gwy() {
        if (this.yrm == null) {
            return null;
        }
        return this.yrm.gwy();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19202: {
                this.aaa((fph)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void jik() {
        super.jik();
    }

    @Override
    public void dyf() {
        if (this.yrm != null) {
            this.yrm.aab(this);
            if (this.jis()) {
                this.yrm.cqy();
            }
        }
        this.yrm = null;
        super.dyf();
    }

    private void aaa(fph fph2) {
        if (fph2.hqo() < yso) {
            assert (false);
            return;
        }
        this.ysl = true;
        if (fph2.lcq() == null) {
            nhv.aav(5, "SFGuardTowerStructure", "handleGuardTowerCreateResponse() GuardTower IS NULL!");
            return;
        }
        if (fph2.hqo() == ysp) {
            nhv.aav(0, "SFBuildingStructure", "handleBuildingCreateResponse() ChaningStructureDamage");
            this.aab(fph2);
            return;
        }
        if (fph2.hqo() == yso) {
            this.aaw(this.yrm);
            if (this.yrm != null) {
                this.yrm.aab(this);
            }
            this.yrm = null;
            this.aaa((SFPhysicalObject)null);
        }
        this.yrm = fph2.lcq();
        this.aaa(this.yrm);
        this.yrm.aaa(this);
        this.yrm.aaa(this);
        this.yrm.aaa(this);
        if (fph2.hqo() == ysr) {
            this.jjp();
            this.yrm.gxe();
            this.jjq();
        } else {
            this.hkp();
            this.yrm.gxe();
        }
        if (fph2.hqo() != ysr) {
            this.aaa(this.gbc(), 15.0f, SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        }
    }

    public boolean wic() {
        if (!this.isEnabled()) {
            return false;
        }
        this.cqy();
        return true;
    }

    @Override
    protected void cqy() {
        super.cqy();
        if (this.yrm != null) {
            if (this.jis()) {
                this.yrn = 0.0f;
                this.yrm.aaa(SFAIGuardTowerAttackInfo$ValidTargets.ANY);
                this.yrm.aaa(SFAIGuardTowerAttackInfo$ValidTargets.LAWFUL);
                this.yrm.aaa(SFAIGuardTowerAttackInfo$ValidTargets.LAWLESS);
            } else {
                this.yrm.cqy();
            }
            this.kwf.eah();
        }
    }

    @Override
    protected void cqz() {
        if (this.yrm != null) {
            super.cqz();
            this.xjj();
            this.yrm.cqz();
            this.yrm.hil();
            this.yrm.hik();
            this.yrm.aac(this.kwf.ebw());
            this.yrm.ajy(this.kwf.dxf());
            this.yrm.aan(this.kwf.ebt());
            this.yrm.aao(this.kwf.ebu());
            this.yrm.aam(this.kwf.ebv());
            this.yrm.afx(this.kwf.dxd());
            if (this.jis()) {
                this.yrn = this.jir();
                this.yrm.aab(SFAIGuardTowerAttackInfo$ValidTargets.LAWFUL);
                this.yrm.aab(SFAIGuardTowerAttackInfo$ValidTargets.ANY);
                this.yrm.aab(SFAIGuardTowerAttackInfo$ValidTargets.LAWLESS);
            }
            this.kwf.eag();
        }
    }

    @Override
    protected double jiq() {
        if (this.jis()) {
            return (double)SFGamelogicInfo.sdx().getTowerRestorationCountdown() * 1.0;
        }
        return 0.0;
    }

    private float jir() {
        if (this.dxv().dxi() == SFCityType.FactionCity) {
            return SFGamelogicInfo.sdx().getCityTowerRegeneration();
        }
        return SFGamelogicInfo.sdx().getHamletTowerRegeneration();
    }

    private void aab(fph fph2) {
        super.aax(fph2.lcq());
        this.yrm = fph2.lcq();
        this.yrm.aaa(this);
        this.xjj();
    }

    @Override
    protected void afg(int n, int n2) {
        fpg fpg2 = (fpg)this.MessageDelegator.aap(19201, this.getGUID(), net.bpag);
        fpg2.aai(n);
        fpg2.avn(true);
        fpg2.setPosition(this.kwc.getPosition());
        fpg2.setRotation(this.kwc.getRotation());
        fpg2.bgj(this.getGUID());
        fpg2.blt(n2);
        this.MessageDelegator.abd(fpg2);
    }

    @Override
    protected void aaw(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject instanceof cvn);
        cvn cvn2 = (cvn)sFPhysicalObject;
        fpk fpk2 = (fpk)this.MessageDelegator.aap(19203, this.getGUID(), net.bpag);
        fpk2.awy(true);
        fpk2.bhn(cvn2.getGUID());
        this.MessageDelegator.abd(fpk2);
        this.MessageDelegator.aoi(sFPhysicalObject.getGUID());
        super.aaw(sFPhysicalObject);
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
        nhv.acw("SFBuildingStructure", "handleFloatAttributeChanged() Attrib changed!");
        super.aaa(sFPhysicalObject, afu2);
    }

    @Override
    public void axc(SFGUID sFGUID) {
        if (this.yrm != null) {
            this.yrm.axc(sFGUID);
        }
    }

    @Override
    public void axd(SFGUID sFGUID) {
        if (this.yrm != null) {
            this.yrm.axd(sFGUID);
        }
    }

    @Override
    public void aaq(Set set2) {
        if (this.yrm != null) {
            this.yrm.aam(set2);
        }
    }

    @Override
    public void hik() {
        if (this.yrm != null) {
            this.yrm.hik();
        }
    }

    @Override
    public void axe(SFGUID sFGUID) {
        if (this.yrm != null) {
            this.yrm.axe(sFGUID);
        }
    }

    @Override
    public void axf(SFGUID sFGUID) {
        if (this.yrm != null) {
            this.yrm.axf(sFGUID);
        }
    }

    @Override
    public void axg(SFGUID sFGUID) {
        if (this.yrm != null) {
            this.yrm.axg(sFGUID);
        }
    }

    @Override
    public void axh(SFGUID sFGUID) {
        if (this.yrm != null) {
            this.yrm.axh(sFGUID);
        }
    }

    @Override
    public void hil() {
        if (this.yrm != null) {
            this.yrm.hil();
        }
    }

    @Override
    public void aan(Set set2) {
        if (this.yrm != null) {
            this.yrm.aan(set2);
        }
    }

    @Override
    public void aao(Set set2) {
        if (this.yrm != null) {
            this.yrm.aao(set2);
        }
    }

    @Override
    public void ajy(SFGUID sFGUID) {
        if (this.yrm != null) {
            this.yrm.ajy(sFGUID);
        }
    }

    public void aac(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        if (this.yrm != null) {
            this.yrm.aac(sFGuardTowerKOSPolicy);
        }
    }

    @Override
    public void afx(boolean bl) {
        if (this.yrm != null) {
            this.yrm.afx(bl);
        }
    }

    private boolean jis() {
        return this.kwf.dxi().isFaction();
    }

    public void jit() {
        this.cqz();
    }

    @Override
    public void aac(float f, SFGUID sFGUID, boolean bl) {
        if (this.kwf != null) {
            if (this.getMaxHealth() <= 0.0f) {
                return;
            }
            this.kwf.aaa(this.dxq(), f, sFGUID, bl, this.dyj() / this.getMaxHealth());
        }
    }
}

