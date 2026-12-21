// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public final class qwx {
    public static final int cnli = 15;

    private qwx() {
    }

    public static float aaa(int n, float f, float f2, afx afx2, afx afx3, afx afx4, aft[] aftArray, afu afu2) {
        float f3;
        qwv qwv2 = SFGamelogicInfo.vva();
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f >= f2) {
            return 0.0f;
        }
        float f4 = (f2 - f) / qwx.aae(afu2, f2);
        int n2 = qwx.aaa(n, afx2);
        float f5 = qwx.aab(n, afx3);
        float f6 = qwx.abv(n2, f5) * qwv2.beh(f5) * qwv2.epi(n2);
        float f7 = qwx.aaf(afx4) + qwx.aaa(aftArray);
        float f8 = f6 * f4 * qwv2.vun() + f7 * f4;
        if (f8 < (f3 = qwv2.vuo())) {
            f8 = f3;
        }
        return (float)Math.ceil(f8);
    }

    public static float aae(afu afu2, float f) {
        if (afu2 == null) {
            return f;
        }
        float f2 = afu2.aom();
        return f2 > f ? f2 : f;
    }

    public static int aaa(int n, afx afx2) {
        if (afx2 == null) {
            return n;
        }
        int n2 = afx2.aop();
        if (!(SFGamelogicInfo.sby().dxj(n2) instanceof njb)) {
            return n;
        }
        return n2;
    }

    public static float abv(int n, float f) {
        float f2 = qwx.epj(n);
        if (f >= SFResourceConstants.bsk(n)) {
            return f2;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.dxj(sFListItemTree.dxi(n));
        if (ngx2 == null) {
            return f2;
        }
        List list = sFListItemTree.aaa(ngx2, false);
        float f3 = -1.0f;
        float f4 = 0.0f;
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            int n3 = ((ngx)list.get(i)).getType();
            float f5 = SFResourceConstants.bsk(n3);
            float f6 = qwx.epj(n3);
            if (f5 > f || f6 <= 0.0f || !(f5 > f3) && (f5 != f3 || !(f6 > f4))) continue;
            f3 = f5;
            f4 = f6;
        }
        return f4 > 0.0f ? f4 : f2;
    }

    public static float aab(int n, afx afx2) {
        if (afx2 != null) {
            return afx2.aop();
        }
        return SFResourceConstants.bsk(n);
    }

    public static float aaf(afx afx2) {
        if (afx2 == null) {
            return 0.0f;
        }
        float f = (float)afx2.aop() / 3.0f;
        return 15.0f * SFGamelogicInfo.vva().bfk(f);
    }

    public static float aaa(aft[] aftArray) {
        if (aftArray == null) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i = 0; i < aftArray.length; ++i) {
            if (aftArray[i] == null) continue;
            f += qwx.aah(aftArray[i]);
        }
        return f;
    }

    public static float aah(aft aft2) {
        azm azm2 = aft2.getEnchantmentInfo();
        if (azm2 == null) {
            return 0.0f;
        }
        float f = azm2.getEnchantmentMagnitude();
        if (f <= 0.0f) {
            return 0.0f;
        }
        float f2 = (aft2.aog() * 85.0f / f - 5.0f) / 18.0f;
        return 15.0f * SFGamelogicInfo.vva().bfk(f2);
    }

    public static boolean abr(int n, float f) {
        qwv qwv2 = SFGamelogicInfo.vva();
        float f2 = qwx.epk(n);
        if (f2 <= 0.0f) {
            return false;
        }
        return f <= qwv2.vuq() * f2;
    }

    public static float epj(int n) {
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        if (!(ngx2 instanceof njb)) {
            return 0.0f;
        }
        float f = ((njb)ngx2).sjg();
        if (f <= 0.0f) {
            return 0.0f;
        }
        return f;
    }

    public static float epk(int n) {
        dem dem2 = SFResourceConstants.bsp(n);
        if (dem2 == null) {
            return 0.0f;
        }
        afu afu2 = dem2.adb(1234);
        if (afu2 == null) {
            return 0.0f;
        }
        return afu2.aom();
    }
}

