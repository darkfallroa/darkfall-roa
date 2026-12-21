// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSpecialEffectWorldMeshAtom
extends SFSpecialEffectAtom {
    public static final int BIRD_ANIMATION = 1;
    public static final int SCALE = 2;
    public static final int ROTATE = 4;
    public static final int AXIS_X = 1;
    public static final int AXIS_Y = 2;
    public static final int AXIS_Z = 4;
    private int RotateAxis = 0;
    private SFVector3 Position = null;
    private SFGUID WorldMeshTargetObjectGUID = null;
    private int WorldMeshAtomType = 2;
    private double RotationsPerSecond = 1.0;
    private SFVector3 Center = null;
    private float Radius = 0.2f;
    private SFVector3 InitialOrientation = new SFVector3(1.5707964f, 1.5707964f, 0.0f);
    private float MoveDist = 0.4f;
    private SFVector3 a = null;
    private SFVector3 b = null;
    private SFVector3 c = null;
    private double NextSampleTime = 0.0;
    private double SampleTime = 1.0;
    private int waitcount = 20;
    private boolean dosend = true;
    protected boolean CreateObject = true;
    private float ScaleStart = 1.0f;
    private float ScaleEnd = 12.0f;
    private String TargetObjectDescriptionFile = "Prop\\All\\all_barrel001.xml";

    SFSpecialEffectWorldMeshAtom() {
        this.AtomClassType = 20;
    }

    public int getWorldMeshAtomType() {
        return this.WorldMeshAtomType;
    }

    public void setWorldMeshAtomType(int n) {
        if (!this.Initialized) {
            this.WorldMeshAtomType = n;
        }
    }

    public int getRotateAxis() {
        return this.RotateAxis;
    }

    public void setRotateAxis(int n) {
        this.RotateAxis = n;
    }

    public String getTargetObjectDescriptionFile() {
        return this.TargetObjectDescriptionFile;
    }

    public void setTargetObjectDescriptionFile(String string) {
        this.TargetObjectDescriptionFile = string;
    }

    public double getRotationsPerSecond() {
        return this.RotationsPerSecond;
    }

    public void setRotationsPerSecond(double d) {
        this.RotationsPerSecond = d;
    }

    public float getScaleStart() {
        return this.ScaleStart;
    }

    public void setScaleStart(float f) {
        this.ScaleStart = f;
    }

    public float getScaleEnd() {
        return this.ScaleEnd;
    }

    public void setScaleEnd(float f) {
        this.ScaleEnd = f;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.doEffect();
    }

    @Override
    public void initialize() {
        assert (this.Position != null);
        this.WorldMeshTargetObjectGUID = null;
        if (this.WorldMeshTargetObjectGUID == null) {
            this.WorldMeshTargetObjectGUID = this.MessageDelegator.kbu();
        }
    }

    @Override
    public void cleanUp() {
        if (this.CreateObject) {
            this.MessageDelegator.aoi(this.WorldMeshTargetObjectGUID);
        }
    }

    protected void copyValues(SFSpecialEffectAtom sFSpecialEffectAtom) {
        super.copyValues(sFSpecialEffectAtom);
        SFSpecialEffectWorldMeshAtom sFSpecialEffectWorldMeshAtom = (SFSpecialEffectWorldMeshAtom)sFSpecialEffectAtom;
        sFSpecialEffectWorldMeshAtom.setWorldMeshAtomType(this.WorldMeshAtomType);
        sFSpecialEffectWorldMeshAtom.setTargetObjectDescriptionFile(this.TargetObjectDescriptionFile);
        sFSpecialEffectWorldMeshAtom.setRotateAxis(this.RotateAxis);
        sFSpecialEffectWorldMeshAtom.setRotationsPerSecond(this.RotationsPerSecond);
        sFSpecialEffectWorldMeshAtom.setScaleEnd(this.ScaleEnd);
        sFSpecialEffectWorldMeshAtom.setScaleStart(this.ScaleStart);
    }

    private void createObject(String string) {
        duw duw2 = new duw();
        duw2.setGUID(this.WorldMeshTargetObjectGUID);
        duw2.bdt(duw2.getGUID());
        duw2.ams(false);
        duw2.setObjectDescriptionFilename(string);
        duw2.setPosition(this.Position);
        duw2.aab(new SFVector3());
        duw2.setVisible(false);
        this.MessageDelegator.aaa(duw2);
    }

    private void doEffect() {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty()) {
            if ((this.WorldMeshAtomType & 1) != 0) {
                this.doBirdMove();
            }
            if ((this.WorldMeshAtomType & 2) != 0) {
                this.doScale();
            }
            if ((this.WorldMeshAtomType & 4) != 0) {
                this.doRotate();
            }
        }
    }

    private void doScale() {
        float f = (float)((this.MessageDelegator.fcs().TotalTime - this.StartTime) / this.Duration);
        if (f > 1.0f) {
            return;
        }
        float f2 = this.lerp(f, this.ScaleStart, this.ScaleEnd);
        gdf gdf2 = (gdf)this.MessageDelegator.aap(1029, this.GUID, this.WorldMeshTargetObjectGUID);
        gdf2.cqm(1);
        gdf2.setScale(f2);
        this.MessageDelegator.abd(gdf2);
    }

    private void doRotate() {
        if (this.RotateAxis == 0) {
            return;
        }
        double d = Math.PI * this.MessageDelegator.fcs().FrameTime * this.RotationsPerSecond;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        if ((this.RotateAxis & 1) != 0) {
            f = (float)d;
        }
        if ((this.RotateAxis & 2) != 0) {
            f2 = (float)d;
        }
        if ((this.RotateAxis & 4) != 0) {
            f3 = (float)d;
        }
        SFVector3 sFVector32 = new SFVector3(f, f2, f3);
        gda gda2 = (gda)this.MessageDelegator.aap(1025, this.GUID, this.WorldMeshTargetObjectGUID);
        gda2.setPosition(sFVector3);
        gda2.setRotation(new nir(sFVector32));
        gda2.cqj(128);
        this.MessageDelegator.abd(gda2);
    }

    private void doBirdMove() {
        SFVector3 sFVector3 = new SFVector3();
        double d = this.MessageDelegator.fcs().FrameTime * 0.2;
        sFVector3.setY((float)d);
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty()) {
            if (this.Center == null) {
                this.Center = new SFVector3(this.Position);
                this.a = SFVector3.random(this.Center, this.Radius);
                this.b = SFVector3.random(this.Center, this.Radius);
                this.c = SFVector3.random(this.Center, this.Radius);
            }
            int n = this.ObserverObjects.size();
            for (int i = 0; i < n; ++i) {
                this.setPose(this.MessageDelegator.fcs().FrameTime, this.MessageDelegator.fcs().TotalTime, (SFGUID)this.ObserverObjects.get(i));
            }
        }
    }

    private void setPose(double d, double d2, SFGUID sFGUID) {
        SFVector3 sFVector3 = new SFVector3();
        SFVector3 sFVector32 = new SFVector3();
        this.calculatePose(d2, sFVector3, sFVector32);
        gda gda2 = (gda)this.MessageDelegator.aap(1025, this.GUID, this.WorldMeshTargetObjectGUID);
        gda2.setPosition(sFVector3);
        gda2.setRotation(new nir(sFVector32));
        gda2.cqj(8);
        this.MessageDelegator.abd(gda2);
    }

    private void calculatePose(double d, SFVector3 sFVector3, SFVector3 sFVector32) {
        if (d > this.NextSampleTime) {
            this.sampleNextPoints();
            this.NextSampleTime = d + this.SampleTime;
        }
        double d2 = 1.0 - (this.NextSampleTime - d) / this.SampleTime;
        SFVector3 sFVector33 = SFVector3.cubicApproximation(this.a, this.b, this.c, (float)d2);
        sFVector3.set(sFVector33);
        this.getEulerAngles(d2, sFVector32);
    }

    public void sampleNextPoints() {
        this.a = this.c;
        this.b = new SFVector3(this.c.x + (this.c.x - this.b.x), this.c.y + (this.c.y - this.b.y), this.c.z + (this.c.z - this.b.z));
        this.c = SFVector3.random(this.b, this.MoveDist);
    }

    public void getEulerAngles(double d, SFVector3 sFVector3) {
        SFVector3 sFVector32 = SFVector3.cubicApproximationTangent(this.a, this.b, this.c, (float)d);
        sFVector32.normalize();
        sFVector3.x = this.InitialOrientation.x + (float)Math.atan2(sFVector32.y, sFVector32.z);
        sFVector3.y = this.InitialOrientation.y + (float)Math.atan2(sFVector32.y, sFVector32.z);
        sFVector3.z = this.InitialOrientation.z + 0.0f;
    }
}

