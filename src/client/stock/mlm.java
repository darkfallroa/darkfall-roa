// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class mlm
extends mlk {
    public static final int blzw = 1;
    public static final int blzx = 2;
    public static final int blzy = 4;
    public static final int blzz = 8;
    public static final int bmaa = 16;
    public static final int bmab = 32;
    public static final int bmac = 64;
    public static final int bmad = 128;
    public static final int bmae = 256;
    public static final int bmaf = 512;
    public static final int bmag = 1024;
    public static final int bmah = 2048;
    public static final int bmai = 4096;
    public static final int bmaj = 8192;
    public static final int bmak = 16384;
    public static final int bmal = 32768;
    public static final int bmam = 0;
    public static final int bman = 1;
    public static final int bmao = 0;
    public static final int bmap = 1;
    public static final int bmaq = 2;
    public static final int bmar = 3;
    public static final int bmas = 4;
    public static final int bmat = 5;
    public static final int bmau = 6;
    private int bmav = 0;
    private int bmaw = 0;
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

    mlm() {
        this.clt(779);
    }

    public void aaa(mlm mlm2) {
        this.bmav = mlm2.bmav;
        this.bmaw = mlm2.bmaw;
        this.TracerCreationType = mlm2.TracerCreationType;
        this.FirstPoint = mlm2.FirstPoint;
        this.SecondPoint = mlm2.SecondPoint;
        this.Offset = mlm2.Offset;
        this.FallOff = mlm2.FallOff;
        this.TracerColorStart = mlm2.TracerColorStart;
        this.TracerColorEnd = mlm2.TracerColorEnd;
        this.MaxNumberOfTracePoints = mlm2.MaxNumberOfTracePoints;
        this.Enabled = mlm2.Enabled;
        this.UpperTransparencyStart = mlm2.UpperTransparencyStart;
        this.UpperTransparencyEnd = mlm2.UpperTransparencyEnd;
        this.LowerTransparencyStart = mlm2.LowerTransparencyStart;
        this.LowerTransparencyEnd = mlm2.LowerTransparencyEnd;
        this.Scale = mlm2.Scale;
        this.FaceCamera = mlm2.FaceCamera;
        this.MinDistanceBetweenTracePoints = mlm2.MinDistanceBetweenTracePoints;
        this.MaxTracerPointLifeTime = mlm2.MaxTracerPointLifeTime;
        super.aaa(mlm2);
    }

    public int rib() {
        return this.bmaw;
    }

    public void dru(int n) {
        this.bmaw = n;
    }

    public int ric() {
        return this.bmav;
    }

    public void drv(int n) {
        this.bmav = n;
    }

    public int getTracerCreationType() {
        return this.TracerCreationType;
    }

    public void setTracerCreationType(int n) {
        this.TracerCreationType = n;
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

    public void setFallOff(boolean bl) {
        this.FallOff = bl;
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

    public void setMaxNumberOfTracePoints(int n) {
        this.MaxNumberOfTracePoints = n;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public void setEnabled(boolean bl) {
        this.Enabled = bl;
    }

    public float getUpperTransparencyStart() {
        return this.UpperTransparencyStart;
    }

    public void setUpperTransparencyStart(float f) {
        this.UpperTransparencyStart = f;
    }

    public float getUpperTransparencyEnd() {
        return this.UpperTransparencyEnd;
    }

    public void setUpperTransparencyEnd(float f) {
        this.UpperTransparencyEnd = f;
    }

    public float getLowerTransparencyStart() {
        return this.LowerTransparencyStart;
    }

    public void setLowerTransparencyStart(float f) {
        this.LowerTransparencyStart = f;
    }

    public float getLowerTransparencyEnd() {
        return this.LowerTransparencyEnd;
    }

    public void setLowerTransparencyEnd(float f) {
        this.LowerTransparencyEnd = f;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        this.Scale = f;
    }

    public boolean isFaceCamera() {
        return this.FaceCamera;
    }

    public void setFaceCamera(boolean bl) {
        this.FaceCamera = bl;
    }

    public float getMaxTracerPointLifeTime() {
        return this.MaxTracerPointLifeTime;
    }

    public void setMaxTracerPointLifeTime(float f) {
        this.MaxTracerPointLifeTime = f;
    }

    public float getMinDistanceBetweenTracePoints() {
        return this.MinDistanceBetweenTracePoints;
    }

    public void setMinDistanceBetweenTracePoints(float f) {
        this.MinDistanceBetweenTracePoints = f;
    }
}

