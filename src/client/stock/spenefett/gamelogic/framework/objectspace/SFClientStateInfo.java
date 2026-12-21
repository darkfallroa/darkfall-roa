// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.objectspace;

import java.util.Set;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo$LocationTypes;
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFClientStateInfo {
    public static final int aaeg = 0;
    public static final int aaeh = 1;
    public static final int aaei = 2;
    public static final int aaej = 3;
    public static final int aaek = 4;
    public static int mod = 0;
    public static SFClientStateInfo$LocationTypes moe = SFClientStateInfo$LocationTypes.CHARACTER_CREATOR;
    private static final SFClientStateInfo aael = new SFClientStateInfo();
    private final Set cjpj = ner.rzl();
    private nir aaem = null;
    private float[] aaen = null;
    private float[] aaeo = null;
    private boolean aaep = false;
    private SFCameraManager$CameraControllerTypes clux = null;
    private ndk cluy = null;
    private boolean aaeq = false;
    private boolean aaer = false;
    private boolean aaes = false;
    private boolean aaet = false;
    private SFVector3 aaeu = null;
    private SFVector3 aaev = null;
    private SFVector3 aaew = null;
    private SFVector3 clqs = null;
    private boolean comp = false;
    private String duf = null;
    private String dqb = null;
    private String fjk = null;
    private int drp = 0;
    private int[] vqr = new int[0];
    private SFVector3 aaex = null;
    private nir aaey = null;
    private float aaez = 10.0f;
    private SFGUID dhy = null;
    private SFGUID rks = null;
    private int dhz = 0;
    private String cqmy = "";

    private SFClientStateInfo() {
    }

    public SFCameraManager$CameraControllerTypes wid() {
        return this.clux;
    }

    public void aam(ndk ndk2) {
        this.cluy = ndk2;
    }

    public void aac(SFCameraManager$CameraControllerTypes sFCameraManager$CameraControllerTypes) {
        if (this.clux == sFCameraManager$CameraControllerTypes) {
            return;
        }
        this.clux = sFCameraManager$CameraControllerTypes;
        if (this.cluy != null) {
            this.cluy.observeEvent();
        }
    }

    public static SFClientStateInfo kaj() {
        return aael;
    }

    public String xqx() {
        return this.cqmy;
    }

    public boolean xqy() {
        return this.cqmy.length() > 0;
    }

    public void cns(String string) {
        this.cqmy = string == null ? "" : string.trim().toLowerCase();
    }

    public boolean kak() {
        return this.aaep;
    }

    public void aun(boolean bl) {
        this.aaep = bl;
    }

    public float[] kal() {
        return this.aaen;
    }

    public void aae(float[] fArray) {
        this.aaen = fArray;
    }

    public float[] kam() {
        return this.aaeo;
    }

    public void aaf(float[] fArray) {
        this.aaeo = fArray;
    }

    public void abs(nir nir2) {
        this.aaem = nir2;
    }

    public nir kan() {
        return this.aaem;
    }

    public boolean kao() {
        return this.aaeq;
    }

    public void auo(boolean bl) {
        this.aaeq = bl;
    }

    public SFVector3 kap() {
        return this.aaev;
    }

    public void ags(SFVector3 sFVector3) {
        this.aaev = sFVector3;
    }

    public SFVector3 kaq() {
        return this.aaew;
    }

    public void agt(SFVector3 sFVector3) {
        this.aaew = sFVector3;
    }

    public SFVector3 whh() {
        if (this.comp) {
            return this.aaev;
        }
        if (this.clqs == null) {
            return this.aaev;
        }
        return this.clqs;
    }

    public boolean xfg() {
        return this.comp;
    }

    public void bxj(boolean bl) {
        this.comp = bl;
    }

    public void amm(SFVector3 sFVector3) {
        this.clqs = sFVector3;
    }

    public SFVector3 kar() {
        return this.aaeu;
    }

    public void agu(SFVector3 sFVector3) {
        this.aaeu = sFVector3;
    }

    public String azv() {
        return this.duf;
    }

    public void asr(String string) {
        this.duf = string;
    }

    public String awb() {
        return this.dqb;
    }

    public void akn(String string) {
        this.dqb = string;
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public int axs() {
        return this.drp;
    }

    public void aab(String[] stringArray, String[] stringArray2) {
        this.cjpj.clear();
        if (stringArray == null || stringArray2 == null) {
            return;
        }
        int n = Math.min(stringArray.length, stringArray2.length);
        for (int i = 0; i < n; ++i) {
            if (stringArray[i] == null || stringArray2[i] == null) continue;
            this.cjpj.add(SFClientStateInfo.aei(stringArray[i], stringArray2[i]));
        }
    }

    public boolean aeh(String string, String string2) {
        if (string == null || string2 == null) {
            return false;
        }
        if (this.cjpj.isEmpty()) {
            return false;
        }
        return this.cjpj.contains(SFClientStateInfo.aei(string, string2));
    }

    private static String aei(String string, String string2) {
        return (string.trim() + " " + string2.trim()).trim().toLowerCase();
    }

    public void agj(int n) {
        this.drp = n;
    }

    public void abj(int[] nArray) {
        this.vqr = nArray != null ? nArray : new int[]{};
    }

    public int[] kas() {
        return this.vqr;
    }

    public boolean agt(int n) {
        int n2 = this.vqr.length;
        for (int i = 0; i < n2; ++i) {
            if (this.vqr[i] != n) continue;
            return true;
        }
        return false;
    }

    public nir kat() {
        return this.aaey;
    }

    public void abt(nir nir2) {
        this.aaey = nir2;
    }

    public float kau() {
        return this.aaez;
    }

    public void arh(float f) {
        this.aaez = f;
    }

    public SFVector3 kav() {
        return this.aaex;
    }

    public void agv(SFVector3 sFVector3) {
        this.aaex = sFVector3;
    }

    public SFGUID hdp() {
        return this.dhy;
    }

    public void bed(SFGUID sFGUID) {
        this.dhy = sFGUID;
    }

    public SFGUID hdn() {
        return this.rks;
    }

    public void bee(SFGUID sFGUID) {
        this.rks = sFGUID;
    }

    public boolean kaw() {
        return this.aaer;
    }

    public void aup(boolean bl) {
        this.aaer = bl;
    }

    public boolean kax() {
        return this.aaes;
    }

    public void auq(boolean bl) {
        this.aaes = bl;
    }

    public boolean kay() {
        return this.aaet;
    }

    public void aur(boolean bl) {
        this.aaet = bl;
    }

    public int hdv() {
        return this.dhz;
    }

    public void cfq(int n) {
        this.dhz = n;
    }
}

