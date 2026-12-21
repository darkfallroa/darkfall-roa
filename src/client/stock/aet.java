// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aet
extends cgf
implements cgj {
    private double axw = 20.0;
    private SFVector3 Center = new SFVector3(42082.0f, 6005.0f, 42434.0f);
    private double axx = 200.0;

    @Override
    public void initialize() {
        if (this.ObserverObjects != null && this.ObserverObjects.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "No Observer Objects to Controll!");
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty()) {
            int n = this.ObserverObjects.size();
            for (int i = 0; i < n; ++i) {
                this.aab(sFGameTime.FrameTime, sFGameTime.TotalTime, (SFGUID)this.ObserverObjects.get(i));
            }
        }
    }

    private void aab(double d, double d2, SFGUID sFGUID) {
        SFVector3[] sFVector3Array = this.aab(d2);
        miz miz2 = (miz)this.MessageDelegator.aae(1025);
        miz2.blad = sFVector3Array[0].x;
        miz2.blae = sFVector3Array[0].y;
        miz2.blaf = sFVector3Array[0].z;
        nir nir2 = new nir(sFVector3Array[1]);
        miz2.bbm = nir2.x;
        miz2.bbn = nir2.y;
        miz2.bbo = nir2.z;
        miz2.blag = nir2.btms;
        miz2.ahm(sFGUID);
        miz2.blu(this.GUID);
        miz2.bjk(false);
        miz2.blac = 8;
        this.MessageDelegator.aaa(miz2);
    }

    private SFVector3[] aab(double d) {
        double d2 = Math.PI * 2 * d / this.axw;
        double d3 = (double)this.Center.x + this.axx * Math.cos(d2);
        double d4 = this.Center.y;
        double d5 = (double)this.Center.z + this.axx * Math.sin(d2);
        SFVector3[] sFVector3Array = new SFVector3[]{new SFVector3((float)d3, (float)d4, (float)d5), new SFVector3((float)d2, 0.0f, 0.0f)};
        return sFVector3Array;
    }
}

