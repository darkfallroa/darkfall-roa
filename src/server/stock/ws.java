// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ws
extends esw
implements lct {
    private double Vw = 20.0;
    private SFVector3 Center = new SFVector3(42082.0f, 6005.0f, 42434.0f);
    private double Vx = 200.0;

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
                this.a(sFGameTime.FrameTime, sFGameTime.TotalTime, (SFGUID)this.ObserverObjects.get(i2));
            }
        }
    }

    private void a(double d2, double d3, SFGUID sFGUID) {
        SFVector3[] sFVector3Array = this.s(d3);
        bog bog2 = (bog)this.MessageDelegator.ef(1025);
        bog2.cIC = sFVector3Array[0].x;
        bog2.cID = sFVector3Array[0].y;
        bog2.cIE = sFVector3Array[0].z;
        jei jei2 = new jei(sFVector3Array[1]);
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

    private SFVector3[] s(double d2) {
        double d3 = Math.PI * 2 * d2 / this.Vw;
        double d4 = (double)this.Center.x + this.Vx * Math.cos(d3);
        double d5 = this.Center.y;
        double d6 = (double)this.Center.z + this.Vx * Math.sin(d3);
        SFVector3[] sFVector3Array = new SFVector3[]{new SFVector3((float)d4, (float)d5, (float)d6), new SFVector3((float)d3, 0.0f, 0.0f)};
        return sFVector3Array;
    }
}

