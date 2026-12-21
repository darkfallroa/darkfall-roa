// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aef
extends cgf
implements cgj {
    private boolean aih = true;
    private SFVector3 avv = new SFVector3();
    private SFVector3 Direction = new SFVector3();
    private SFVector3 Rotation = new SFVector3();
    private SFVector3 avw = new SFVector3();
    private SFVector3 avx = new SFVector3();
    private float avy = 1000.0f;
    private SFGUID[] avz = new SFGUID[1];
    private int awa = 10;
    private float awb = 4.4f;
    private Integer[] awc = new Integer[1];
    private float awd = 0.0f;
    private boolean awe = false;
    private boolean awf = true;
    private SFColorRGBA awg = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA awh = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
    private float awi = 8.0f;
    private float awj = 1.0f;

    public void aaa(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        this.avv = sFVector3;
        this.Direction = sFVector32;
        this.avy = f;
        this.avx = this.avv;
        this.avw.setX(this.avv.getX() + this.avy * this.Direction.getX());
        this.avw.setY(this.avv.getY() + this.avy * this.Direction.getY());
        this.avw.setZ(this.avv.getZ() + this.avy * this.Direction.getZ());
        nhv.aav(0, this.getClass().getName(), "Origin:" + String.valueOf(this.avv) + ", Direction:" + String.valueOf(this.Direction));
        this.Active = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    public void aad(float f) {
    }

    private SFVector3[] aaa(float f, float f2, float f3) {
        SFVector3[] sFVector3Array = new SFVector3[this.awa];
        sFVector3Array[0] = new SFVector3(this.avx);
        SFVector3 sFVector3 = new SFVector3();
        float f4 = this.avy / ((float)this.awa - 1.0f);
        nhv.aav(0, this.getClass().getName(), "Factor is:" + f4);
        for (int i = 1; i < this.awa; ++i) {
            sFVector3.x = this.avx.x + (float)i * f4 * this.Direction.x + (float)(Math.random() * (double)f);
            sFVector3.y = this.avx.y + (float)i * f4 * this.Direction.y + (float)(Math.random() * (double)f2);
            sFVector3.z = this.avx.z + (float)i * f4 * this.Direction.z + (float)(Math.random() * (double)f3);
            sFVector3Array[i] = new SFVector3(sFVector3.x, sFVector3.y, sFVector3.z);
        }
        return sFVector3Array;
    }
}

