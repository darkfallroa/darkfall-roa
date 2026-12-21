// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dlq {
    public static final SFVector3 xlq = new SFVector3(0.0f, 0.0f, 1.0f);
    public static final SFVector3 xlr = new SFVector3(0.0f, 0.0f, -1.0f);
    public static final int xls = 1;
    public static final int xlt = 2;
    public static final int xlu = 3;
    public static final int xlv = 4;
    public static final int xlw = 5;
    private static boolean xlx = false;
    public static float xly = 0.1f;
    public static float xlz = 0.0f;
    public static float xma = 0.43f;
    public static float xmb = 0.39f;
    public static float xmc = 0.0f;
    public static float xmd = -0.1f;
    public static float xme = 0.715f;
    public static float xmf = 0.58f;
    public static float xmg = 0.22f;
    public static float xmh = 0.22f;
    public static float xmi = 0.0f;
    public static float xmj = -0.1f;
    private static final float xmk = 1.5f;
    private static final boolean xml = false;

    private dlq() {
    }

    private static void ixv() {
        int n;
        if (xlx) {
            return;
        }
        ArrayList<nhz> arrayList = new ArrayList<nhz>();
        arrayList.add(new nhz(SFResourceConstants.uew, Float.valueOf(dlq.cbg(SFResourceConstants.uew))));
        arrayList.add(new nhz(SFResourceConstants.uev, Float.valueOf(dlq.cbg(SFResourceConstants.uev))));
        arrayList.add(new nhz(SFResourceConstants.ufc, Float.valueOf(dlq.cbg(SFResourceConstants.ufc))));
        arrayList.add(new nhz(SFResourceConstants.ufb, Float.valueOf(dlq.cbg(SFResourceConstants.ufb))));
        arrayList.add(new nhz(SFResourceConstants.ueu, Float.valueOf(dlq.cbg(SFResourceConstants.ueu))));
        arrayList.add(new nhz(SFResourceConstants.uet, Float.valueOf(dlq.cbg(SFResourceConstants.uet))));
        arrayList.add(new nhz(SFResourceConstants.uey, Float.valueOf(dlq.cbg(SFResourceConstants.uey))));
        arrayList.add(new nhz(SFResourceConstants.uex, Float.valueOf(dlq.cbg(SFResourceConstants.uex))));
        arrayList.add(new nhz(SFResourceConstants.ufa, Float.valueOf(dlq.cbg(SFResourceConstants.ufa))));
        arrayList.add(new nhz(SFResourceConstants.uez, Float.valueOf(dlq.cbg(SFResourceConstants.uez))));
        arrayList.add(new nhz(SFResourceConstants.ues, Float.valueOf(dlq.cbg(SFResourceConstants.ues))));
        arrayList.add(new nhz(SFResourceConstants.uer, Float.valueOf(dlq.cbg(SFResourceConstants.uer))));
        float f = ((Float)((nhz)arrayList.get(0)).shb()).floatValue();
        for (n = 0; n < arrayList.size(); ++n) {
            if (!(((Float)((nhz)arrayList.get(n)).shb()).floatValue() < f)) continue;
            f = ((Float)((nhz)arrayList.get(n)).shb()).floatValue();
        }
        for (n = 0; n < arrayList.size(); ++n) {
            dlq.aah(f, ((Float)((nhz)arrayList.get(n)).shb()).floatValue(), (Integer)((nhz)arrayList.get(n)).getFirst());
        }
        xlx = true;
    }

    private static void aah(float f, float f2, int n) {
        float f3 = f2 - f;
        assert (f3 >= 0.0f);
        f3 *= f3;
        f3 = nhd.aax(f3, 0.0f, Float.MAX_VALUE);
        if (n == SFResourceConstants.uew) {
            xly = f3;
        }
        if (n == SFResourceConstants.uev) {
            xlz = f3;
        }
        if (n == SFResourceConstants.ufc) {
            xma = f3;
        }
        if (n == SFResourceConstants.ufb) {
            xmb = f3;
        }
        if (n == SFResourceConstants.ueu) {
            xmc = f3;
        }
        if (n == SFResourceConstants.uet) {
            xmd = f3;
        }
        if (n == SFResourceConstants.uey) {
            xme = f3;
        }
        if (n == SFResourceConstants.uex) {
            xmf = f3;
        }
        if (n == SFResourceConstants.ufa) {
            xmg = f3;
        }
        if (n == SFResourceConstants.uez) {
            xmh = f3;
        }
        if (n == SFResourceConstants.ues) {
            xmi = -0.5f;
        }
        if (n == SFResourceConstants.uer) {
            xmj = -0.5f;
        }
    }

    public static float abc(int n, float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        float f2 = f * f;
        if (n == SFResourceConstants.uew) {
            return (float)Math.sqrt(f2 + xly) - f;
        }
        if (n == SFResourceConstants.uev) {
            return (float)Math.sqrt(f2 + xlz) - f;
        }
        if (n == SFResourceConstants.ufc) {
            return (float)Math.sqrt(f2 + xma) - f;
        }
        if (n == SFResourceConstants.ufb) {
            return (float)Math.sqrt(f2 + xmb) - f;
        }
        if (n == SFResourceConstants.ueu) {
            return (float)Math.sqrt(f2 + xmc) - f;
        }
        if (n == SFResourceConstants.uet) {
            return (float)Math.sqrt(f2 + xmd) - f;
        }
        if (n == SFResourceConstants.uey) {
            return (float)Math.sqrt(f2 + xme) - f;
        }
        if (n == SFResourceConstants.uex) {
            return (float)Math.sqrt(f2 + xmf) - f;
        }
        if (n == SFResourceConstants.ufa) {
            return (float)Math.sqrt(f2 + xmg) - f;
        }
        if (n == SFResourceConstants.uez) {
            return (float)Math.sqrt(f2 + xmh) - f;
        }
        if (n == SFResourceConstants.ues) {
            return (float)Math.sqrt(f2 + xmi) - f;
        }
        if (n == SFResourceConstants.uer) {
            return (float)Math.sqrt(f2 + xmj) - f;
        }
        return 0.0f;
    }

    private static float cbg(int n) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
        if (njb2 == null) {
            assert (false);
            return 1.5f;
        }
        Map map2 = afl.acb("animations/" + njb2.kfe());
        if (map2 == null) {
            assert (false);
            return 1.5f;
        }
        afk afk2 = (afk)map2.get("AttachPoint Character Eye Center");
        if (afk2 == null) {
            assert (false);
            return 1.5f;
        }
        float f = afk2.amy().y;
        return f;
    }

    public static boolean afc(int n, int n2) {
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucn) && SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ucn);
    }
}

