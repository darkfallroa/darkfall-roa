// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class lfm
extends esw
implements lct {
    private double aLV = 0.2;

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.Initialized = true;
            if (this.ObserverObjects == null || this.ObserverObjects.isEmpty()) {
                // empty if block
            }
            if (this.ObserverObjects == null) {
                this.ObserverObjects = kvs.cgy();
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty() && this.Active) {
            for (int i2 = 0; i2 < this.ObserverObjects.size(); ++i2) {
                this.b(sFGameTime.FrameTime, sFGameTime.TotalTime, (SFGUID)this.ObserverObjects.get(i2));
            }
        }
    }

    private void b(double d2, double d3, SFGUID sFGUID) {
        double d4 = Math.PI * d2 * this.aLV;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        SFVector3 sFVector32 = new SFVector3((float)d4, 0.0f, 0.0f);
        bog bog2 = (bog)this.MessageDelegator.ef(1025);
        bog2.cIC = sFVector3.x;
        bog2.cID = sFVector3.y;
        bog2.cIE = sFVector3.z;
        jei jei2 = new jei(sFVector32);
        bog2.cym = jei2.x;
        bog2.cyn = jei2.y;
        bog2.cyo = jei2.z;
        bog2.cIF = jei2.jxk;
        bog2.c(sFGUID);
        bog2.i(this.GUID);
        bog2.ey(false);
        bog2.cIB = 64;
        this.MessageDelegator.a(bog2);
    }
}

