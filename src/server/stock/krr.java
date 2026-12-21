// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$MeshCreationPhases;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFVector3;

final class krr
extends rr {
    private static final int TG = 4;

    protected krr(SFVector3 sFVector3, float f2, SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType, String string) {
        this.Position = sFVector3.createCopy();
        this.a(sFAINavMeshGenerator$SFAINavMeshType);
        this.FileName = this.e(string, "nm_");
        float f3 = hpf.c(sFAINavMeshGenerator$SFAINavMeshType);
        assert (f3 >= 0.0f);
        this.Radius = f2 > f3 ? f3 : f2;
        float f4 = this.MW * 4.0f / 2.0f;
        this.Radius = (float)(Math.floor(this.Radius / f4) * (double)f4);
        this.Nc = 2.0f * this.Radius / 4.0f;
        this.MJ = Math.round(this.Position.x - this.Radius);
        this.MK = Math.round(this.Position.z - this.Radius);
        this.MZ = (int)Math.ceil(this.Radius * 2.0f / this.MW);
        this.Ne = this.MZ * this.MZ;
        this.MG = this.MZ / 4;
        this.MH = this.MZ;
        this.MI = this.MZ / 4;
        this.MY = 16;
        this.MR = "[NAVMESH GENERATION]: ";
        this.Nb = 0;
        this.setActive(false);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NavMesh for: ");
        stringBuilder.append(this.FileName);
        stringBuilder.append(" res: ");
        stringBuilder.append(this.MW);
        stringBuilder.append(" rad: ");
        stringBuilder.append(this.Radius);
        stringBuilder.append(" type: ");
        stringBuilder.append((Object)this.MT);
        return stringBuilder.toString();
    }

    @Override
    protected void mE() {
        if (++this.MV <= 16) {
            this.MF = (this.MV - 1) / 4;
            this.ME = (this.MV - 1) % 4;
            this.t(this.Position);
        }
    }

    @Override
    protected void init() {
        if (this.MT == SFAINavMeshGenerator$SFAINavMeshType.AIR || this.MT == SFAINavMeshGenerator$SFAINavMeshType.UNDERWATER) {
            this.MN = new float[this.Ne];
            Arrays.fill(this.MN, -3.4028235E38f);
        }
    }

    @Override
    protected SFAINavMeshGenerator$MeshCreationPhases mI() {
        if (this.MN != null) {
            return SFAINavMeshGenerator$MeshCreationPhases.CREATING_HEIGHTMAP_FILE;
        }
        return SFAINavMeshGenerator$MeshCreationPhases.CREATING_RAW_GRID;
    }

    @Override
    protected boolean a(float f2, float f3, float f4) {
        return ((f2 - this.Position.x) * (f2 - this.Position.x) + (f3 - this.Position.y) * (f3 - this.Position.y) + (f4 - this.Position.z) * (f4 - this.Position.z)) / (this.Radius * this.Radius) < 1.0f;
    }
}

