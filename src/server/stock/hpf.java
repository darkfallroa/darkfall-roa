// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterAttackSpeed;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFVector3;

public class hpf {
    public static float itY = 1.0f;
    public static final boolean itZ = false;
    public static boolean iua = false;
    public static final boolean iub = false;
    public static boolean iuc = false;
    public static boolean iud = false;
    public static boolean iue = false;
    public static boolean iuf = false;
    public static boolean iug = false;
    public static boolean iuh = false;
    public static final boolean iui = true;
    public static final int iuj = 250;
    public static final int iuk = 50;
    public static SFAIConstants$SFAIMonsterAttackSpeed iul = SFAIConstants$SFAIMonsterAttackSpeed.SLOW;
    public static final aej aP = new aej("");
    public static final int ium = 5000;
    private static final Random hQr = new Random(System.nanoTime());

    public static final float w(float f2, float f3) {
        float f4 = f3 - f2;
        float f5 = (float)Math.IEEEremainder(f4, Math.PI * 2);
        return f5;
    }

    public static SFVector3 x(float f2, float f3) {
        return new SFVector3((double)(-f2) * Math.sin(f3), 0.0, (double)(-f2) * Math.cos(f3));
    }

    public static void a(float f2, float f3, SFVector3 sFVector3) {
        sFVector3.x = (float)((double)(-f2) * Math.sin(f3));
        sFVector3.y = 0.0f;
        sFVector3.z = (float)((double)(-f2) * Math.cos(f3));
    }

    public static double bx(int n2, int n3) {
        if (n2 < 0 || n2 > n3) {
            return 0.0;
        }
        return hpf.aX(n3) / (hpf.aX(n2) * hpf.aX(n3 - n2));
    }

    public static double aX(double d2) {
        assert (d2 < 171.0);
        if (d2 == 0.0 || d2 == 1.0) {
            return 1.0;
        }
        return d2 * hpf.aX(d2 - 1.0);
    }

    public static float c(SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType) {
        switch (sFAINavMeshGenerator$SFAINavMeshType) {
            case UNDERWATER: 
            case WATER_FLOATER: 
            case AIR: {
                return 2500.0f;
            }
            case WATER_DWELLER: 
            case QUADRUPED_BIG: 
            case BIG: {
                return 250.0f;
            }
            case HUGE: 
            case QUADRUPED_HUGE: {
                return 450.0f;
            }
            case NORMAL: 
            case QUADRUPED_NORMAL: {
                return 150.0f;
            }
            case GIGANTIC: 
            case QUADRUPED_GIGANTIC: {
                return 700.0f;
            }
        }
        assert (false);
        return -1.0f;
    }

    public static final double f(double d2, double d3) {
        assert (d2 <= d3) : "min > max";
        return hQr.nextDouble() * (d3 - d2) + d2;
    }

    public static final void btP() {
        hQr.setSeed(System.nanoTime());
    }

    public static final boolean btQ() {
        return hQr.nextBoolean();
    }

    public static final double btR() {
        return hQr.nextDouble();
    }

    public static final float btS() {
        return hQr.nextFloat();
    }

    public static final double g(double d2, double d3) {
        return hQr.nextGaussian() * d3 + d2;
    }

    public static final int btT() {
        return hQr.nextInt();
    }

    public static final int zV(int n2) {
        return hQr.nextInt(n2);
    }

    public static final long btU() {
        return hQr.nextLong();
    }

    public static final int btV() {
        return hpf.zV(128) * 101 >> 7;
    }

    public static int zW(int n2) {
        return n2 >>> 24 | n2 << 24 | n2 << 8 & 0xFF0000 | n2 >> 8 & 0xFF00;
    }

    public static final float cg(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return 0.0f;
        }
        return (float)Math.atan2(-sFVector3.x, -sFVector3.z);
    }

    private hpf() {
    }
}

