// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cvd {
    private final float ruj = 1.0f;
    private final float ruk = 1.5707964f;
    private int nhn = -1;
    private double rul = 0.0;
    private SFVector3 rum;
    private float run;
    private SFGUID pzh;
    private SFGUID ruo;
    private cjc dhq;
    private ekm MessageDelegator;

    private boolean hhi() {
        return this.ruo != null && this.pzh != null && this.dhq != null && this.MessageDelegator != null;
    }

    public cvd(cjc cjc2, ekm ekm2, SFGUID sFGUID, SFGUID sFGUID2) {
        this.ruo = sFGUID;
        this.pzh = sFGUID2;
        this.dhq = cjc2;
        this.MessageDelegator = ekm2;
        if (this.ruo == null) {
            nhv.aav(5, "SFUseKeyManager", "ServerGUID is NULL.");
        }
        if (this.pzh == null) {
            nhv.aav(5, "SFUseKeyManager", "ClientGUID is NULL.");
        }
        if (this.dhq == null) {
            nhv.aav(5, "SFUseKeyManager", "MeshObject is NULL.");
        }
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFUseKeyManager", "MessageDelegator is NULL.");
        }
    }

    private float aar(nir nir2) {
        if (nir2 == null) {
            return 0.0f;
        }
        float f = nir2.shr();
        if (f < 0.0f) {
            return (float)(Math.PI * 2 + (double)f);
        }
        return f;
    }

    public void aab(SFGameTime sFGameTime, boolean bl) {
        if (!this.hhi()) {
            return;
        }
        if (this.nhn < 0) {
            return;
        }
        if (!bl) {
            this.fdo();
            return;
        }
        float f = Math.abs(this.aar(this.dhq.gax()) - this.run);
        f = (float)((double)f > Math.PI ? Math.PI * 2 - (double)f : (double)f);
        if (f > 1.5707964f || this.rum.distanceLengthSquared(this.dhq.gav()) > 1.0f) {
            this.fdo();
            return;
        }
        if (sFGameTime.TotalTime > this.rul) {
            this.apb(false);
        }
    }

    public void fdo() {
        this.apb(true);
    }

    public void apb(boolean bl) {
        SFMessageBase sFMessageBase;
        if (!this.hhi()) {
            return;
        }
        if (this.nhn < 0) {
            return;
        }
        if (bl) {
            sFMessageBase = (goa)this.MessageDelegator.aap(6164, this.ruo, net.bozo);
            sFMessageBase.nhn = this.nhn;
            this.MessageDelegator.abd(sFMessageBase);
        }
        sFMessageBase = (esh)this.MessageDelegator.aap(12809, this.ruo, this.pzh);
        ((esh)sFMessageBase).afxq = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_USEKEY);
        ((esh)sFMessageBase).ili = this.pzh;
        ((esh)sFMessageBase).ogo = 0.0;
        this.MessageDelegator.abc(sFMessageBase);
        this.nhn = -1;
    }

    public void aaa(gnz gnz2) {
        if (!this.hhi()) {
            return;
        }
        this.fdo();
        this.nhn = gnz2.nhn;
        this.rul = gnz2.rul;
        this.rum = this.dhq.gav();
        this.run = this.aar(this.dhq.gax());
        esh esh2 = (esh)this.MessageDelegator.aap(12809, this.ruo, this.pzh);
        esh2.afxq = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_USEKEY);
        esh2.ili = this.pzh;
        esh2.afyd = false;
        esh2.gnu = this.MessageDelegator.fcs().TotalTime;
        esh2.ogn = this.rul;
        esh2.ogo = this.rul;
        this.MessageDelegator.abc(esh2);
    }
}

