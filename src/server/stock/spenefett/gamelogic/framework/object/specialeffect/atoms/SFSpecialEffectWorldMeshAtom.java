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

    public void setWorldMeshAtomType(int n2) {
        if (!this.Initialized) {
            this.WorldMeshAtomType = n2;
        }
    }

    public int getRotateAxis() {
        return this.RotateAxis;
    }

    public void setRotateAxis(int n2) {
        this.RotateAxis = n2;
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

    public void setRotationsPerSecond(double d2) {
        this.RotationsPerSecond = d2;
    }

    public float getScaleStart() {
        return this.ScaleStart;
    }

    public void setScaleStart(float f2) {
        this.ScaleStart = f2;
    }

    public float getScaleEnd() {
        return this.ScaleEnd;
    }

    public void setScaleEnd(float f2) {
        this.ScaleEnd = f2;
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
            this.WorldMeshTargetObjectGUID = this.MessageDelegator.DT();
        }
    }

    @Override
    public void cleanUp() {
        if (this.CreateObject) {
            this.MessageDelegator.bv(this.WorldMeshTargetObjectGUID);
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
        izh izh2 = new izh();
        izh2.setGUID(this.WorldMeshTargetObjectGUID);
        izh2.fT(izh2.getGUID());
        izh2.setServerObject(false);
        izh2.setObjectDescriptionFilename(string);
        izh2.setPosition(this.Position);
        izh2.x(new SFVector3());
        izh2.setVisible(false);
        this.MessageDelegator.a(izh2);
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
        float f2 = (float)((this.MessageDelegator.yx().TotalTime - this.StartTime) / this.Duration);
        if (f2 > 1.0f) {
            return;
        }
        float f3 = this.lerp(f2, this.ScaleStart, this.ScaleEnd);
        jjx jjx2 = (jjx)this.MessageDelegator.a(1029, this.GUID, this.WorldMeshTargetObjectGUID);
        jjx2.Fs(1);
        jjx2.setScale(f3);
        this.MessageDelegator.w(jjx2);
    }

    private void doRotate() {
        if (this.RotateAxis == 0) {
            return;
        }
        double d2 = Math.PI * this.MessageDelegator.yx().FrameTime * this.RotationsPerSecond;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        if ((this.RotateAxis & 1) != 0) {
            f2 = (float)d2;
        }
        if ((this.RotateAxis & 2) != 0) {
            f3 = (float)d2;
        }
        if ((this.RotateAxis & 4) != 0) {
            f4 = (float)d2;
        }
        SFVector3 sFVector32 = new SFVector3(f2, f3, f4);
        enl enl2 = (enl)this.MessageDelegator.a(1025, this.GUID, this.WorldMeshTargetObjectGUID);
        enl2.setPosition(sFVector3);
        enl2.setRotation(new jei(sFVector32));
        enl2.qT(128);
        this.MessageDelegator.w(enl2);
    }

    private void doBirdMove() {
        SFVector3 sFVector3 = new SFVector3();
        double d2 = this.MessageDelegator.yx().FrameTime * 0.2;
        sFVector3.setY((float)d2);
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty()) {
            if (this.Center == null) {
                this.Center = new SFVector3(this.Position);
                this.a = SFVector3.random(this.Center, this.Radius);
                this.b = SFVector3.random(this.Center, this.Radius);
                this.c = SFVector3.random(this.Center, this.Radius);
            }
            int n2 = this.ObserverObjects.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                this.setPose(this.MessageDelegator.yx().FrameTime, this.MessageDelegator.yx().TotalTime, (SFGUID)this.ObserverObjects.get(i2));
            }
        }
    }

    private void setPose(double d2, double d3, SFGUID sFGUID) {
        SFVector3 sFVector3 = new SFVector3();
        SFVector3 sFVector32 = new SFVector3();
        this.calculatePose(d3, sFVector3, sFVector32);
        enl enl2 = (enl)this.MessageDelegator.a(1025, this.GUID, this.WorldMeshTargetObjectGUID);
        enl2.setPosition(sFVector3);
        enl2.setRotation(new jei(sFVector32));
        enl2.qT(8);
        this.MessageDelegator.w(enl2);
    }

    private void calculatePose(double d2, SFVector3 sFVector3, SFVector3 sFVector32) {
        if (d2 > this.NextSampleTime) {
            this.sampleNextPoints();
            this.NextSampleTime = d2 + this.SampleTime;
        }
        double d3 = 1.0 - (this.NextSampleTime - d2) / this.SampleTime;
        SFVector3 sFVector33 = SFVector3.cubicApproximation(this.a, this.b, this.c, (float)d3);
        sFVector3.set(sFVector33);
        this.getEulerAngles(d3, sFVector32);
    }

    public void sampleNextPoints() {
        this.a = this.c;
        this.b = new SFVector3(this.c.x + (this.c.x - this.b.x), this.c.y + (this.c.y - this.b.y), this.c.z + (this.c.z - this.b.z));
        this.c = SFVector3.random(this.b, this.MoveDist);
    }

    public void getEulerAngles(double d2, SFVector3 sFVector3) {
        SFVector3 sFVector32 = SFVector3.cubicApproximationTangent(this.a, this.b, this.c, (float)d2);
        sFVector32.normalize();
        sFVector3.x = this.InitialOrientation.x + (float)Math.atan2(sFVector32.y, sFVector32.z);
        sFVector3.y = this.InitialOrientation.y + (float)Math.atan2(sFVector32.y, sFVector32.z);
        sFVector3.z = this.InitialOrientation.z + 0.0f;
    }
}

