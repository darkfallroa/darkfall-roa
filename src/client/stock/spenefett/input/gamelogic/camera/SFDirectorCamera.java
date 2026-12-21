// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic.camera;

import spenefett.input.gamelogic.camera.SFCameraKeyframePath;
import spenefett.input.gamelogic.camera.SFCameraOrbitController;
import spenefett.input.gamelogic.camera.SFCameraOrbitController$Mode;
import spenefett.input.gamelogic.camera.SFCameraPathPlayer;
import spenefett.input.gamelogic.camera.SFCameraPathPlayer$State;
import spenefett.input.gamelogic.camera.SFDirectorCamera$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFDirectorCamera {
    public static final float ckxt = 20.0f;
    public static final float ckxu = 120.0f;
    public static final float ckxv = 380.0f;
    public static final float ckxw = 2000.0f;
    private final rbp ckxx;
    private final rbt ckxy = new rbt();
    private final rbu ckxz = new rbu(this.ckxy);
    private final SFCameraKeyframePath ckya = new SFCameraKeyframePath();
    private final SFCameraPathPlayer ckyb = new SFCameraPathPlayer(this.ckya);
    private final SFCameraOrbitController ckyc = new SFCameraOrbitController(this.ckxy);
    private boolean Enabled = false;
    private SFDirectorCamera$Mode ckyd = SFDirectorCamera$Mode.FREE;
    private boolean ckye = false;
    private boolean ckyf = false;
    private float ckyg = 0.0f;
    private float ckyh = 0.0f;
    private float ckyi = 0.0f;
    private boolean ckyj = false;
    private boolean ckyk = false;
    private boolean ckyl = false;
    private final boolean[] ckym = new boolean[6];
    private boolean ckyn = false;
    private boolean ckyo = false;
    private float ckyp = 0.0f;
    private float ckyq = 0.0f;
    private float ckyr = 0.0f;
    private boolean ckys = false;
    private static final float ckyt = 1.0E-5f;
    private final SFVector3 ckyu = new SFVector3();
    private final nir ckyv = new nir();
    private final float[] ckyw = new float[1];

    public SFDirectorCamera(rbp rbp2) {
        this.ckxx = rbp2;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public SFDirectorCamera$Mode wdf() {
        return this.ckyd;
    }

    public rbt wdg() {
        return this.ckxy;
    }

    public SFCameraKeyframePath wdh() {
        return this.ckya;
    }

    public SFCameraPathPlayer wdi() {
        return this.ckyb;
    }

    public boolean wdj() {
        return this.ckyj;
    }

    public boolean wdk() {
        return this.ckyk;
    }

    public float wdl() {
        return this.ckyi;
    }

    public boolean wdm() {
        if (this.Enabled) {
            return true;
        }
        if (!this.ckxx.wcn()) {
            return false;
        }
        this.ckyf = this.ckxx.wcp();
        this.ckxx.bva(true);
        if (this.ckxx.wco()) {
            this.ckxx.wcl();
            this.ckye = true;
        }
        this.ckyg = this.ckxx.wcq();
        this.ckyh = this.ckxx.getCameraFarPlane();
        this.ckyi = this.ckyg;
        this.wdu();
        this.ckyd = SFDirectorCamera$Mode.FREE;
        this.Enabled = true;
        return true;
    }

    public void cqy() {
        this.bvd(true);
    }

    public void wdn() {
        this.bvd(false);
    }

    private void bvd(boolean bl) {
        if (!this.Enabled) {
            return;
        }
        this.ckyb.stop();
        this.ckyc.stop();
        this.ckxz.wdy();
        this.ckxz.wdo();
        this.ckxx.acu(new nir(new SFVector3(this.ckxz.wdz(), this.ckxz.wea(), 0.0f)));
        if (this.ckyj) {
            this.bvc(false);
        }
        if (this.ckyk) {
            this.bve(false);
        }
        this.ckxx.beq(this.ckyg);
        this.ckxx.ber(this.ckyh);
        if (this.ckye && bl) {
            this.ckxx.wcm();
        }
        this.ckye = false;
        this.ckxx.bva(this.ckyf);
        this.ckyd = SFDirectorCamera$Mode.FREE;
        this.Enabled = false;
        this.ckys = false;
    }

    public void aad(loc loc2) {
        if (!this.Enabled || loc2 == null) {
            return;
        }
        boolean bl = false;
        for (int i = 0; i < this.ckym.length; ++i) {
            this.ckym[i] = loc2.qjl[i];
            bl |= this.ckym[i];
        }
        this.ckyn = loc2.beav;
        this.ckyo = loc2.beaw;
        if (this.ckyd != SFDirectorCamera$Mode.PLAYBACK) {
            this.ckxz.acg(loc2.Rotation.x, loc2.Rotation.y);
        }
        loc2.Rotation = new SFVector3();
        if (bl && (this.ckyd == SFDirectorCamera$Mode.ORBIT || this.ckyd == SFDirectorCamera$Mode.FOLLOW)) {
            this.wdr();
        }
    }

    public void beu(float f) {
        if (!this.Enabled) {
            return;
        }
        switch (this.ckyd.ordinal()) {
            case 3: {
                if (this.ckyb.aab(f, this.ckyu, this.ckyv, this.ckyw)) {
                    this.ckxx.abg(this.ckyu, this.ckyv);
                    this.bex(this.ckyw[0]);
                }
                if (this.ckyb.wdc() != SFCameraPathPlayer$State.STOPPED) break;
                this.wdu();
                this.ckyd = SFDirectorCamera$Mode.FREE;
                break;
            }
            case 1: 
            case 2: {
                float f2;
                SFVector3 sFVector3;
                SFGUID sFGUID = this.wdv();
                SFVector3 sFVector32 = sFVector3 = sFGUID != null ? this.ckxx.bta(sFGUID) : null;
                if (sFVector3 == null) {
                    this.ckxx.cgm("director camera: target lost, back to free mode");
                    this.wdr();
                    break;
                }
                nir nir2 = this.ckxx.btb(sFGUID);
                float f3 = f2 = nir2 != null ? nir2.shq().y : 0.0f;
                if (!this.ckyc.aaa(sFVector3, f2, f, this.ckyu, this.ckyv)) break;
                this.ckxx.abg(this.ckyu, this.ckyv);
                break;
            }
            default: {
                boolean bl;
                SFVector3 sFVector3 = this.ckxz.aaa(this.ckym, this.ckyn, this.ckyo, f);
                float f4 = this.ckxz.wdz();
                float f5 = this.ckxz.wea();
                float f6 = this.ckxz.web();
                boolean bl2 = bl = !this.ckys || Math.abs(f4 - this.ckyp) > 1.0E-5f || Math.abs(f5 - this.ckyq) > 1.0E-5f || Math.abs(f6 - this.ckyr) > 1.0E-5f;
                if (bl) {
                    this.ckxx.acu(new nir(new SFVector3(f4, f5, f6)));
                    this.ckyp = f4;
                    this.ckyq = f5;
                    this.ckyr = f6;
                    this.ckys = true;
                }
                if (sFVector3.x == 0.0f && sFVector3.y == 0.0f && sFVector3.z == 0.0f) break;
                this.ckxx.amg(sFVector3);
                break;
            }
        }
    }

    public void erv(int n) {
        this.ckxz.erv(n);
    }

    public void wdo() {
        this.ckxz.wdo();
    }

    public void erw(int n) {
        this.ckxy.erw(n);
    }

    public void wdp() {
        this.ckxy.reset();
        this.ckxz.wdo();
        this.bex(this.ckyg);
        this.ckxx.ber(this.ckyh);
        if (this.ckyj) {
            this.bvc(false);
        }
        if (this.ckyk) {
            this.bve(false);
        }
    }

    public int wdq() {
        if (this.ckyd == SFDirectorCamera$Mode.PLAYBACK) {
            return -1;
        }
        this.ckya.aaa(new rbq(this.ckxx.getCameraPosition(), this.ckxx.kan(), this.ckyi, 0.0f));
        return this.ckya.size() - 1;
    }

    public boolean wda() {
        if (this.ckya.size() == 0) {
            return false;
        }
        this.ckyc.stop();
        if (!this.ckyb.wda()) {
            return false;
        }
        this.ckyd = SFDirectorCamera$Mode.PLAYBACK;
        return true;
    }

    public void wdb() {
        this.ckyb.wdb();
    }

    public void stop() {
        this.ckyb.stop();
        this.ckyc.stop();
        this.wdu();
        this.ckyd = SFDirectorCamera$Mode.FREE;
    }

    public boolean abm(float f, float f2, float f3) {
        SFVector3 sFVector3;
        SFGUID sFGUID = this.wdv();
        SFVector3 sFVector32 = sFVector3 = sFGUID != null ? this.ckxx.bta(sFGUID) : null;
        if (sFVector3 == null) {
            return false;
        }
        this.ckyb.stop();
        if (this.ckyc.wcx() == SFCameraOrbitController$Mode.ORBIT) {
            this.ckyc.abl(f, f2, f3);
        } else {
            this.ckyc.aaa(f, f2, f3, this.ckxx.getCameraPosition(), sFVector3);
        }
        this.ckyd = SFDirectorCamera$Mode.ORBIT;
        return true;
    }

    public boolean acf(float f, float f2) {
        SFGUID sFGUID = this.wdv();
        if (sFGUID == null || this.ckxx.bta(sFGUID) == null) {
            return false;
        }
        this.ckyb.stop();
        if (this.ckyc.wcx() == SFCameraOrbitController$Mode.FOLLOW) {
            this.ckyc.ace(f, f2);
        } else {
            this.ckyc.aab(f, f2, this.ckxx.getCameraPosition());
        }
        this.ckyd = SFDirectorCamera$Mode.FOLLOW;
        return true;
    }

    public void wdr() {
        this.ckyc.stop();
        this.ckyb.stop();
        this.wdu();
        this.ckyd = SFDirectorCamera$Mode.FREE;
    }

    public boolean wds() {
        this.ckyl = true;
        return this.ckxx.wcr() != null;
    }

    public boolean wdt() {
        this.ckyl = false;
        return this.ckxx.wcs() != null;
    }

    public SFVector3 fuw() {
        SFGUID sFGUID = this.wdv();
        return sFGUID != null ? this.ckxx.bta(sFGUID) : null;
    }

    public nir kan() {
        nir nir2 = this.ckxx.kan();
        return nir2 != null ? new nir(nir2) : null;
    }

    public SFVector3 getCameraPosition() {
        SFVector3 sFVector3 = this.ckxx.getCameraPosition();
        return sFVector3 != null ? new SFVector3(sFVector3) : null;
    }

    public String fiq() {
        SFGUID sFGUID = this.wdv();
        if (sFGUID == null) {
            return "none";
        }
        return this.ckyl || this.ckxx.wcs() == null ? "self" : "selected";
    }

    public void bvc(boolean bl) {
        this.ckyj = bl;
        this.ckxx.bvc(bl);
    }

    public void bve(boolean bl) {
        this.ckyk = bl;
        this.ckxx.bvb(!bl);
    }

    public float bev(float f) {
        float f2 = SFDirectorCamera.aax(f, 20.0f, 120.0f);
        this.bex(f2);
        return f2;
    }

    public float bew(float f) {
        float f2 = SFDirectorCamera.aax(f, 380.0f, 2000.0f);
        this.ckxx.ber(f2);
        return f2;
    }

    private void bex(float f) {
        if (Float.isNaN(f)) {
            return;
        }
        if (Math.abs(f - this.ckyi) < 0.001f) {
            return;
        }
        this.ckyi = f;
        this.ckxx.beq(f);
    }

    private void wdu() {
        nir nir2 = this.ckxx.kan();
        if (nir2 == null) {
            return;
        }
        SFVector3 sFVector3 = nir2.shq();
        this.ckxz.abn(sFVector3.x, sFVector3.y, sFVector3.z);
        this.ckys = false;
    }

    private SFGUID wdv() {
        SFGUID sFGUID;
        if (!this.ckyl && (sFGUID = this.ckxx.wcs()) != null) {
            return sFGUID;
        }
        return this.ckxx.wcr();
    }

    private static float aax(float f, float f2, float f3) {
        if (Float.isNaN(f) || f < f2) {
            return f2;
        }
        if (f > f3) {
            return f3;
        }
        return f;
    }
}

