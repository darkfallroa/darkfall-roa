// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aeo
extends cgf
implements cgj {
    private SFVector3 Center = new SFVector3(42082.0f, 6005.0f, 42434.0f);
    private float Radius = 100.0f;
    private SFVector3 InitialOrientation = new SFVector3(1.5707964f, 1.5707964f, 0.0f);
    private float MoveDist = 30.0f;
    private SFVector3 a = SFVector3.random(this.Center, this.Radius);
    private SFVector3 b = SFVector3.random(this.Center, this.Radius);
    private SFVector3 c = SFVector3.random(this.Center, this.Radius);
    private double NextSampleTime = 0.0;
    private double SampleTime = 3.0;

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
                this.setPose(sFGameTime.FrameTime, sFGameTime.TotalTime, (SFGUID)this.ObserverObjects.get(i));
            }
        }
    }

    private void setPose(double d, double d2, SFGUID sFGUID) {
        SFVector3 sFVector3 = new SFVector3();
        SFVector3 sFVector32 = new SFVector3();
        this.calculatePose(d2, sFVector3, sFVector32);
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
        miz2.blac = 8;
        this.MessageDelegator.aaa(miz2);
    }

    private void calculatePose(double d, SFVector3 sFVector3, SFVector3 sFVector32) {
        if (d > this.NextSampleTime) {
            this.sampleNextPoints();
            this.NextSampleTime = d + this.SampleTime;
        }
        double d2 = 1.0 - (this.NextSampleTime - d) / this.SampleTime;
        SFVector3 sFVector33 = SFVector3.cubicApproximation(this.a, this.b, this.c, (float)d2);
        sFVector3.set(sFVector33);
        this.aaa((float)d2, sFVector32);
    }

    public void sampleNextPoints() {
        this.a = this.c;
        this.b = new SFVector3(this.c.x + (this.c.x - this.b.x), this.c.y + (this.c.y - this.b.y), this.c.z + (this.c.z - this.b.z));
        this.c = SFVector3.random(this.b, this.MoveDist);
    }

    public void aaa(float f, SFVector3 sFVector3) {
        SFVector3 sFVector32 = SFVector3.cubicApproximationTangent(this.a, this.b, this.c, f);
        sFVector32.normalize();
        sFVector3.x = this.InitialOrientation.x + (float)Math.atan2(sFVector32.y, sFVector32.z);
        sFVector3.y = this.InitialOrientation.y + (float)Math.atan2(sFVector32.y, sFVector32.z);
        sFVector3.z = this.InitialOrientation.z + 0.0f;
    }
}

