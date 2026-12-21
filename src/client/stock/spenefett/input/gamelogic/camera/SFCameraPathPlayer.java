// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic.camera;

import spenefett.input.gamelogic.camera.SFCameraKeyframePath;
import spenefett.input.gamelogic.camera.SFCameraPathPlayer$State;
import spenefett.util.SFVector3;

public class SFCameraPathPlayer {
    private final SFCameraKeyframePath ckxp;
    private SFCameraPathPlayer$State ckxq = SFCameraPathPlayer$State.STOPPED;
    private float ckxr = 0.0f;

    public SFCameraPathPlayer(SFCameraKeyframePath sFCameraKeyframePath) {
        this.ckxp = sFCameraKeyframePath;
    }

    public boolean wda() {
        if (this.ckxp.size() == 0) {
            return false;
        }
        if (this.ckxq == SFCameraPathPlayer$State.STOPPED) {
            this.ckxr = 0.0f;
        }
        this.ckxq = SFCameraPathPlayer$State.PLAYING;
        return true;
    }

    public void wdb() {
        if (this.ckxq == SFCameraPathPlayer$State.PLAYING) {
            this.ckxq = SFCameraPathPlayer$State.PAUSED;
        }
    }

    public void stop() {
        this.ckxq = SFCameraPathPlayer$State.STOPPED;
        this.ckxr = 0.0f;
    }

    public SFCameraPathPlayer$State wdc() {
        return this.ckxq;
    }

    public float wdd() {
        return this.ckxr;
    }

    public boolean aab(float f, SFVector3 sFVector3, nir nir2, float[] fArray) {
        if (this.ckxq == SFCameraPathPlayer$State.STOPPED) {
            return false;
        }
        if (Float.isNaN(f) || f < 0.0f) {
            f = 0.0f;
        }
        float f2 = this.ckxp.wcv();
        if (this.ckxq == SFCameraPathPlayer$State.PLAYING) {
            this.ckxr += f;
            if (this.ckxr >= f2) {
                if (this.ckxp.lhl() && f2 > 0.0f) {
                    this.ckxr %= f2;
                } else {
                    this.ckxr = f2;
                    boolean bl = this.ckxp.aaa(this.ckxr, sFVector3, nir2, fArray);
                    this.ckxq = SFCameraPathPlayer$State.STOPPED;
                    this.ckxr = 0.0f;
                    return bl;
                }
            }
        }
        return this.ckxp.aaa(this.ckxr, sFVector3, nir2, fArray);
    }
}

