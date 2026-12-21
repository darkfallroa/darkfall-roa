// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.IntToDoubleFunction;
import spenefett.gamelogic.message.SFMessageBase;

public final class DfRoa64Food {
    static boolean enabled() {
        return "roa64".equals(System.getProperty("dfhost.clientProfile"));
    }

    static float passiveRate(float f, int n) {
        if (n == 352) {
            return f * 1.25f;
        }
        if (n == 384) {
            return f * 2.5f;
        }
        if (n == 400) {
            return f * 1.875f;
        }
        return f;
    }

    public static float passiveRate(float f, beo beo2, int n) {
        if (!DfRoa64Food.enabled()) {
            return f;
        }
        int n2 = n == 352 ? 416 : (n == 384 ? 448 : (n == 400 ? 464 : 0));
        return n2 == 0 ? f : DfRoa64Food.passiveRate(beo2.aup().q(n2), n);
    }

    private static boolean foodPlayer(drx drx2) {
        return DfRoa64Food.enabled() && drx2 instanceof beo && !((beo)((Object)drx2)).KB();
    }

    public static void movementRegen(cat cat2, int n, boolean bl, drx drx2) {
        if (n == 400 && DfRoa64Food.foodPlayer(drx2) && cat2 instanceof SprintRegen) {
            cat2.dfFoodSprint(!bl);
        } else {
            cat2.l(n, bl);
        }
    }

    public static float tickRate(float f, drx drx2, lqb lqb2, boolean bl) {
        if (!DfRoa64Food.foodPlayer(drx2) || lqb2.lqW == null) {
            return f;
        }
        int n = lqb2.jNV.getType();
        if (n != 352 && n != 384 && n != 400) {
            return f;
        }
        float f2 = DfRoa64Food.recoveryGain(lqb2.lqW);
        return Float.isFinite(f2) && f2 > 0.0f ? DfRoa64Food.passiveRate(f2, n) : 0.0f;
    }

    static float recoveryGain(efr efr2) {
        if (!(efr2 instanceof bka)) {
            return efr2.OX();
        }
        bka bka2 = (bka)efr2;
        List list = bka2.Pa();
        if (list == null || list.isEmpty()) {
            return efr2.OX();
        }
        float f = 0.0f;
        float f2 = 0.0f;
        float[] fArray = new float[8];
        for (Object object : list) {
            dsr dsr2;
            if (!(object instanceof dsr) || bka2.b(dsr2 = (dsr)object)) continue;
            float f3 = dsr2.aue();
            int e = dsr2.We();
            int n = dsr2.es();
            if (!Float.isFinite(f3)) continue;
            if (f3 > 0.0f && n > 0 && n == mk.uw) {
                f = Math.max(f, f3);
                continue;
            }
            if (f3 > 0.0f && n > 0 && n == mk.uz) {
                f2 = Math.max(f2, f3);
                continue;
            }
            if (e == 1) {
                fArray[1] = fArray[1] + f3;
                continue;
            }
            if (e < 2 || e >= fArray.length) continue;
            fArray[e] = e % 2 == 0 ? Math.max(fArray[e], f3) : Math.min(fArray[e], f3);
        }
        if (f == 0.0f && f2 == 0.0f) {
            return efr2.OX();
        }
        float f4 = bka2.aBS();
        for (float f5 : fArray) {
            f4 += f5;
        }
        return Math.max(bka2.abo(), Math.min(bka2.abn(), f4) + f + f2);
    }

    public static float restingGain(efr efr2, gcu gcu2) {
        return gcu2 instanceof beo && DfRoa64Food.foodPlayer((drx)((Object)((beo)((Object)gcu2)))) ? efr2.aBS() : efr2.OX();
    }

    static boolean regeneration(int n) {
        switch (n) {
            case 354: 
            case 386: 
            case 402: 
            case 416: 
            case 448: 
            case 464: 
            case 480: 
            case 496: 
            case 512: {
                return true;
            }
        }
        return false;
    }

    public static boolean keepWhileDowned(igd igd2) {
        return igd2.bDH() || DfRoa64Food.enabled() && mk.uw > 0 && igd2 instanceof dsr && igd2.es() == mk.uw;
    }

    static boolean timed(int n) {
        switch (n) {
            case 160: 
            case 176: 
            case 192: 
            case 208: 
            case 224: 
            case 240: 
            case 1680: 
            case 1744: 
            case 1936: 
            case 2096: 
            case 2704: 
            case 3248: 
            case 3280: 
            case 3536: 
            case 4464: 
            case 4496: 
            case 4912: 
            case 5536: 
            case 6416: {
                return true;
            }
        }
        return false;
    }

    static float magnitude(int n, float f) {
        if (!Float.isFinite(f) || f < 0.0f) {
            throw new IllegalArgumentException("Invalid food magnitude");
        }
        if (n == 416 || n == 464) {
            return f / 30.0f;
        }
        if (n == 448) {
            return f / 200.0f;
        }
        return DfRoa64Food.regeneration(n) ? 0.0f : f;
    }

    public static double notificationMagnitude(fsm fsm2) {
        float f = fsm2.Magnitude;
        if (!DfRoa64Food.enabled() || mk.uw <= 0 || fsm2.EffectType != mk.uw) {
            return f;
        }
        switch (fsm2.AttributeType) {
            case 416: 
            case 464: {
                return f * 30.0f;
            }
            case 448: {
                return f * 200.0f;
            }
        }
        return f;
    }

    static List<efr> canonicalAttributes(IntToDoubleFunction intToDoubleFunction) {
        ArrayList<efr> arrayList = new ArrayList<efr>();
        for (int n : new int[]{354, 386, 402, 416, 448, 464, 480, 496, 512, 160, 176, 192, 208, 224, 240, 1680, 1744, 1936, 2096, 2704, 3248, 3280, 3536, 4464, 4496, 4912, 5536, 6416}) {
            float f = (float)intToDoubleFunction.applyAsDouble(n);
            if (!Float.isFinite(f) || f < 0.0f) {
                throw new IllegalArgumentException("Invalid canonical food magnitude");
            }
            if (f == 0.0f) continue;
            efr efr2 = new efr();
            efr2.setType(n);
            efr2.cL(f);
            arrayList.add(efr2);
        }
        return arrayList;
    }

    static dsr modifier(bqf bqf2, efr efr2, jya jya2, int n) {
        dsr dsr2 = new dsr();
        dsr2.setGUID(bqf2.MessageDelegator.DT());
        dsr2.bm((double)jya2.jUk);
        dsr2.Cb(DfRoa64Food.regeneration(efr2.getType()) ? 4 : 2);
        dsr2.kF(0);
        dsr2.jU(jya2.IW);
        dsr2.Cd(jya2.NG);
        dsr2.Ce(jya2.IY);
        dsr2.ab(n);
        dsr2.lR(jya2.hQ);
        dsr2.g(bqf2.GUID);
        dsr2.fU(efr2.getType());
        dsr2.Cc(0);
        dsr2.fe(0.0f);
        float f = DfRoa64Food.magnitude(efr2.getType(), efr2.OX());
        dsr2.fd(f);
        dsr2.ff(f);
        return dsr2;
    }

    public static boolean handle(bqf bqf2, int n2, ayz ayz2) {
        kof kof2;
        if (!DfRoa64Food.enabled()) {
            return false;
        }
        if (ayz2 == null) {
            bqf2.aAC();
            return true;
        }
        if (!(ayz2 instanceof jya)) {
            return false;
        }
        jya jya2 = (jya)ayz2;
        kof kof3 = kof2 = ayz2.TargetObjectGUID == null ? null : bqf2.MessageDelegator.br(ayz2.TargetObjectGUID);
        if (jya2.hQ <= 0 || !Float.isFinite(jya2.jUk) || jya2.jUk <= 0.0f || !(kof2 instanceof gcu) || hsj.bvG().pi(mk.uw) == null) {
            if (ayz2.Cq()) {
                bqf2.a(ayz2, false);
            }
            bqf2.aAC();
            return true;
        }
        gcu gcu2 = (gcu)kof2;
        ArrayList<dsr> arrayList = new ArrayList<dsr>();
        Collection collection = gcu2.aup().getAttributeMap().values();
        float f = lft.cg(gcu2.br(), 9856);
        if (Float.isFinite(f) && f > 0.0f) {
            jya2.jUk = f;
            collection = DfRoa64Food.canonicalAttributes(n -> lft.cg(gcu2.br(), n));
        }
        for (Object object : collection) {
            int n3;
            dsy dsy2 = (dsy)object;
            int n4 = dsy2.getType();
            if (!(dsy2 instanceof efr) || !nc.aZ(n4) || !DfRoa64Food.regeneration(n4) && !DfRoa64Food.timed(n4)) continue;
            int n5 = n3 = DfRoa64Food.regeneration(n4) ? mk.uw : hsj.bvG().getType(dsy2.getName() + " Bonus");
            if (n3 <= 0 || !Float.isFinite(((efr)dsy2).OX()) || ((efr)dsy2).OX() < 0.0f) {
                if (ayz2.Cq()) {
                    bqf2.a(ayz2, false);
                }
                bqf2.aAC();
                return true;
            }
            arrayList.add(DfRoa64Food.modifier(bqf2, (efr)dsy2, jya2, n3));
        }
        fwk fwk2 = (fwk)bqf2.MessageDelegator.a(5378, bqf2.GUID, ayz2.SourceObjectGUID);
        fwk2.EffectType = mk.uw;
        bqf2.MessageDelegator.d((SFMessageBase)fwk2);
        for (dsr dsr2 : arrayList) {
            if (DfRoa64Food.regeneration(dsr2.DY())) {
                bqf2.a(ayz2.SourceObjectGUID, dsr2, null);
                continue;
            }
            bqf2.a(ayz2.SourceObjectGUID, (bxz)dsr2);
        }
        if (ayz2.Cq()) {
            bqf2.a(ayz2, true);
        }
        bqf2.aAC();
        return true;
    }

    private DfRoa64Food() {
    }

    public static interface SprintRegen {
        public void dfFoodSprint(boolean var1);
    }
}

