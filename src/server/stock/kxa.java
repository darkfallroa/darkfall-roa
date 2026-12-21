// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kxa
extends esw
implements lct {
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
            dkh.c(5, this.getClass().getName(), "No Observer Objects to Controll!");
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty()) {
            int n2 = this.ObserverObjects.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                this.setPose(sFGameTime.FrameTime, sFGameTime.TotalTime, (SFGUID)this.ObserverObjects.get(i2));
            }
        }
    }

    private void setPose(double d2, double d3, SFGUID sFGUID) {
        SFVector3 sFVector3 = new SFVector3();
        SFVector3 sFVector32 = new SFVector3();
        this.calculatePose(d3, sFVector3, sFVector32);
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
        bog2.cIB = 8;
        this.MessageDelegator.a(bog2);
    }

    private void calculatePose(double d2, SFVector3 sFVector3, SFVector3 sFVector32) {
        if (d2 > this.NextSampleTime) {
            this.sampleNextPoints();
            this.NextSampleTime = d2 + this.SampleTime;
        }
        double d3 = 1.0 - (this.NextSampleTime - d2) / this.SampleTime;
        SFVector3 sFVector33 = SFVector3.cubicApproximation(this.a, this.b, this.c, (float)d3);
        sFVector3.set(sFVector33);
        this.a((float)d3, sFVector32);
    }

    public void sampleNextPoints() {
        this.a = this.c;
        this.b = new SFVector3(this.c.x + (this.c.x - this.b.x), this.c.y + (this.c.y - this.b.y), this.c.z + (this.c.z - this.b.z));
        this.c = SFVector3.random(this.b, this.MoveDist);
    }

    public void a(float f2, SFVector3 sFVector3) {
        SFVector3 sFVector32 = SFVector3.cubicApproximationTangent(this.a, this.b, this.c, f2);
        sFVector32.normalize();
        sFVector3.x = this.InitialOrientation.x + (float)Math.atan2(sFVector32.y, sFVector32.z);
        sFVector3.y = this.InitialOrientation.y + (float)Math.atan2(sFVector32.y, sFVector32.z);
        sFVector3.z = this.InitialOrientation.z + 0.0f;
    }
}

