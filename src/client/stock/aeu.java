// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFSpawnpointNavMeshGeneratorWorker;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator;

public class aeu
implements Comparable {
    public String Name;
    public SFAINavMeshGenerator[] azs = new SFAINavMeshGenerator[0];

    public aeu(SFSpawnpointNavMeshGeneratorWorker sFSpawnpointNavMeshGeneratorWorker) {
    }

    public void aaa(SFAINavMeshGenerator sFAINavMeshGenerator) {
        SFAINavMeshGenerator[] sFAINavMeshGeneratorArray = new SFAINavMeshGenerator[this.azs.length + 1];
        System.arraycopy(this.azs, 0, sFAINavMeshGeneratorArray, 0, this.azs.length);
        this.azs = sFAINavMeshGeneratorArray;
        this.azs[this.azs.length - 1] = sFAINavMeshGenerator;
    }

    public int aaa(aeu aeu2) {
        if (aeu2.equals(this)) {
            return 0;
        }
        return aeu2.hashCode() - this.hashCode();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof aeu)) {
            return false;
        }
        aeu aeu2 = (aeu)object;
        return !(this.Name == null ? aeu2.Name != null : !this.Name.equals(aeu2.Name));
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.Name == null ? 0 : this.Name.hashCode());
        return n2;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaa((aeu)object);
    }
}

