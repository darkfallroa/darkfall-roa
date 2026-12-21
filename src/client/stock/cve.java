// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cve
extends cgf
implements cgj {
    private static final float rup = 1.5707964f;
    private static final float ruq = 1.0f;
    private final cux rur;
    private float Rotation = 0.0f;
    private SFVector3 Position = null;
    private double rus = 0.0;
    private fou rut = null;

    public cve(cux cux2) {
        this.rur = cux2;
    }

    private boolean hhj() {
        if (this.rur == null) {
            return false;
        }
        if (this.rur.gdz() == null) {
            return false;
        }
        if (this.rur.hcb() == null) {
            return false;
        }
        if (this.rur.hgs() == null) {
            return false;
        }
        if (this.rur.hgs().asi() == null) {
            return false;
        }
        if (this.rur.gdz().gaw() == null) {
            return false;
        }
        return this.MessageDelegator != null;
    }

    private void hhk() {
        this.Position = null;
        this.Rotation = 0.0f;
        this.rus = 0.0;
        this.rut = null;
    }

    private float aas(nir nir2) {
        if (nir2 == null) {
            return 0.0f;
        }
        float f = nir2.shr();
        if (f < 0.0f) {
            f = (float)(Math.PI * 2 + (double)f);
        }
        return f;
    }

    public void hhl() {
        this.apc(false);
        this.hhm();
        this.hhk();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.rut == null) {
            return;
        }
        if (!this.hhj()) {
            this.apc(false);
            this.hhm();
            this.hhk();
            return;
        }
        if (!((cpx)this.rur.hcb()).gtw()) {
            this.apc(false);
            this.hhm();
            this.hhk();
            return;
        }
        float f = Math.abs(this.aas(this.rur.gdz().gax()) - this.Rotation);
        f = (float)((double)f > Math.PI ? Math.PI * 2 - (double)f : (double)f);
        float f2 = this.Position.distanceLengthSquared(this.rur.gdz().gaw());
        if (f > 1.5707964f || f2 > 1.0f) {
            this.apc(false);
            this.hhm();
            this.hhk();
            return;
        }
        if (sFGameTime.TotalTime > this.rus) {
            this.apc(true);
            this.hhm();
            this.hhk();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9250: {
                this.aaa((fou)sFMessageBase);
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getSimpleName(), "receiveMessage() : Unhandled message received! Message = " + String.valueOf(sFMessageBase));
                super.receiveMessage(sFMessageBase);
                assert (false);
                break;
            }
        }
    }

    private void apc(boolean bl) {
        if (this.rut == null || this.MessageDelegator == null) {
            return;
        }
        if (bl && !this.rut.lca()) {
            return;
        }
        fov fov2 = (fov)this.MessageDelegator.aap(9251, this.rut.ess(), this.rut.aej());
        this.MessageDelegator.aab(this.rut, fov2);
        fov2.akk(bl);
        this.MessageDelegator.abd(fov2);
    }

    private void hhm() {
        if (this.rur == null || this.rur.hgs() == null || this.rur.hgs().asi() == null || this.MessageDelegator == null) {
            return;
        }
        SFGUID sFGUID = net.acu(this.rur.getGUID(), this.rur.hgs().asi().getNodeID());
        esh esh2 = (esh)this.MessageDelegator.aap(12809, this.GUID, sFGUID);
        esh2.afxq = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_USEKEY);
        esh2.ili = sFGUID;
        esh2.ogo = 0.0;
        this.MessageDelegator.abc(esh2);
    }

    private void aer(double d) {
        if (this.rur == null || this.rur.hgs() == null || this.rur.hgs().asi() == null || this.MessageDelegator == null) {
            return;
        }
        SFGUID sFGUID = net.acu(this.rur.getGUID(), this.rur.hgs().asi().getNodeID());
        esh esh2 = (esh)this.MessageDelegator.aap(12809, this.GUID, sFGUID);
        esh2.afxq = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_USEKEY);
        esh2.ili = sFGUID;
        esh2.afyd = false;
        esh2.gnu = this.MessageDelegator.fcs().TotalTime;
        esh2.ogn = this.rus;
        esh2.ogo = this.rus;
        this.MessageDelegator.abc(esh2);
    }

    private void aaa(fou fou2) {
        if (this.rut != null) {
            this.apc(false);
            this.hhm();
            this.hhk();
            this.rut = fou2;
            this.apc(false);
            this.hhk();
            return;
        }
        this.rut = fou2;
        if (!this.hhj()) {
            this.apc(false);
            this.hhk();
            return;
        }
        this.Position = this.rur.gdz().gav();
        this.Rotation = this.aas(this.rur.gdz().gay());
        this.rus = this.MessageDelegator.fcs().TotalTime + fou2.lbz();
        this.aer(fou2.lbz());
    }
}

