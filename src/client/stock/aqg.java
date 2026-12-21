// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class aqg
extends amu
implements cgj {
    private SFGUID eer;
    private double fwq;

    public aqg() {
        super(SFPersistenceWorkerType.REQUEST_SAVE);
    }

    public void ahm(SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerRequestSave", "setObjectGUID: Can't set guid while working");
            assert (false);
            return;
        }
        this.eer = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 270: {
                this.aac((lzy)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7194: {
                this.aaa((gjb)sFMessageBase);
                break;
            }
            case 11034: {
                this.aae((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aac(lzy lzy2) {
        this.adx("Object " + String.valueOf(this.eer) + " doesn't exist");
    }

    private void aaa(gjb gjb2) {
        this.adx(null);
    }

    private void aae(gxy gxy2) {
        this.adx("Object " + String.valueOf(this.eer) + " doesn't exist");
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.eer == null) {
            this.adx("ObjectGUID is null");
            return;
        }
        this.fwq = this.MessageDelegator.fcs().TotalTime;
        gja gja2 = (gja)this.MessageDelegator.aap(7193, this.getGUID(), this.eer);
        this.MessageDelegator.abc(gja2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.bmc()) {
            return;
        }
        if (sFGameTime.TotalTime >= this.fwq + 60.0) {
            nhv.aav(5, "SFPersistenceWorkerRequestSave", "doTick: Timing out save request to " + String.valueOf(this.eer) + " after 1 minute");
            this.adx("Save request to " + String.valueOf(this.eer) + " timed out");
        }
    }
}

