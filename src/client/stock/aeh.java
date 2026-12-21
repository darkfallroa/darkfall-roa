// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aeh
extends cgf
implements cgj {
    private double awk = 0.2;

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.Initialized = true;
            if (this.ObserverObjects == null || this.ObserverObjects.isEmpty()) {
                // empty if block
            }
            if (this.ObserverObjects == null) {
                this.ObserverObjects = ner.rzj();
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty() && this.Active) {
            for (int i = 0; i < this.ObserverObjects.size(); ++i) {
                this.aaa(sFGameTime.FrameTime, sFGameTime.TotalTime, (SFGUID)this.ObserverObjects.get(i));
            }
        }
    }

    private void aaa(double d, double d2, SFGUID sFGUID) {
        double d3 = Math.PI * d * this.awk;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        SFVector3 sFVector32 = new SFVector3((float)d3, 0.0f, 0.0f);
        miz miz2 = (miz)this.MessageDelegator.aae(1025);
        miz2.blad = sFVector3.x;
        miz2.blae = sFVector3.y;
        miz2.blaf = sFVector3.z;
        nir nir2 = new nir(sFVector32);
        miz2.bbm = nir2.x;
        miz2.bbn = nir2.y;
        miz2.bbo = nir2.z;
        miz2.blag = nir2.btms;
        miz2.ahm(sFGUID);
        miz2.blu(this.GUID);
        miz2.bjk(false);
        miz2.blac = 64;
        this.MessageDelegator.aaa(miz2);
    }
}

