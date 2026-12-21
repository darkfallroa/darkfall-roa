// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class els
extends esw
implements lct {
    lk avF;
    private SFVector3 frg;
    private SFVector3 frh;
    private SFVector3 fri;
    private int frj = 0;
    private double NextSampleTime = 0.0;
    private boolean Finished = false;
    private SFVector3 InitialOrientation = new SFVector3();
    List frk = kvs.cgy();
    public static final String frl = "gizmos/gizmo_light01.xml";
    public static final String frm = "gizmos/gizmo_spawnpoint_01.xml";
    public boolean frn;
    public boolean fro;

    @Override
    public void initialize() {
        assert (this.avF != null);
        assert (this.avF.hK().size() > 2);
        this.frg = (SFVector3)this.avF.hK().get(0);
        this.frh = (SFVector3)this.avF.hK().get(1);
        this.fri = (SFVector3)this.avF.hK().get(2);
        if (this.frn) {
            this.b(this.avF);
            if (this.frj + 3 < this.avF.hK().size()) {
                this.sampleNextPoints();
                this.b(this.avF);
            }
            return;
        }
        this.NextSampleTime = this.MessageDelegator.yx().TotalTime + (double)this.avF.getDuration();
        if (this.ObserverObjects != null && this.ObserverObjects.isEmpty()) {
            dkh.c(5, this.getClass().getName(), "No Observer Objects to Controll!");
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.fro) {
            this.reset();
            this.MessageDelegator.bv(this.GUID);
            return;
        }
        if (this.frn) {
            return;
        }
        if (this.Finished) {
            dkh.c(0, this.getClass().getSimpleName(), "doTick() : Finished");
            this.MessageDelegator.bv(this.GUID);
            return;
        }
        this.a(sFGameTime.FrameTime, sFGameTime.TotalTime);
    }

    private void a(double d2, double d3) {
        SFVector3 sFVector3 = new SFVector3();
        SFVector3 sFVector32 = new SFVector3();
        this.calculatePose(d3, sFVector3, sFVector32);
        aka aka2 = (aka)this.MessageDelegator.a(2049, this.GUID, bvd.cyr);
        int n2 = 4;
        if (this.avF.hN()) {
            n2 |= 8;
        }
        aka2.dZ(n2);
        aka2.setPosition(sFVector3);
        aka2.setRotation(new jei(sFVector32));
        this.MessageDelegator.w(aka2);
    }

    private void calculatePose(double d2, SFVector3 sFVector3, SFVector3 sFVector32) {
        if (d2 > this.NextSampleTime) {
            if (this.frj + 3 < this.avF.hK().size()) {
                this.sampleNextPoints();
                this.NextSampleTime = d2 + (double)this.avF.getDuration();
            } else {
                this.Finished = true;
            }
        }
        double d3 = 1.0 - (this.NextSampleTime - d2) / (double)this.avF.getDuration();
        SFVector3 sFVector33 = SFVector3.cubicApproximation(this.frg, this.frh, this.fri, (float)d3);
        sFVector3.set(sFVector33);
        if (this.avF.hN()) {
            this.b(sFVector32, d3);
        }
    }

    public void sampleNextPoints() {
        dkh.c(0, this.getClass().getSimpleName(), "sampleNextPoints() : ..");
        this.frj += 3;
        this.frg = this.fri;
        this.fri = (SFVector3)this.avF.hK().get(this.frj);
        this.frh = new SFVector3(this.frg.x + (this.fri.x - this.frg.x), this.frg.y + (this.fri.y - this.frg.y), this.frg.z + (this.fri.z - this.frg.z));
        dkh.c(0, this.getClass().getSimpleName(), "sampleNextPoints() : Pos1 = " + this.frg);
        dkh.c(0, this.getClass().getSimpleName(), "sampleNextPoints() : Pos2 = " + this.frh);
        dkh.c(0, this.getClass().getSimpleName(), "sampleNextPoints() : Pos3 = " + this.fri);
    }

    private void b(SFVector3 sFVector3, double d2) {
        SFVector3.lerpOut(this.avF.hM(), this.avF.hL(), (float)d2, sFVector3);
    }

    private void a(float f2, SFVector3 sFVector3) {
        SFVector3 sFVector32 = SFVector3.cubicApproximationTangent(this.frg, this.frh, this.fri, f2);
        sFVector32.normalize();
        sFVector3.x = this.InitialOrientation.x + (float)Math.atan2(sFVector32.y, sFVector32.z);
        sFVector3.y = this.InitialOrientation.y + (float)Math.atan2(sFVector32.y, sFVector32.z);
        sFVector3.z = this.InitialOrientation.z + 0.0f;
    }

    public lk aEm() {
        return this.avF;
    }

    public void a(lk lk2) {
        this.avF = lk2;
    }

    @Override
    public void reset() {
        this.avF = null;
        this.Finished = false;
        this.frj = 0;
        this.NextSampleTime = 0.0;
        this.InitialOrientation = new SFVector3();
        this.awU();
        this.frn = false;
    }

    private void b(lk lk2) {
        int n2 = 10;
        this.a(this.frg, new jei(), frm);
        this.a(this.frh, new jei(), frm);
        this.a(this.fri, new jei(), frm);
        int n3 = n2;
        for (int i2 = 0; i2 <= n3; ++i2) {
            SFVector3 sFVector3 = new SFVector3();
            SFVector3 sFVector32 = new SFVector3();
            double d2 = (double)i2 / (double)n2;
            SFVector3 sFVector33 = SFVector3.cubicApproximation(this.frg, this.frh, this.fri, (float)d2);
            sFVector3.set(sFVector33);
            if (this.avF.hN()) {
                this.b(sFVector32, d2);
            }
            this.a(sFVector3, new jei(sFVector32), frl);
        }
    }

    public void a(SFVector3 sFVector3, jei jei2, String string) {
        if (this.MessageDelegator == null) assert (false);
        izh izh2 = new izh();
        izh2.setGUID(this.MessageDelegator.DT());
        izh2.setObjectDescriptionFilename(string);
        izh2.setPosition(sFVector3);
        izh2.setRotation(jei2);
        izh2.setWorldbuilderSaveable(false);
        this.MessageDelegator.a(izh2);
        this.frk.add(izh2);
    }

    public void awU() {
        for (izh izh2 : this.frk) {
            this.MessageDelegator.bv(izh2.getGUID());
        }
        this.frk.clear();
    }
}

