// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import java.util.Random;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterAttackSpeed;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFVector3;

public class SFAIConstants {
    public static float izv = 1.0f;
    public static float cdyf = 214.5f;
    public static boolean cdyg = false;
    public static float cdyh = 0.5f;
    public static boolean cdyi = false;
    public static float cdyj = 2.0f;
    public static boolean cdyk = false;
    public static boolean cdyl = false;
    public static float cdym = 3.0f;
    public static double cdyn = 0.3;
    public static final boolean izw = false;
    public static boolean izx = false;
    public static final boolean izy = false;
    public static boolean izz = false;
    public static boolean jaa = false;
    public static boolean jab = false;
    public static boolean jac = false;
    public static boolean jad = false;
    public static boolean jae = false;
    public static final boolean jaf = true;
    public static final float cmji = 30.0f;
    public static final boolean cmjj = false;
    public static boolean cdyo = true;
    public static float cdyp = 12.0f;
    public static float cdyq = 1.25f;
    public static float cdyr = 0.5f;
    public static float cdys = 300.0f;
    public static float chwz = 2.0f;
    public static float chxa = 3.0f;
    public static float cdyt = 4.0f;
    public static float cdyu = 60.0f;
    public static float cdyv = 4.0f;
    public static float chsb = 10.0f;
    public static boolean chsc = true;
    public static float chsd = 5.0f;
    public static float cfou = 4.0f;
    public static float cgyu = 0.4f;
    public static float ciic = 3.0f;
    public static boolean cmjk = true;
    public static float cdyw = 0.5f;
    public static boolean cdyx = true;
    public static boolean cdyy = true;
    public static float cdyz = 15.0f;
    public static float cdza = 300.0f;
    public static int cdzb = 4;
    public static float cdzc = 30.0f;
    public static boolean cdzd = true;
    public static float cdze = 1.25f;
    public static float cdzf = 16.0f;
    public static float cdzg = 0.5f;
    public static final int jag = 250;
    public static final int jah = 50;
    public static SFAIConstants$SFAIMonsterAttackSpeed jai = SFAIConstants$SFAIMonsterAttackSpeed.SLOW;
    public static final nhw jaj = new nhw("");
    public static final int jak = 5000;
    private static final Random jal = new Random(System.nanoTime());

    public static final boolean ahm(String string) {
        if (string.toLowerCase().equals("r_dragon fire")) {
            return true;
        }
        if (string.toLowerCase().equals("r_dragon ice")) {
            return true;
        }
        return string.toLowerCase().equals("r_demon");
    }

    public static final SFChatConstants$ChatNotificationType ahn(String string) {
        if (string.equals("r_dragon fire")) {
            return SFChatConstants$ChatNotificationType.NOTIFICATION_MONSTER_ANNOUNCEMENT_FIREDRAGON_GLOBAL;
        }
        if (string.equals("r_dragon ice")) {
            return SFChatConstants$ChatNotificationType.NOTIFICATION_MONSTER_ANNOUNCEMENT_ICEDRAGON_GLOBAL;
        }
        if (string.equals("r_demon")) {
            return SFChatConstants$ChatNotificationType.NOTIFICATION_MONSTER_ANNOUNCEMENT_DEMONLORD_GLOBAL;
        }
        if (string.equals("r_devil")) {
            return SFChatConstants$ChatNotificationType.NOTIFICATION_MONSTER_ANNOUNCEMENT_DEVIl_GLOBAL;
        }
        return SFChatConstants$ChatNotificationType.NOTIFICATION_MONSTER_ANNOUNCEMENT_FIREDRAGON_GLOBAL;
    }

    public static final float aaf(float f, float f2) {
        float f3 = f2 - f;
        float f4 = (float)Math.IEEEremainder(f3, Math.PI * 2);
        return f4;
    }

    public static SFVector3 aag(float f, float f2) {
        return new SFVector3((double)(-f) * Math.sin(f2), 0.0, (double)(-f) * Math.cos(f2));
    }

    public static void aaa(float f, float f2, SFVector3 sFVector3) {
        sFVector3.x = (float)((double)(-f) * Math.sin(f2));
        sFVector3.y = 0.0f;
        sFVector3.z = (float)((double)(-f) * Math.cos(f2));
    }

    public static double abs(int n, int n2) {
        if (n < 0 || n > n2) {
            return 0.0;
        }
        return SFAIConstants.acj(n2) / (SFAIConstants.acj(n) * SFAIConstants.acj(n2 - n));
    }

    public static double acj(double d) {
        assert (d < 171.0);
        if (d == 0.0 || d == 1.0) {
            return 1.0;
        }
        return d * SFAIConstants.acj(d - 1.0);
    }

    public static float aab(SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType) {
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

    public static final double aaf(double d, double d2) {
        assert (d <= d2) : "min > max";
        return jal.nextDouble() * (d2 - d) + d;
    }

    public static final void dkt() {
        jal.setSeed(System.nanoTime());
    }

    public static final boolean dku() {
        return jal.nextBoolean();
    }

    public static final double dkv() {
        return jal.nextDouble();
    }

    public static final float dkw() {
        return jal.nextFloat();
    }

    public static final double aag(double d, double d2) {
        return jal.nextGaussian() * d2 + d;
    }

    public static final int dkx() {
        return jal.nextInt();
    }

    public static final int asl(int n) {
        return jal.nextInt(n);
    }

    public static final long dky() {
        return jal.nextLong();
    }

    public static final int dkz() {
        return SFAIConstants.asl(128) * 101 >> 7;
    }

    public static int asm(int n) {
        return n >>> 24 | n << 24 | n << 8 & 0xFF0000 | n >> 8 & 0xFF00;
    }

    public static final float aci(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return 0.0f;
        }
        return (float)Math.atan2(-sFVector3.x, -sFVector3.z);
    }

    private SFAIConstants() {
    }
}

