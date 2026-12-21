// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class nnr
extends cgf
implements cgj {
    nnq bvcu;
    private SFVector3 bvcv;
    private SFVector3 bvcw;
    private SFVector3 bvcx;
    private int bvcy = 0;
    private double NextSampleTime = 0.0;
    private boolean Finished = false;
    private SFVector3 InitialOrientation = new SFVector3();
    List bvcz = ner.rzj();
    public static final String bvda = "gizmos/gizmo_light01.xml";
    public static final String bvdb = "gizmos/gizmo_spawnpoint_01.xml";
    public boolean bvdc;
    public boolean bvdd;

    @Override
    public void initialize() {
        assert (this.bvcu != null);
        assert (this.bvcu.sqa().size() > 2);
        this.bvcv = (SFVector3)this.bvcu.sqa().get(0);
        this.bvcw = (SFVector3)this.bvcu.sqa().get(1);
        this.bvcx = (SFVector3)this.bvcu.sqa().get(2);
        if (this.bvdc) {
            this.aab(this.bvcu);
            if (this.bvcy + 3 < this.bvcu.sqa().size()) {
                this.sampleNextPoints();
                this.aab(this.bvcu);
            }
            return;
        }
        this.NextSampleTime = this.MessageDelegator.fcs().TotalTime + (double)this.bvcu.getDuration();
        if (this.ObserverObjects != null && this.ObserverObjects.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "No Observer Objects to Controll!");
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.bvdd) {
            this.reset();
            this.MessageDelegator.aoi(this.GUID);
            return;
        }
        if (this.bvdc) {
            return;
        }
        if (this.Finished) {
            nhv.aav(0, this.getClass().getSimpleName(), "doTick() : Finished");
            this.MessageDelegator.aoi(this.GUID);
            return;
        }
        this.aal(sFGameTime.FrameTime, sFGameTime.TotalTime);
    }

    private void aal(double d, double d2) {
        SFVector3 sFVector3 = new SFVector3();
        SFVector3 sFVector32 = new SFVector3();
        this.calculatePose(d2, sFVector3, sFVector32);
        equ equ2 = (equ)this.MessageDelegator.aap(2049, this.GUID, net.bbr);
        int n = 4;
        if (this.bvcu.sqd()) {
            n |= 8;
        }
        equ2.cjg(n);
        equ2.setPosition(sFVector3);
        equ2.setRotation(new nir(sFVector32));
        this.MessageDelegator.abd(equ2);
    }

    private void calculatePose(double d, SFVector3 sFVector3, SFVector3 sFVector32) {
        if (d > this.NextSampleTime) {
            if (this.bvcy + 3 < this.bvcu.sqa().size()) {
                this.sampleNextPoints();
                this.NextSampleTime = d + (double)this.bvcu.getDuration();
            } else {
                this.Finished = true;
            }
        }
        double d2 = 1.0 - (this.NextSampleTime - d) / (double)this.bvcu.getDuration();
        SFVector3 sFVector33 = SFVector3.cubicApproximation(this.bvcv, this.bvcw, this.bvcx, (float)d2);
        sFVector3.set(sFVector33);
        if (this.bvcu.sqd()) {
            this.aac(sFVector32, d2);
        }
    }

    public void sampleNextPoints() {
        nhv.aav(0, this.getClass().getSimpleName(), "sampleNextPoints() : ..");
        this.bvcy += 3;
        this.bvcv = this.bvcx;
        this.bvcx = (SFVector3)this.bvcu.sqa().get(this.bvcy);
        this.bvcw = new SFVector3(this.bvcv.x + (this.bvcx.x - this.bvcv.x), this.bvcv.y + (this.bvcx.y - this.bvcv.y), this.bvcv.z + (this.bvcx.z - this.bvcv.z));
        nhv.aav(0, this.getClass().getSimpleName(), "sampleNextPoints() : Pos1 = " + String.valueOf(this.bvcv));
        nhv.aav(0, this.getClass().getSimpleName(), "sampleNextPoints() : Pos2 = " + String.valueOf(this.bvcw));
        nhv.aav(0, this.getClass().getSimpleName(), "sampleNextPoints() : Pos3 = " + String.valueOf(this.bvcx));
    }

    private void aac(SFVector3 sFVector3, double d) {
        SFVector3.lerpOut(this.bvcu.sqc(), this.bvcu.sqb(), (float)d, sFVector3);
    }

    private void aaa(float f, SFVector3 sFVector3) {
        SFVector3 sFVector32 = SFVector3.cubicApproximationTangent(this.bvcv, this.bvcw, this.bvcx, f);
        sFVector32.normalize();
        sFVector3.x = this.InitialOrientation.x + (float)Math.atan2(sFVector32.y, sFVector32.z);
        sFVector3.y = this.InitialOrientation.y + (float)Math.atan2(sFVector32.y, sFVector32.z);
        sFVector3.z = this.InitialOrientation.z + 0.0f;
    }

    public nnq sqf() {
        return this.bvcu;
    }

    public void aaa(nnq nnq2) {
        this.bvcu = nnq2;
    }

    @Override
    public void reset() {
        this.bvcu = null;
        this.Finished = false;
        this.bvcy = 0;
        this.NextSampleTime = 0.0;
        this.InitialOrientation = new SFVector3();
        this.kad();
        this.bvdc = false;
    }

    private void aab(nnq nnq2) {
        int n = 10;
        this.aaa(this.bvcv, new nir(), bvdb);
        this.aaa(this.bvcw, new nir(), bvdb);
        this.aaa(this.bvcx, new nir(), bvdb);
        int n2 = n;
        for (int i = 0; i <= n2; ++i) {
            SFVector3 sFVector3 = new SFVector3();
            SFVector3 sFVector32 = new SFVector3();
            double d = (double)i / (double)n;
            SFVector3 sFVector33 = SFVector3.cubicApproximation(this.bvcv, this.bvcw, this.bvcx, (float)d);
            sFVector3.set(sFVector33);
            if (this.bvcu.sqd()) {
                this.aac(sFVector32, d);
            }
            this.aaa(sFVector3, new nir(sFVector32), bvda);
        }
    }

    public void aaa(SFVector3 sFVector3, nir nir2, String string) {
        if (this.MessageDelegator == null) assert (false);
        duw duw2 = new duw();
        duw2.setGUID(this.MessageDelegator.kbu());
        duw2.setObjectDescriptionFilename(string);
        duw2.setPosition(sFVector3);
        duw2.setRotation(nir2);
        duw2.setWorldbuilderSaveable(false);
        this.MessageDelegator.aaa(duw2);
        this.bvcz.add(duw2);
    }

    public void kad() {
        for (duw duw2 : this.bvcz) {
            this.MessageDelegator.aoi(duw2.getGUID());
        }
        this.bvcz.clear();
    }
}

