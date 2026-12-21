// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$NavMeshState;

public class lwc {
    public static boolean lzA = false;
    private static List lzB = kvs.cgy();

    public static void a(rr rr2, SFAISpawnpoint$NavMeshState sFAISpawnpoint$NavMeshState) {
        if (lzB.isEmpty()) {
            return;
        }
        gms gms2 = (gms)lzB.remove(0);
        assert (gms2.fGI == rr2);
        ((eal)gms2.fGJ).a(sFAISpawnpoint$NavMeshState);
        ((rr)((gms)lwc.lzB.get((int)0)).fGI).mu();
    }

    public static void a(rr rr2, eal eal2) {
        gms gms2 = new gms(rr2, eal2);
        lzB.add(gms2);
        if (lzB.size() > 1) {
            lzA = true;
        } else {
            rr2.mu();
        }
    }

    public static void crB() {
        if (lzB.isEmpty()) {
            return;
        }
        ((rr)((gms)lwc.lzB.remove((int)0)).fGI).mu();
    }

    private lwc() {
    }
}

