// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rmz {
    private static final long colx = 400L;
    private static final long coly = 5000L;
    private static final CopyOnWriteArrayList colz = new CopyOnWriteArrayList();
    private static final Map coma = new ConcurrentHashMap();
    private static final Map comb = new ConcurrentHashMap();

    private rmz() {
    }

    public static void aaa(Object object, SFVector3 sFVector3, float f, long l) {
        if (object == null || sFVector3 == null || f <= 0.0f) {
            return;
        }
        rmz.afh(object);
        long l2 = System.currentTimeMillis();
        for (rna rna2 : colz) {
            if (rna2.afc(l2)) continue;
            colz.remove(rna2);
        }
        colz.add(new rna(object, sFVector3, f, l));
        nhv.aav(3, "SFSanctuaryShells", "add() dome " + String.valueOf(object) + " r=" + f + " at " + String.valueOf(sFVector3) + " (" + colz.size() + " standing)");
    }

    public static void afh(Object object) {
        if (object == null) {
            return;
        }
        for (rna rna2 : colz) {
            if (!rna2.comc.equals(object)) continue;
            colz.remove(rna2);
            nhv.aav(3, "SFSanctuaryShells", "remove() dome " + String.valueOf(object) + " (" + colz.size() + " standing)");
        }
    }

    public static boolean isEmpty() {
        return colz.isEmpty();
    }

    public static float aag(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        if (sFVector3 == null || sFVector32 == null || f <= 0.0f || colz.isEmpty()) {
            return -1.0f;
        }
        double d = Math.sqrt(sFVector32.getX() * sFVector32.getX() + sFVector32.getY() * sFVector32.getY() + sFVector32.getZ() * sFVector32.getZ());
        if (d < 1.0E-6) {
            return -1.0f;
        }
        double d2 = (double)sFVector32.getX() / d;
        double d3 = (double)sFVector32.getY() / d;
        double d4 = (double)sFVector32.getZ() / d;
        long l = System.currentTimeMillis();
        double d5 = -1.0;
        for (rna rna2 : colz) {
            double d6;
            double d7;
            double d8;
            double d9;
            double d10;
            double d11;
            double d12;
            if (!rna2.afc(l) || (d12 = rna2.anc(sFVector3)) <= 0.0 || (d11 = (d10 = (d9 = (double)(sFVector3.getX() - rna2.comd)) * d2 + (d8 = (double)(sFVector3.getY() - rna2.come)) * d3 + (d7 = (double)(sFVector3.getZ() - rna2.comf)) * d4) * d10 - d12) < 0.0 || !((d6 = -d10 - Math.sqrt(d11)) >= 0.0) || !(d6 <= (double)f) || !(d5 < 0.0) && !(d6 < d5)) continue;
            d5 = d6;
        }
        return (float)d5;
    }

    public static float aah(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        if (sFVector3 == null || sFVector32 == null || f <= 0.0f || colz.isEmpty()) {
            return -1.0f;
        }
        double d = Math.sqrt(sFVector32.getX() * sFVector32.getX() + sFVector32.getY() * sFVector32.getY() + sFVector32.getZ() * sFVector32.getZ());
        if (d < 1.0E-6) {
            return -1.0f;
        }
        double d2 = (double)sFVector32.getX() / d;
        double d3 = (double)sFVector32.getY() / d;
        double d4 = (double)sFVector32.getZ() / d;
        long l = System.currentTimeMillis();
        double d5 = -1.0;
        for (rna rna2 : colz) {
            double d6;
            double d7;
            double d8;
            double d9;
            double d10;
            double d11;
            if (!rna2.afc(l) || (d11 = rna2.anc(sFVector3)) > 0.0 || !((d10 = -(d9 = (d8 = (double)(sFVector3.getX() - rna2.comd)) * d2 + (d7 = (double)(sFVector3.getY() - rna2.come)) * d3 + (d6 = (double)(sFVector3.getZ() - rna2.comf)) * d4) + Math.sqrt(Math.max(0.0, d9 * d9 - d11))) >= 0.0) || !(d10 <= (double)f) || !(d5 < 0.0) && !(d10 < d5)) continue;
            d5 = d10;
        }
        return (float)d5;
    }

    public static SFVector3 abc(SFVector3 sFVector3, SFVector3 sFVector32) {
        double d;
        double d2;
        if (sFVector3 == null || sFVector32 == null || colz.isEmpty()) {
            return null;
        }
        double d3 = sFVector32.getX() - sFVector3.getX();
        double d4 = d3 * d3 + (d2 = (double)(sFVector32.getY() - sFVector3.getY())) * d2 + (d = (double)(sFVector32.getZ() - sFVector3.getZ())) * d;
        if (d4 < 1.0E-9) {
            return null;
        }
        long l = System.currentTimeMillis();
        double d5 = 2.0;
        for (rna rna2 : colz) {
            double d6;
            double d7;
            double d8;
            double d9;
            double d10;
            double d11;
            if (!rna2.afc(l) || (d11 = rna2.anc(sFVector3)) > 0.0 || rna2.anc(sFVector32) <= 0.0 || !((d10 = (-(d9 = 2.0 * ((d8 = (double)(sFVector3.getX() - rna2.comd)) * d3 + (d7 = (double)(sFVector3.getY() - rna2.come)) * d2 + (d6 = (double)(sFVector3.getZ() - rna2.comf)) * d)) + Math.sqrt(Math.max(0.0, d9 * d9 - 4.0 * d4 * d11))) / (2.0 * d4)) >= 0.0) || !(d10 <= 1.0) || !(d10 < d5)) continue;
            d5 = d10;
        }
        if (d5 > 1.0) {
            return null;
        }
        return new SFVector3((float)((double)sFVector3.getX() + d3 * d5), (float)((double)sFVector3.getY() + d2 * d5), (float)((double)sFVector3.getZ() + d * d5));
    }

    public static SFVector3 abd(SFVector3 sFVector3, SFVector3 sFVector32) {
        double d;
        double d2;
        if (sFVector3 == null || sFVector32 == null || colz.isEmpty()) {
            return null;
        }
        double d3 = sFVector32.getX() - sFVector3.getX();
        double d4 = d3 * d3 + (d2 = (double)(sFVector32.getY() - sFVector3.getY())) * d2 + (d = (double)(sFVector32.getZ() - sFVector3.getZ())) * d;
        if (d4 < 1.0E-9) {
            return null;
        }
        long l = System.currentTimeMillis();
        double d5 = 2.0;
        for (rna rna2 : colz) {
            double d6;
            double d7;
            double d8;
            double d9;
            double d10;
            double d11;
            double d12;
            if (!rna2.afc(l) || (d12 = rna2.anc(sFVector3)) <= 0.0 || rna2.anc(sFVector32) > 0.0 || (d11 = (d10 = 2.0 * ((d9 = (double)(sFVector3.getX() - rna2.comd)) * d3 + (d8 = (double)(sFVector3.getY() - rna2.come)) * d2 + (d7 = (double)(sFVector3.getZ() - rna2.comf)) * d)) * d10 - 4.0 * d4 * d12) < 0.0 || !((d6 = (-d10 - Math.sqrt(d11)) / (2.0 * d4)) >= 0.0) || !(d6 <= 1.0) || !(d6 < d5)) continue;
            d5 = d6;
        }
        if (d5 > 1.0) {
            return null;
        }
        return new SFVector3((float)((double)sFVector3.getX() + d3 * d5), (float)((double)sFVector3.getY() + d2 * d5), (float)((double)sFVector3.getZ() + d * d5));
    }

    public static boolean xez() {
        return rmz.clw("se_pe_mastery_sanctuary_ripple") > 0;
    }

    public static void aac(ekm ekm2, SFGUID sFGUID, SFVector3 sFVector3) {
        if (ekm2 == null || sFGUID == null || sFVector3 == null || !rmz.afi(sFGUID)) {
            return;
        }
        int n = rmz.clw("se_pe_mastery_sanctuary_ripple");
        if (n <= 0) {
            return;
        }
        gsk gsk2 = (gsk)ekm2.aap(13057, sFGUID, net.bpfx);
        if (gsk2 == null) {
            return;
        }
        gsk2.SpecialEffectType = n;
        gsk2.SourceObjectGUID = null;
        gsk2.TargetObjectGUID = null;
        gsk2.TargetPosition = new SFVector3(sFVector3);
        ekm2.abd(gsk2);
    }

    private static boolean afi(Object object) {
        long l = System.currentTimeMillis();
        Long l2 = (Long)coma.get(object);
        if (l2 != null && l - l2 < 400L) {
            return false;
        }
        if (coma.size() > 512) {
            Iterator iterator = coma.values().iterator();
            while (iterator.hasNext()) {
                if (l - (Long)iterator.next() <= 10000L) continue;
                iterator.remove();
            }
        }
        coma.put(object, l);
        return true;
    }

    public static int clw(String string) {
        if (string == null) {
            return -1;
        }
        Integer n = (Integer)comb.get(string);
        if (n == null) {
            int n2 = SFSpecialEffectConstants.ago(string);
            n = n2 > 0 ? n2 : -1;
            comb.put(string, n);
        }
        return n;
    }

    public static void aaa(SFGUID sFGUID, int n, SFVector3 sFVector3, float f) {
        if (sFGUID == null || n <= 0 || n != rmz.clw("se_pe_mastery_sanctuary_zone")) {
            return;
        }
        rmz.aaa((Object)sFGUID, sFVector3, f, System.currentTimeMillis() + 20000L + 5000L);
    }

    public static void bwm(SFGUID sFGUID) {
        if (sFGUID != null && !colz.isEmpty()) {
            rmz.afh(sFGUID);
        }
    }
}

