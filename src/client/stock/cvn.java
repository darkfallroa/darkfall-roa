// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo$ValidTargets;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo$SFGuardTowerTypes;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cvn
extends cvl {
    private bci rwk = null;
    private cqp qxp = null;
    private bsm qxq = null;
    private cgi qxr = null;
    private cki qvw = new cki(true);

    public cvn() {
        super(true);
        this.ObjectType = 103;
        this.qxq = new bsm(this);
    }

    @Override
    public final bsh gwl() {
        return this.qxq;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.qxq.abe(sFGameTime);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.rwk != null) {
            this.rwk.cqj();
            this.rwk = null;
        }
        if (this.qvw != null) {
            this.qvw.cleanUp();
            this.qvw = null;
        }
    }

    public cqp gxa() {
        return this.qxp;
    }

    public void aaa(cqp cqp2) {
        this.qxp = cqp2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.qxr == null || !this.qxr.aaa(sFMessageBase, this)) {
            switch (sFMessageBase.kor()) {
                default: 
            }
            super.receiveMessage(sFMessageBase);
        }
    }

    @Override
    public void aaf(afu afu2) {
        if (this.qxp != null && !this.qxp.aab(this, afu2)) {
            return;
        }
        if (afu2.getType() == 352) {
            bsc bsc2 = (bsc)this.qxq.exz();
            if (bsc2 != null) {
                this.qxq.aaa(5, bsc2);
            }
            if (this.qxp != null) {
                this.qxp.aad(this);
            }
        }
        super.aaf(afu2);
    }

    @Override
    public void aad(afu afu2, float f) {
        super.aad(afu2, f);
        if (this.qxp != null) {
            this.qxp.aaa(this, afu2);
        }
    }

    @Override
    public void gwm() {
        super.gwm();
        assert (this.icz != null);
        cjc cjc2 = this.gdz();
        Map map2 = afl.acb(cjc2.getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint_GuardTower Fire 01");
        if (afk2 == null) {
            assert (false);
            return;
        }
        SFVector3 sFVector3 = new SFVector3(afk2.amy());
        assert (this.Initialized);
        assert (this.MessageDelegator != null);
        this.rwk = bcm.aaa(sFVector3, this.icz, this.MessageDelegator, this);
        if (this.icz.dlu().equals((Object)SFAIGuardTowerInfo$SFGuardTowerTypes.NPCCITY) || this.icz.dlu().equals((Object)SFAIGuardTowerInfo$SFGuardTowerTypes.TUTORIAL)) {
            this.cqz();
        }
        if (this.qvu != null) {
            this.qvw.setMessageDelegator(this.MessageDelegator);
            this.qvw.aad(this.gdz());
            this.qvw.aae("AttachPoint_Structure Kill 01", 20, this.qvu.com());
        }
    }

    public void cqz() {
        if (this.rwk != null) {
            this.rwk.cql();
        }
    }

    public void aab(SFAIGuardTowerAttackInfo$ValidTargets sFAIGuardTowerAttackInfo$ValidTargets) {
        if (this.rwk != null) {
            this.rwk.aab(sFAIGuardTowerAttackInfo$ValidTargets);
        }
    }

    public void aaa(SFAIGuardTowerAttackInfo$ValidTargets sFAIGuardTowerAttackInfo$ValidTargets) {
        if (this.rwk != null) {
            this.rwk.aaa(sFAIGuardTowerAttackInfo$ValidTargets);
        }
    }

    public void cqy() {
        if (this.rwk != null) {
            this.rwk.cqk();
        }
    }

    public void ack(float f, float f2) {
        if (this.rwk != null) {
            this.rwk.ack(f, f2);
        }
    }

    public void gxe() {
        this.gwm();
    }

    public void axc(SFGUID sFGUID) {
        if (this.rwk != null) {
            this.rwk.aiy(sFGUID);
        }
    }

    public void axd(SFGUID sFGUID) {
        if (this.rwk != null) {
            this.rwk.aiz(sFGUID);
        }
    }

    public void hik() {
        if (this.rwk != null) {
            this.rwk.cqi();
        }
    }

    public void aam(Set set2) {
        if (this.rwk != null) {
            this.rwk.aae(set2);
        }
    }

    public void afx(boolean bl) {
        if (this.rwk != null) {
            this.rwk.afx(bl);
        }
    }

    public void axe(SFGUID sFGUID) {
        if (this.rwk != null) {
            this.rwk.ajc(sFGUID);
        }
    }

    public void axf(SFGUID sFGUID) {
        if (this.rwk != null) {
            this.rwk.ajf(sFGUID);
        }
    }

    public void axg(SFGUID sFGUID) {
        if (this.rwk != null) {
            this.rwk.ajb(sFGUID);
        }
    }

    public void axh(SFGUID sFGUID) {
        if (this.rwk != null) {
            this.rwk.aje(sFGUID);
        }
    }

    public void hil() {
        if (this.rwk != null) {
            this.rwk.crb();
            this.rwk.crc();
        }
    }

    public void aan(Set set2) {
        if (this.rwk != null) {
            this.rwk.aai(set2);
        }
    }

    public void aao(Set set2) {
        if (this.rwk != null) {
            this.rwk.aah(set2);
        }
    }

    public void ajy(SFGUID sFGUID) {
        if (this.rwk != null) {
            this.rwk.ahp(sFGUID);
        }
    }

    public void aac(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        if (this.rwk != null) {
            this.rwk.aaa(sFGuardTowerKOSPolicy);
        }
    }

    public cgi gxd() {
        return this.qxr;
    }

    public void aaa(cgi cgi2) {
        this.qxr = cgi2;
    }

    public void aaa(bss bss2) {
        this.qxq.aaa(bss2);
    }

    public void aab(bss bss2) {
        this.qxq.aab(bss2);
    }
}

