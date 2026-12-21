// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class jnv
extends esw
implements lct {
    private boolean vJ = true;
    private SFVector3 GS = new SFVector3();
    private SFVector3 Direction = new SFVector3();
    private SFVector3 Rotation = new SFVector3();
    private SFVector3 bW = new SFVector3();
    private SFVector3 jLw = new SFVector3();
    private float lB = 1000.0f;
    private SFGUID[] jLx = new SFGUID[1];
    private int jLy = 10;
    private float jLz = 4.4f;
    private Integer[] jLA = new Integer[1];
    private float jLB = 0.0f;
    private boolean jLC = false;
    private boolean jLD = true;
    private SFColorRGBA jLE = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA jLF = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
    private float jLG = 8.0f;
    private float jLH = 1.0f;

    public void b(SFVector3 sFVector3, SFVector3 sFVector32, float f2) {
        this.GS = sFVector3;
        this.Direction = sFVector32;
        this.lB = f2;
        this.jLw = this.GS;
        this.bW.setX(this.GS.getX() + this.lB * this.Direction.getX());
        this.bW.setY(this.GS.getY() + this.lB * this.Direction.getY());
        this.bW.setZ(this.GS.getZ() + this.lB * this.Direction.getZ());
        dkh.c(0, this.getClass().getName(), "Origin:" + this.GS + ", Direction:" + this.Direction);
        this.Active = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    public void iM(float f2) {
    }

    private SFVector3[] w(float f2, float f3, float f4) {
        SFVector3[] sFVector3Array = new SFVector3[this.jLy];
        sFVector3Array[0] = new SFVector3(this.jLw);
        SFVector3 sFVector3 = new SFVector3();
        float f5 = this.lB / ((float)this.jLy - 1.0f);
        dkh.c(0, this.getClass().getName(), "Factor is:" + f5);
        for (int i2 = 1; i2 < this.jLy; ++i2) {
            sFVector3.x = this.jLw.x + (float)i2 * f5 * this.Direction.x + (float)(Math.random() * (double)f2);
            sFVector3.y = this.jLw.y + (float)i2 * f5 * this.Direction.y + (float)(Math.random() * (double)f3);
            sFVector3.z = this.jLw.z + (float)i2 * f5 * this.Direction.z + (float)(Math.random() * (double)f4);
            sFVector3Array[i2] = new SFVector3(sFVector3.x, sFVector3.y, sFVector3.z);
        }
        return sFVector3Array;
    }
}

