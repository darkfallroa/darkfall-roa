// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ccl
extends esw
implements lct {
    SFGUID dxQ = null;
    SFVector3 dxR = new SFVector3(1.0f, 0.0f, 0.0f);
    SFVector3 dxS = new SFVector3(0.0f, 0.0f, 5.0E-4f);

    @Override
    public void initialize() {
        if (this.ObserverObjects != null && this.ObserverObjects.isEmpty()) {
            dkh.c(5, this.getClass().getName(), "No Observer Objects to Controll!");
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty() && this.dxQ == null) {
            this.dxQ = (SFGUID)this.ObserverObjects.get(0);
        }
        if (this.dxQ != null) {
            this.dZ(this.dxQ);
        }
    }

    private void dZ(SFGUID sFGUID) {
        ara ara2 = (ara)this.MessageDelegator.a(1797, this.GUID, sFGUID);
        ara2.eW(16);
        this.dxR.add(this.dxS);
        ara2.G(this.dxR);
        this.MessageDelegator.y(ara2);
    }
}

