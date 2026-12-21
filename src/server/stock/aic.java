// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aic
extends jle {
    private final kso azF;

    public aic(imz imz2) {
        super(imz2);
        this.azF = new kso(imz2);
    }

    public final kso wH() {
        return this.azF;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.azF.doTick(sFGameTime);
    }

    @Override
    public final void initialize() {
        super.initialize();
        this.azF.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5123: {
                this.a((bpz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 5385: {
                this.azF.a((oc)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected void a(exx exx2) {
        if (exx2.aQa == null) {
            dkh.c(5, "SFControllerManagerGroundedMonsterServer", "handleMovementObjectMessage() PositionalData is null.");
            return;
        }
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (this.aZn.bu() == null) {
            dkh.c(5, "SFControllerManagerGroundedMonsterServer", "handleMovementObjectMessage() MeshObject is null in monsterobject.");
            return;
        }
        SFGUID sFGUID = this.aZn.bu().getGUID();
        this.a(sFGUID, exx2.aQa);
        SFVector3 sFVector3 = exx2.aQa.jH();
        jei jei2 = exx2.aQa.jJ();
        this.aZn.bu().k(sFVector3, jei2);
    }

    private void a(bpz bpz2) {
        this.azF.HY(bpz2.cl);
    }
}

