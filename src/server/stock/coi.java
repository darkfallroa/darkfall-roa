// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class coi
extends age {
    public static final int ddR = 1;
    public static final int ddU = 2;
    public static final int dQZ = 4;
    public static final int dRa = 8;
    public static final int dRb = 16;
    public static final int dRc = 32;
    public static final int dRd = 64;
    public static final int dRe = 128;
    public static final int dRf = 256;
    public static final int dRg = 512;
    public static final int dRh = 1024;
    public static final int dRi = 2048;
    public static final int dRj = 4096;
    public static final int dRk = 8192;
    public static final int dRl = 16384;
    public static final int dRm = 32768;
    public static final int dRn = 0;
    public static final int dRo = 1;
    public static final int dRp = 0;
    public static final int dRq = 1;
    public static final int dRr = 2;
    public static final int dRs = 3;
    public static final int dRt = 4;
    public static final int dRu = 5;
    public static final int dRv = 6;
    private int dRw = 0;
    private int dRx = 0;
    private int TracerCreationType = 0;
    private SFVector3 FirstPoint = null;
    private SFVector3 SecondPoint = null;
    private SFVector3 Offset = null;
    private boolean FallOff = false;
    private SFColorRGBA TracerColorStart = null;
    private SFColorRGBA TracerColorEnd = null;
    private int MaxNumberOfTracePoints = 0;
    private boolean Enabled = false;
    private float UpperTransparencyStart = 0.0f;
    private float UpperTransparencyEnd = 0.0f;
    private float LowerTransparencyStart = 0.0f;
    private float LowerTransparencyEnd = 0.0f;
    private float Scale = 0.0f;
    private boolean FaceCamera = false;
    private float MinDistanceBetweenTracePoints;
    private float MaxTracerPointLifeTime;

    coi() {
        this.cd(779);
    }

    public void a(coi coi2) {
        this.dRw = coi2.dRw;
        this.dRx = coi2.dRx;
        this.TracerCreationType = coi2.TracerCreationType;
        this.FirstPoint = coi2.FirstPoint;
        this.SecondPoint = coi2.SecondPoint;
        this.Offset = coi2.Offset;
        this.FallOff = coi2.FallOff;
        this.TracerColorStart = coi2.TracerColorStart;
        this.TracerColorEnd = coi2.TracerColorEnd;
        this.MaxNumberOfTracePoints = coi2.MaxNumberOfTracePoints;
        this.Enabled = coi2.Enabled;
        this.UpperTransparencyStart = coi2.UpperTransparencyStart;
        this.UpperTransparencyEnd = coi2.UpperTransparencyEnd;
        this.LowerTransparencyStart = coi2.LowerTransparencyStart;
        this.LowerTransparencyEnd = coi2.LowerTransparencyEnd;
        this.Scale = coi2.Scale;
        this.FaceCamera = coi2.FaceCamera;
        this.MinDistanceBetweenTracePoints = coi2.MinDistanceBetweenTracePoints;
        this.MaxTracerPointLifeTime = coi2.MaxTracerPointLifeTime;
        super.a(coi2);
    }

    public int aih() {
        return this.dRx;
    }

    public void ma(int n2) {
        this.dRx = n2;
    }

    public int aii() {
        return this.dRw;
    }

    public void mb(int n2) {
        this.dRw = n2;
    }

    public int getTracerCreationType() {
        return this.TracerCreationType;
    }

    public void setTracerCreationType(int n2) {
        this.TracerCreationType = n2;
    }

    public SFVector3 getFirstPoint() {
        return this.FirstPoint;
    }

    public void setFirstPoint(SFVector3 sFVector3) {
        this.FirstPoint = sFVector3;
    }

    public SFVector3 getSecondPoint() {
        return this.SecondPoint;
    }

    public void setSecondPoint(SFVector3 sFVector3) {
        this.SecondPoint = sFVector3;
    }

    public SFVector3 getOffset() {
        return this.Offset;
    }

    public void setOffset(SFVector3 sFVector3) {
        this.Offset = sFVector3;
    }

    public boolean isFallOff() {
        return this.FallOff;
    }

    public void setFallOff(boolean bl2) {
        this.FallOff = bl2;
    }

    public SFColorRGBA getTracerColorStart() {
        return this.TracerColorStart;
    }

    public void setTracerColorStart(SFColorRGBA sFColorRGBA) {
        this.TracerColorStart = sFColorRGBA;
    }

    public SFColorRGBA getTracerColorEnd() {
        return this.TracerColorEnd;
    }

    public void setTracerColorEnd(SFColorRGBA sFColorRGBA) {
        this.TracerColorEnd = sFColorRGBA;
    }

    public int getMaxNumberOfTracePoints() {
        return this.MaxNumberOfTracePoints;
    }

    public void setMaxNumberOfTracePoints(int n2) {
        this.MaxNumberOfTracePoints = n2;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public void setEnabled(boolean bl2) {
        this.Enabled = bl2;
    }

    public float getUpperTransparencyStart() {
        return this.UpperTransparencyStart;
    }

    public void setUpperTransparencyStart(float f2) {
        this.UpperTransparencyStart = f2;
    }

    public float getUpperTransparencyEnd() {
        return this.UpperTransparencyEnd;
    }

    public void setUpperTransparencyEnd(float f2) {
        this.UpperTransparencyEnd = f2;
    }

    public float getLowerTransparencyStart() {
        return this.LowerTransparencyStart;
    }

    public void setLowerTransparencyStart(float f2) {
        this.LowerTransparencyStart = f2;
    }

    public float getLowerTransparencyEnd() {
        return this.LowerTransparencyEnd;
    }

    public void setLowerTransparencyEnd(float f2) {
        this.LowerTransparencyEnd = f2;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f2) {
        this.Scale = f2;
    }

    public boolean isFaceCamera() {
        return this.FaceCamera;
    }

    public void setFaceCamera(boolean bl2) {
        this.FaceCamera = bl2;
    }

    public float getMaxTracerPointLifeTime() {
        return this.MaxTracerPointLifeTime;
    }

    public void setMaxTracerPointLifeTime(float f2) {
        this.MaxTracerPointLifeTime = f2;
    }

    public float getMinDistanceBetweenTracePoints() {
        return this.MinDistanceBetweenTracePoints;
    }

    public void setMinDistanceBetweenTracePoints(float f2) {
        this.MinDistanceBetweenTracePoints = f2;
    }
}

