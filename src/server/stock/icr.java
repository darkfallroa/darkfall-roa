// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class icr
extends idi
implements lct {
    public final SFGUID bp;
    private SFGUID aAX = null;
    private bdf nH = null;

    public icr(SFGUID sFGUID, float f2) {
        super(f2);
        this.bp = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.nH = (bdf)this.MessageDelegator.aKm().bkz().br(this.bp);
        this.Active = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aAX == null && this.nH.isReadyToRun()) {
            this.Active = false;
            this.aAX = this.nH.Jr();
            this.jO(this.aAX);
        }
    }
}

