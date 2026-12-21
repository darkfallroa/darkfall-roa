// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kms {
    private final float kAM = 1.0f;
    private final float kAN = 1.5707964f;
    private int bu = -1;
    private double jPN = 0.0;
    private SFVector3 kAO;
    private float kAP;
    private SFGUID sk;
    private SFGUID kAQ;
    private bdf nH;
    private exv MessageDelegator;

    private boolean ccO() {
        return this.kAQ != null && this.sk != null && this.nH != null && this.MessageDelegator != null;
    }

    public kms(bdf bdf2, exv exv2, SFGUID sFGUID, SFGUID sFGUID2) {
        this.kAQ = sFGUID;
        this.sk = sFGUID2;
        this.nH = bdf2;
        this.MessageDelegator = exv2;
        if (this.kAQ == null) {
            dkh.c(5, "SFUseKeyManager", "ServerGUID is NULL.");
        }
        if (this.sk == null) {
            dkh.c(5, "SFUseKeyManager", "ClientGUID is NULL.");
        }
        if (this.nH == null) {
            dkh.c(5, "SFUseKeyManager", "MeshObject is NULL.");
        }
        if (this.MessageDelegator == null) {
            dkh.c(5, "SFUseKeyManager", "MessageDelegator is NULL.");
        }
    }

    private float U(jei jei2) {
        if (jei2 == null) {
            return 0.0f;
        }
        float f2 = jei2.bPc();
        if (f2 < 0.0f) {
            return (float)(Math.PI * 2 + (double)f2);
        }
        return f2;
    }

    public void b(SFGameTime sFGameTime, boolean bl2) {
        if (!this.ccO()) {
            return;
        }
        if (this.bu < 0) {
            return;
        }
        if (!bl2) {
            this.finish();
            return;
        }
        float f2 = Math.abs(this.U(this.nH.getRotation()) - this.kAP);
        f2 = (float)((double)f2 > Math.PI ? Math.PI * 2 - (double)f2 : (double)f2);
        if (f2 > 1.5707964f || this.kAO.distanceLengthSquared(this.nH.getPosition()) > 1.0f) {
            this.finish();
            return;
        }
        if (sFGameTime.TotalTime > this.jPN) {
            this.nT(false);
        }
    }

    public void finish() {
        this.nT(true);
    }

    public void nT(boolean bl2) {
        SFMessageBase sFMessageBase;
        if (!this.ccO()) {
            return;
        }
        if (this.bu < 0) {
            return;
        }
        if (bl2) {
            sFMessageBase = (hac)this.MessageDelegator.a(6164, this.kAQ, bvd.cWn);
            sFMessageBase.bu = this.bu;
            this.MessageDelegator.w(sFMessageBase);
        }
        sFMessageBase = (bas)this.MessageDelegator.a(12808, this.kAQ, this.sk);
        ((bas)sFMessageBase).bta = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_USEKEY);
        ((bas)sFMessageBase).Mb = this.sk;
        ((bas)sFMessageBase).btd = 0.0;
        this.MessageDelegator.d(sFMessageBase);
        this.bu = -1;
    }

    public void a(jsu jsu2) {
        if (!this.ccO()) {
            return;
        }
        this.finish();
        this.bu = jsu2.bu;
        this.jPN = jsu2.jPN;
        this.kAO = this.nH.getPosition();
        this.kAP = this.U(this.nH.getRotation());
        bas bas2 = (bas)this.MessageDelegator.a(12808, this.kAQ, this.sk);
        bas2.bta = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_USEKEY);
        bas2.Mb = this.sk;
        bas2.btb = false;
        bas2.anS = this.MessageDelegator.yx().TotalTime;
        bas2.btc = this.jPN;
        bas2.btd = this.jPN;
        this.MessageDelegator.d(bas2);
    }
}

