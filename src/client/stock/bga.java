// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$NavMeshState;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator;

public class bga {
    public static boolean jfc = false;
    private static List jfd = ner.rzj();

    public static void aaa(SFAINavMeshGenerator sFAINavMeshGenerator, SFAISpawnpoint$NavMeshState sFAISpawnpoint$NavMeshState) {
        if (jfd.isEmpty()) {
            return;
        }
        nhz nhz2 = (nhz)jfd.remove(0);
        assert (nhz2.bszv == sFAINavMeshGenerator);
        ((SFAISpawnpoint)nhz2.bszw).aaa(sFAISpawnpoint$NavMeshState);
        ((SFAINavMeshGenerator)((nhz)bga.jfd.get((int)0)).bszv).dmx();
    }

    public static void aaa(SFAINavMeshGenerator sFAINavMeshGenerator, SFAISpawnpoint sFAISpawnpoint) {
        nhz nhz2 = new nhz(sFAINavMeshGenerator, sFAISpawnpoint);
        jfd.add(nhz2);
        if (jfd.size() > 1) {
            jfc = true;
        } else {
            sFAINavMeshGenerator.dmx();
        }
    }

    public static void dnu() {
        if (jfd.isEmpty()) {
            return;
        }
        ((SFAINavMeshGenerator)((nhz)bga.jfd.remove((int)0)).bszv).dmx();
    }

    private bga() {
    }
}

