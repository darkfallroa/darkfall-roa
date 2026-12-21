// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class est
extends etv
implements lct {
    private SFGUID bT;
    private double fAl;

    public est() {
        super(SFPersistenceWorkerType.REQUEST_SAVE);
    }

    public void c(SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerRequestSave", "setObjectGUID: Can't set guid while working");
            assert (false);
            return;
        }
        this.bT = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
                this.c((dky)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7194: {
                this.a((kzv)sFMessageBase);
                break;
            }
            case 11034: {
                this.f((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void c(dky dky2) {
        this.pI("Object " + this.bT + " doesn't exist");
    }

    private void a(kzv kzv2) {
        this.pI(null);
    }

    private void f(lpv lpv2) {
        this.pI("Object " + this.bT + " doesn't exist");
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        if (this.bT == null) {
            this.pI("ObjectGUID is null");
            return;
        }
        this.fAl = this.MessageDelegator.yx().TotalTime;
        gpq gpq2 = (gpq)this.MessageDelegator.a(7193, this.getGUID(), this.bT);
        this.MessageDelegator.d(gpq2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.bTA()) {
            return;
        }
        if (sFGameTime.TotalTime >= this.fAl + 60.0) {
            dkh.c(5, "SFPersistenceWorkerRequestSave", "doTick: Timing out save request to " + this.bT + " after 1 minute");
            this.pI("Save request to " + this.bT + " timed out");
        }
    }
}

