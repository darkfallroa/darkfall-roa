// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public final class rmn {
    private static final float coeq = 0.001f;
    private final rmp coer;
    private final SFGUID coes;
    private final String coet;
    private final SFGUID[] ahye;
    private final SFVector3[] akfm;
    private final SFVector3[][] coeu;
    private final float[] coev;
    private final SFColorRGBA[] coew;
    private final boolean[] coex;

    public static rmp aaf(ekm ekm2) {
        return new rmo(ekm2);
    }

    public rmn(rmp rmp2, SFGUID sFGUID, int n, String string) {
        this.coer = rmp2;
        this.coes = sFGUID;
        this.coet = string;
        this.ahye = new SFGUID[n];
        this.akfm = new SFVector3[n];
        this.coeu = new SFVector3[n][];
        this.coev = new float[n];
        this.coew = new SFColorRGBA[n];
        this.coex = new boolean[n];
    }

    public void aaa(int n, SFVector3[] sFVector3Array, float f, SFColorRGBA sFColorRGBA, boolean bl) {
        if (n < 0 || n >= this.ahye.length) {
            return;
        }
        if (!bl) {
            if (this.ahye[n] == null || this.coex[n]) {
                return;
            }
            this.coex[n] = true;
            this.coew[n] = new SFColorRGBA(this.coew[n].r, this.coew[n].g, this.coew[n].b, 0.0f);
            this.anv(n, 16);
            return;
        }
        if (this.ahye[n] == null) {
            SFGUID sFGUID = this.coer.xcl();
            if (sFGUID == null) {
                return;
            }
            this.ahye[n] = sFGUID;
            this.akfm[n] = new SFVector3(sFVector3Array[0]);
            this.coeu[n] = rmn.aap(sFVector3Array);
            this.coev[n] = f;
            this.coew[n] = new SFColorRGBA(sFColorRGBA);
            this.coex[n] = false;
            this.anv(n, 1);
            return;
        }
        if (!this.coex[n] && f == this.coev[n] && rmn.aac(sFColorRGBA, this.coew[n]) && rmn.aaa(sFVector3Array, this.coeu[n])) {
            return;
        }
        this.coeu[n] = rmn.aap(sFVector3Array);
        this.coev[n] = f;
        this.coew[n] = new SFColorRGBA(sFColorRGBA);
        this.coex[n] = false;
        this.anv(n, 26);
    }

    public void xcj() {
        for (int i = 0; i < this.ahye.length; ++i) {
            if (this.ahye[i] == null) continue;
            SFGUID sFGUID = this.ahye[i];
            this.anv(i, 256);
            this.ahye[i] = null;
            this.coeu[i] = null;
            this.coew[i] = null;
            this.coer.bmz(sFGUID);
        }
    }

    public int xck() {
        int n = 0;
        for (SFGUID sFGUID : this.ahye) {
            if (sFGUID == null) continue;
            ++n;
        }
        return n;
    }

    private void anv(int n, int n2) {
        mfr mfr2 = this.coer.fai(1031);
        if (!(mfr2 instanceof miw)) {
            return;
        }
        miw miw2 = (miw)mfr2;
        miw2.avf(false);
        miw2.bjk(false);
        miw2.ayg(false);
        miw2.blu(this.coes);
        miw2.ahm(this.ahye[n]);
        miw2.setPosition(new SFVector3(this.akfm[n]));
        miw2.setRotation(new nir());
        miw2.setTransformPoints(true);
        SFVector3[] sFVector3Array = new SFVector3[this.coeu[n].length];
        for (int i = 0; i < sFVector3Array.length; ++i) {
            sFVector3Array[i] = new SFVector3(this.coeu[n][i].x - this.akfm[n].x, this.coeu[n][i].y - this.akfm[n].y, this.coeu[n][i].z - this.akfm[n].z);
        }
        miw2.aak(sFVector3Array);
        miw2.setLineWidth(this.coev[n]);
        miw2.setConstantSize(true);
        miw2.setGlobalColor(new SFColorRGBA(this.coew[n]));
        miw2.setTextureName(this.coet);
        miw2.setHasTexture(true);
        miw2.setUVScale(new SFVector2(1.0f, 1.0f));
        miw2.setAmbientColor(new nmh(0.0f, 0.0f, 0.0f, 0.0f));
        miw2.dqi(n2);
        this.coer.aag(miw2);
    }

    private static SFVector3[] aap(SFVector3[] sFVector3Array) {
        SFVector3[] sFVector3Array2 = new SFVector3[sFVector3Array.length];
        for (int i = 0; i < sFVector3Array.length; ++i) {
            sFVector3Array2[i] = new SFVector3(sFVector3Array[i]);
        }
        return sFVector3Array2;
    }

    private static boolean aaa(SFVector3[] sFVector3Array, SFVector3[] sFVector3Array2) {
        if (sFVector3Array.length != sFVector3Array2.length) {
            return false;
        }
        for (int i = 0; i < sFVector3Array.length; ++i) {
            if (!(Math.abs(sFVector3Array[i].x - sFVector3Array2[i].x) > 0.001f) && !(Math.abs(sFVector3Array[i].y - sFVector3Array2[i].y) > 0.001f) && !(Math.abs(sFVector3Array[i].z - sFVector3Array2[i].z) > 0.001f)) continue;
            return false;
        }
        return true;
    }

    private static boolean aac(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        return sFColorRGBA.r == sFColorRGBA2.r && sFColorRGBA.g == sFColorRGBA2.g && sFColorRGBA.b == sFColorRGBA2.b && sFColorRGBA.a == sFColorRGBA2.a;
    }
}

