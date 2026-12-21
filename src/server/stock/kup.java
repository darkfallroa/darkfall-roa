// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class kup
extends eai {
    private float Radius_1;
    private float Radius_2;
    private float TimeOfOneRevolution;
    private float SpiralFrequency_1;
    private float SpiralFrequency_2;
    public static final int kLd = 0;
    public static final int kLe = 1;
    public static final int kLf = 2;
    private int TrajectoryPlane = 0;

    public kup() {
        this.setDefaultValues();
    }

    public void setDefaultValues() {
        this.Radius_1 = 1.0f;
        this.Radius_2 = 1.0f;
        this.TimeOfOneRevolution = 1.0f;
        this.SpiralFrequency_1 = 1.0f;
        this.SpiralFrequency_2 = 1.0f;
    }

    private SFVector3 L(double d2) {
        float f2 = this.Radius_1 * (float)Math.abs(Math.sin((d2 *= (double)((float)(Math.PI * 2 / (double)this.TimeOfOneRevolution))) * (double)this.SpiralFrequency_1 * 0.5));
        float f3 = this.Radius_2 * (float)Math.abs(Math.sin(d2 * (double)this.SpiralFrequency_2 * 0.5));
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (float)Math.cos(d2) * f2;
        sFVector3.y = 0.0f;
        sFVector3.z = (float)Math.sin(d2) * f3;
        return sFVector3;
    }

    @Override
    public SFVector3 u(double d2) {
        SFVector3 sFVector3 = this.L(d2);
        if (this.TrajectoryPlane == 1) {
            sFVector3.y = sFVector3.z;
            sFVector3.z = 0.0f;
        } else if (this.TrajectoryPlane == 2) {
            sFVector3.y = sFVector3.x;
            sFVector3.x = 0.0f;
        }
        return sFVector3;
    }

    public float getRadius_1() {
        return this.Radius_1;
    }

    public void setRadius_1(float f2) {
        this.Radius_1 = f2;
    }

    public float getRadius_2() {
        return this.Radius_2;
    }

    public void setRadius_2(float f2) {
        this.Radius_2 = f2;
    }

    public float getTimeOfOneRevolution() {
        return this.TimeOfOneRevolution;
    }

    public void setTimeOfOneRevolution(float f2) {
        this.TimeOfOneRevolution = f2;
    }

    public float getSpiralFrequency_1() {
        return this.SpiralFrequency_1;
    }

    public void setSpiralFrequency_1(float f2) {
        this.SpiralFrequency_1 = f2;
    }

    public float getSpiralFrequency_2() {
        return this.SpiralFrequency_2;
    }

    public void setSpiralFrequency_2(float f2) {
        this.SpiralFrequency_2 = f2;
    }

    public int getTrajectoryPlane() {
        return this.TrajectoryPlane;
    }

    public void setTrajectoryPlane(int n2) {
        this.TrajectoryPlane = n2;
    }
}

