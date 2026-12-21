// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.creature.monster.SFCollisionSchemeManagerMonster;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ctg
extends csq {
    private final SFCollisionSchemeManagerMonster rfp;

    public ctg(ctm ctm2) {
        super(ctm2);
        this.rfp = new SFCollisionSchemeManagerMonster(ctm2);
    }

    public final SFCollisionSchemeManagerMonster hby() {
        return this.rfp;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.rfp.doTick(sFGameTime);
    }

    @Override
    public final void initialize() {
        super.initialize();
        this.rfp.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5123: {
                this.aaa((fhr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 5385: {
                this.rfp.aaa((msn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected void aaa(gck gck2) {
        if (gck2.pql == null) {
            nhv.aav(5, "SFControllerManagerGroundedMonsterServer", "handleMovementObjectMessage() PositionalData is null.");
            return;
        }
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (this.rcd.gdz() == null) {
            nhv.aav(5, "SFControllerManagerGroundedMonsterServer", "handleMovementObjectMessage() MeshObject is null in monsterobject.");
            return;
        }
        SFGUID sFGUID = this.rcd.gdz().getGUID();
        this.aaa(sFGUID, gck2.pql);
        SFVector3 sFVector3 = gck2.pql.shh();
        nir nir2 = gck2.pql.shj();
        this.rcd.gdz().aak(sFVector3, nir2);
    }

    private void aaa(fhr fhr2) {
        this.rfp.arl(fhr2.grs);
    }
}

