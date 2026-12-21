// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aek
extends cgf
implements cgj {
    private double awk = 0.1;

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.Initialized = true;
            if (this.ObserverObjects != null && this.ObserverObjects.isEmpty()) {
                nhv.aav(5, this.getClass().getName(), "No Observer Objects to Controll!");
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty() && this.Active) {
            int n = this.ObserverObjects.size();
            for (int i = 0; i < n; ++i) {
                this.aaa(sFGameTime.FrameTime, sFGameTime.TotalTime, (SFGUID)this.ObserverObjects.get(i));
            }
        }
    }

    private void aaa(double d, double d2, SFGUID sFGUID) {
        double d3 = Math.PI * d * this.awk;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, (float)d3);
        gda gda2 = (gda)this.MessageDelegator.aap(1025, this.GUID, sFGUID);
        gda2.cqj(64);
        gda2.setPosition(sFVector3);
        gda2.setRotation(new nir(sFVector32));
        this.MessageDelegator.abc(gda2);
    }
}

