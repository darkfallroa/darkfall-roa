// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class dma
extends esw
implements lct {
    mz evE = new mz();

    @Override
    public void setMessageDelegator(exv exv2) {
        this.MessageDelegator = exv2;
        this.evE.setMessageDelegator(this.MessageDelegator);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.Initialized = true;
            this.evE.setGUID(this.GUID);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.evE.doTick(sFGameTime);
    }
}

