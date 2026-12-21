// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic.camera;

import spenefett.input.gamelogic.camera.SFCameraOrbitController$Mode;
import spenefett.util.SFVector3;

public class SFCameraOrbitController {
    public static final float ckxb = 0.5f;
    public static final float ckxc = 500.0f;
    private final rbt ckxd;
    private SFCameraOrbitController$Mode ckxe = SFCameraOrbitController$Mode.NONE;
    private float avg = 0.0f;
    private float ckxf = 15.0f;
    private float ckxg = 8.0f;
    private float ckxh = 2.0f;
    private float Radius = 8.0f;
    private float zoc = 2.0f;
    private float ckxi = 6.0f;
    private float avy = 6.0f;
    private final SFVector3 ckxj = new SFVector3();

    public SFCameraOrbitController(rbt rbt2) {
        this.ckxd = rbt2;
    }

    public SFCameraOrbitController$Mode wcx() {
        return this.ckxe;
    }

    public void aaa(float f, float f2, float f3, SFVector3 sFVector3, SFVector3 sFVector32) {
        this.ckxe = SFCameraOrbitController$Mode.ORBIT;
        this.abl(f, f2, f3);
        this.Radius = this.ckxg;
        this.zoc = this.ckxh;
        float f4 = sFVector3.x - sFVector32.x;
        float f5 = sFVector3.z - sFVector32.z;
        this.avg = f4 * f4 + f5 * f5 > 1.0E-6f ? (float)Math.atan2(f5, f4) : 0.0f;
    }

    public void abl(float f, float f2, float f3) {
        this.ckxg = SFCameraOrbitController.bet(f);
        this.ckxh = Float.isNaN(f2) ? 0.0f : f2;
        this.ckxf = Float.isNaN(f3) ? 0.0f : f3;
    }

    public void aab(float f, float f2, SFVector3 sFVector3) {
        this.ckxe = SFCameraOrbitController$Mode.FOLLOW;
        this.ace(f, f2);
        this.avy = this.ckxi;
        this.zoc = this.ckxh;
        this.ckxj.set(sFVector3);
    }

    public void ace(float f, float f2) {
        this.ckxi = SFCameraOrbitController.bet(f);
        this.ckxh = Float.isNaN(f2) ? 0.0f : f2;
    }

    public void stop() {
        this.ckxe = SFCameraOrbitController$Mode.NONE;
    }

    public boolean aaa(SFVector3 sFVector3, float f, float f2, SFVector3 sFVector32, nir nir2) {
        SFVector3 sFVector33;
        if (this.ckxe == SFCameraOrbitController$Mode.NONE || sFVector3 == null) {
            return false;
        }
        if (Float.isNaN(f2) || f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 0.1f) {
            f2 = 0.1f;
        }
        float f3 = rbu.ach(f2, this.ckxd.ckzn);
        this.zoc += (this.ckxh - this.zoc) * f3;
        if (this.ckxe == SFCameraOrbitController$Mode.ORBIT) {
            this.Radius += (this.ckxg - this.Radius) * f3;
            this.avg += (float)Math.toRadians(this.ckxf) * f2;
            sFVector32.set(sFVector3.x + this.Radius * (float)Math.cos(this.avg), sFVector3.y + this.zoc, sFVector3.z + this.Radius * (float)Math.sin(this.avg));
        } else {
            this.avy += (this.ckxi - this.avy) * f3;
            sFVector33 = SFCameraOrbitController.bes(f);
            SFVector3 sFVector34 = new SFVector3(sFVector3.x - sFVector33.x * this.avy, sFVector3.y + this.zoc, sFVector3.z - sFVector33.z * this.avy);
            float f4 = rbu.ach(f2, this.ckxd.ckzl);
            this.ckxj.x += (sFVector34.x - this.ckxj.x) * f4;
            this.ckxj.y += (sFVector34.y - this.ckxj.y) * f4;
            this.ckxj.z += (sFVector34.z - this.ckxj.z) * f4;
            sFVector32.set(this.ckxj);
        }
        sFVector33 = new SFVector3(sFVector3.x, sFVector3.y + this.zoc * 0.5f, sFVector3.z);
        nir2.acm(SFCameraOrbitController.aay(sFVector32, sFVector33));
        return true;
    }

    public static nir aay(SFVector3 sFVector3, SFVector3 sFVector32) {
        float f = sFVector32.x - sFVector3.x;
        float f2 = sFVector32.y - sFVector3.y;
        float f3 = sFVector32.z - sFVector3.z;
        float f4 = (float)Math.sqrt(f * f + f3 * f3);
        if (f4 < 1.0E-6f && Math.abs(f2) < 1.0E-6f) {
            return new nir(new SFVector3(0.0f, 0.0f, 0.0f));
        }
        float f5 = f4 > 1.0E-6f ? (float)Math.atan2(f, f3) : 0.0f;
        float f6 = -((float)Math.atan2(f2, f4));
        return new nir(new SFVector3(f6, f5, 0.0f));
    }

    public static float amh(SFVector3 sFVector3) {
        return (float)Math.atan2(sFVector3.x, sFVector3.z);
    }

    static SFVector3 bes(float f) {
        return new SFVector3((float)Math.sin(f), 0.0f, (float)Math.cos(f));
    }

    private static float bet(float f) {
        if (Float.isNaN(f) || f < 0.5f) {
            return 0.5f;
        }
        if (f > 500.0f) {
            return 500.0f;
        }
        return f;
    }
}

