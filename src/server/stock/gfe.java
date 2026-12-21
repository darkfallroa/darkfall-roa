// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gfe
extends esw
implements lct {
    private double aLV = 0.1;

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.Initialized = true;
            if (this.ObserverObjects != null && this.ObserverObjects.isEmpty()) {
                dkh.c(5, this.getClass().getName(), "No Observer Objects to Controll!");
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty() && this.Active) {
            int n2 = this.ObserverObjects.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                this.b(sFGameTime.FrameTime, sFGameTime.TotalTime, (SFGUID)this.ObserverObjects.get(i2));
            }
        }
    }

    private void b(double d2, double d3, SFGUID sFGUID) {
        double d4 = Math.PI * d2 * this.aLV;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, (float)d4);
        enl enl2 = (enl)this.MessageDelegator.a(1025, this.GUID, sFGUID);
        enl2.qT(64);
        enl2.setPosition(sFVector3);
        enl2.setRotation(new jei(sFVector32));
        this.MessageDelegator.d(enl2);
    }
}

