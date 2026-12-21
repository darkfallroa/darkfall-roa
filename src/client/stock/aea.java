// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class aea
extends cgf
implements cgj {
    aeb aus = new aeb();

    @Override
    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
        this.aus.setMessageDelegator(this.MessageDelegator);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.Initialized = true;
            this.aus.setGUID(this.GUID);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.aus.doTick(sFGameTime);
    }
}

