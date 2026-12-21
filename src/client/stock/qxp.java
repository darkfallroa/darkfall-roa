// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public final class qxp {
    public static final float ciel = 60.0f;
    public static final float ciem = 45.0f;
    public static final float cien = -8.0f;
    public static final float cieo = 25.0f;
    public static final int cyjc = 2;
    public static final double cyjd = 0.2;

    private qxp() {
    }

    public static nip aaa(nip nip2, nip nip3) {
        SFVector3 sFVector3 = new SFVector3((float)(nip2.btme - nip3.btme) / 65536.0f, (float)(nip2.btmf - nip3.btmf) / 65536.0f, (float)(nip2.btmg - nip3.btmg) / 65536.0f);
        nir nir2 = nip3.shj();
        nir2.sho();
        SFVector3 sFVector32 = nir2.akc(sFVector3);
        nir nir3 = nip2.shj();
        nir3.aco(nir2);
        return new nip(nip2.btmc, sFVector32, nir3, nip2.btmd);
    }

    public static nip aab(nip nip2, nip nip3) {
        nir nir2 = nip3.shj();
        SFVector3 sFVector3 = nir2.akc(nip2.shh());
        int n = nip3.btme + (int)(65536.0f * sFVector3.x);
        int n2 = nip3.btmf + (int)(65536.0f * sFVector3.y);
        int n3 = nip3.btmg + (int)(65536.0f * sFVector3.z);
        nir nir3 = nip2.shj();
        nir3.aco(nir2);
        return new nip(nip2.btmc, n, n2, n3, nir3.x, nir3.y, nir3.z, nir3.btms, nip2.btmd);
    }

    public static boolean aap(nip nip2) {
        SFVector3 sFVector3 = nip2.shh();
        return sFVector3.x * sFVector3.x + sFVector3.y * sFVector3.y + sFVector3.z * sFVector3.z <= 3600.0f;
    }

    public static boolean aaq(nip nip2) {
        SFVector3 sFVector3 = nip2.shh();
        if (sFVector3.y < -8.0f || sFVector3.y > 25.0f) {
            return false;
        }
        return sFVector3.x * sFVector3.x + sFVector3.z * sFVector3.z <= 2025.0f;
    }

    public static boolean asc(int n, int n2) {
        return (long)n - (long)n2 <= 2L;
    }

    public static boolean aos(double d) {
        return d >= 0.2;
    }

    public static int asd(int n, int n2) {
        return Math.max(n, n2) + 2;
    }
}

