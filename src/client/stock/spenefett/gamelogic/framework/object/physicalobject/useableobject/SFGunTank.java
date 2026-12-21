// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.useableobject;

import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.useableobject.SFGunTank$SFGunTankType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class SFGunTank
extends cys {
    protected bbd spc = null;
    protected double spd = 0.0;
    protected coq spe = null;
    private boolean spf = false;
    private static final int spg = 0;
    private static final int sph = 1;
    private int spi = 0;
    private int spj = 0;
    private int spk = 0;
    private SFGunTank$SFGunTankType spl;
    private cyu spm = null;

    public SFGunTank(boolean bl) {
        super(bl);
        this.ObjectType = 93;
        this.spe = bl ? new cou(this) : new cos(this);
        this.spm = new cyu(this);
        this.spl = SFGunTank$SFGunTankType.NONE;
    }

    private void hsa() {
        if (this.spl != SFGunTank$SFGunTankType.NONE) {
            return;
        }
        if (ResourceTree == null) {
            return;
        }
        this.spl = ResourceTree.adz(this.getResourceType(), SFResourceConstants.utr) ? SFGunTank$SFGunTankType.FUN : SFGunTank$SFGunTankType.WAR;
    }

    @Override
    public final cnx hah() {
        return this.spe;
    }

    @Override
    public final boolean gwe() {
        this.hsa();
        return this.spl == SFGunTank$SFGunTankType.FUN;
    }

    @Override
    public final boolean gwf() {
        this.hsa();
        return this.spl == SFGunTank$SFGunTankType.WAR;
    }

    public final coq hsb() {
        return this.spe;
    }

    public bbd hsc() {
        return this.spc;
    }

    public void aaa(bbd bbd2) {
        this.spc = bbd2;
    }

    public float dmi() {
        if (this.spc == null) {
            return 0.0f;
        }
        return this.spc.cmm();
    }

    public void aab(cnw cnw2, boolean bl) {
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.spe.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.spe);
            this.Initialized = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1042: {
                this.aaa((gcw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.rnu()) {
            default: 
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.spe.setActive(false);
        this.MessageDelegator.aoi(this.spe.getGUID());
    }

    @Override
    public void aap(SFPhysicalObject sFPhysicalObject) {
        super.aap(sFPhysicalObject);
        SFGunTank sFGunTank = (SFGunTank)sFPhysicalObject;
        if (this.spe != null) {
            this.spe.aab(sFGunTank.hsb());
        }
    }

    public final void aac(float f, float f2, int n) {
        assert (!this.qva);
        assert (f > 0.0f);
        assert (f2 > 0.0f);
        assert (n > 0);
        assert (this.spm != null);
        gcw gcw2 = (gcw)this.MessageDelegator.aap(1042, this.GUID, this.htw());
        gcw2.aitt = f;
        gcw2.aitu = f2;
        gcw2.qkm = n;
        this.MessageDelegator.abd(gcw2);
        this.spm.aae(f, f2, n);
    }

    public final void aac(float f, float f2, int[] nArray) {
        assert (!this.qva);
        assert (f > 0.0f);
        assert (f2 > 0.0f);
        assert (nArray != null);
        assert (nArray.length > 0);
        assert (this.spm != null);
        if (nArray.length == 0) {
            return;
        }
        gcw gcw2 = (gcw)this.MessageDelegator.aap(1042, this.GUID, this.htw());
        gcw2.aitt = f;
        gcw2.aitu = f2;
        gcw2.qkn = nArray;
        this.MessageDelegator.abd(gcw2);
    }

    private void aaa(gcw gcw2) {
        assert (this.qva);
        if (this.gdz() == null) {
            return;
        }
        if (gcw2.aitt <= 0.0f) {
            return;
        }
        if (gcw2.aitu <= 0.0f) {
            return;
        }
        float f = 0.0f;
        float f2 = this.gvx().adf(352);
        float f3 = this.gvx().adc(352);
        if (gcw2.qkm > 0) {
            this.spm.aae(gcw2.aitt, gcw2.aitu, gcw2.qkm);
        } else {
            assert (gcw2.qkn != null);
            assert (gcw2.qkn.length > 0);
            this.spm.aae(gcw2.aitt, gcw2.aitu, gcw2.qkn);
            float f4 = this.spm.aab(gcw2.aitt, gcw2.aitu, gcw2.qkn, f2, f3);
            if (f4 > 0.0f) {
                f4 = -f4;
                int n = 352;
                int n2 = bsb.mqd;
                int n3 = SFSkillConstants.vym;
                this.aaa(n, n2, this.getResourceType(), n3, f4, null);
            }
        }
    }

    private void biw(int n) {
        assert (n > 0);
        SFGUID sFGUID = net.bpfw;
        Object var3_3 = null;
        if (this.qva) {
            sFGUID = net.bpfx;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.yfb;
        gsk2.TargetObjectGUID = this.gdz().getGUID();
        gsk2.TargetPosition = this.gdz().gav();
        gsk2.IgnoreSubscriberGUID = var3_3;
        this.MessageDelegator.abd(gsk2);
    }
}

