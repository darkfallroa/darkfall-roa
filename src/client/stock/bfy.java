// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$MeshCreationPhases;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFVector3;

public final class bfy
extends SFAINavMeshGenerator {
    private static final int jdc = 4;

    public bfy(SFVector3 sFVector3, float f, SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType, String string) {
        this.Position = sFVector3.createCopy();
        this.aac(sFAINavMeshGenerator$SFAINavMeshType);
        this.FileName = this.aan(string, "nm_");
        float f2 = SFAIConstants.aab(sFAINavMeshGenerator$SFAINavMeshType);
        assert (f2 >= 0.0f);
        this.Radius = f > f2 ? f2 : f;
        float f3 = this.jeg * 4.0f / 2.0f;
        this.Radius = (float)(Math.floor(this.Radius / f3) * (double)f3);
        this.jem = 2.0f * this.Radius / 4.0f;
        this.jdv = Math.round(this.Position.x - this.Radius);
        this.jdw = Math.round(this.Position.z - this.Radius);
        this.jej = (int)Math.ceil(this.Radius * 2.0f / this.jeg);
        this.jeo = this.jej * this.jej;
        this.jds = this.jej / 4;
        this.jdt = this.jej;
        this.jdu = this.jej / 4;
        this.jei = 16;
        this.jec = "[NAVMESH GENERATION]: ";
        this.jel = 0;
        this.setActive(false);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NavMesh for: ");
        stringBuilder.append(this.FileName);
        stringBuilder.append(" res: ");
        stringBuilder.append(this.jeg);
        stringBuilder.append(" rad: ");
        stringBuilder.append(this.Radius);
        stringBuilder.append(" type: ");
        stringBuilder.append((Object)this.ixq);
        return stringBuilder.toString();
    }

    @Override
    public void dmv() {
        if (++this.jef <= 16) {
            this.jdr = (this.jef - 1) / 4;
            this.jdq = (this.jef - 1) % 4;
            this.acm(this.Position);
        }
    }

    @Override
    public void ack() {
        if (this.ixq == SFAINavMeshGenerator$SFAINavMeshType.AIR || this.ixq == SFAINavMeshGenerator$SFAINavMeshType.UNDERWATER) {
            this.jdz = new float[this.jeo];
            Arrays.fill(this.jdz, -3.4028235E38f);
        }
    }

    @Override
    public SFAINavMeshGenerator$MeshCreationPhases dmw() {
        if (this.jdz != null) {
            return SFAINavMeshGenerator$MeshCreationPhases.CREATING_HEIGHTMAP_FILE;
        }
        return SFAINavMeshGenerator$MeshCreationPhases.CREATING_RAW_GRID;
    }

    @Override
    public boolean aac(float f, float f2, float f3) {
        return ((f - this.Position.x) * (f - this.Position.x) + (f2 - this.Position.y) * (f2 - this.Position.y) + (f3 - this.Position.z) * (f3 - this.Position.z)) / (this.Radius * this.Radius) < 1.0f;
    }
}

