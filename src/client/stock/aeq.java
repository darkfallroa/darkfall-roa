// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aeq
extends cgf
implements cgj {
    SFGUID aww = null;
    SFVector3 awx = new SFVector3(1.0f, 0.0f, 0.0f);
    SFVector3 awy = new SFVector3(0.0f, 0.0f, 5.0E-4f);

    @Override
    public void initialize() {
        if (this.ObserverObjects != null && this.ObserverObjects.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "No Observer Objects to Controll!");
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty() && this.aww == null) {
            this.aww = (SFGUID)this.ObserverObjects.get(0);
        }
        if (this.aww != null) {
            this.aav(this.aww);
        }
    }

    private void aav(SFGUID sFGUID) {
        flk flk2 = (flk)this.MessageDelegator.aap(1797, this.GUID, sFGUID);
        flk2.cnw(16);
        this.awx.add(this.awy);
        flk2.agi(this.awx);
        this.MessageDelegator.abg(flk2);
    }
}

