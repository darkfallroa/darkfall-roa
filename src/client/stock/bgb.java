// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$MeshCreationPhases;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFVector3;

public final class bgb
extends SFAINavMeshGenerator {
    private int jff;
    private int jfg;
    private final int jfh;
    private final int jfi;
    private final int jfj;
    private final int jfk;

    public bgb(SFVector3 sFVector3, SFVector3 sFVector32, float f, SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType, String string) {
        assert (sFVector3 != null && sFVector32 != null);
        this.Position = sFVector3.createCopy();
        this.jdx = sFVector32.createCopy();
        this.Radius = f;
        this.aah(this.Position, this.jdx);
        this.aac(sFAINavMeshGenerator$SFAINavMeshType);
        this.FileName = this.aan(string, "snm_");
        this.Radius = (float)(Math.floor(this.Radius / this.jeg) * (double)this.jeg);
        float f2 = (float)(Math.floor((this.jdx.z - this.Position.z) / this.jeg) * (double)this.jeg);
        float f3 = (float)(Math.floor((this.jdx.x - this.Position.x) / this.jeg) * (double)this.jeg);
        float f4 = (float)(Math.floor(15.0f / this.jeg) * (double)this.jeg);
        this.jem = f4 * 2.0f;
        this.jds = (int)Math.ceil(this.jem / this.jeg);
        this.jdt = (int)Math.ceil(this.Radius * 2.0f / this.jeg);
        this.jdu = (int)Math.ceil(this.jem / this.jeg);
        this.jdv = (int)(this.Position.x - f4);
        this.jdw = (int)(f2 >= 0.0f ? this.Position.z - f4 : this.Position.z - f4 + f2);
        int n = (int)(f3 + this.jem);
        int n2 = (int)(Math.abs(f2) + this.jem);
        this.jej = (int)((float)(Math.ceil((float)Math.max(n, n2) / this.jeg) * (double)this.jeg) / this.jeg);
        this.jeo = this.jej * this.jej;
        this.jfh = (int)((this.Position.x - (float)this.jdv) / this.jem);
        this.jfi = (int)((this.Position.z - (float)this.jdw) / this.jem);
        this.jfj = (int)((this.jdx.x - (float)this.jdv) / this.jem);
        this.jfk = (int)((this.jdx.z - (float)this.jdw) / this.jem);
        this.jff = 0;
        this.jfg = this.jfj - this.jfh;
        if (Math.abs(this.jfk - this.jfi) > this.jfg) {
            this.jfg = Math.abs(this.jfk - this.jfi);
        }
        this.jei = Integer.MAX_VALUE;
        this.jec = "[STRIP GENERATION]: ";
        this.jel = 1;
        this.setActive(false);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.FileName);
        stringBuilder.append(" Strip from: ");
        stringBuilder.append(this.Position);
        stringBuilder.append(" to: ");
        stringBuilder.append(this.jdx);
        stringBuilder.append(" res: ");
        stringBuilder.append(this.jeg);
        stringBuilder.append(" type: ");
        stringBuilder.append((Object)this.ixq);
        return stringBuilder.toString();
    }

    private void aah(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFVector3.x > sFVector32.x) {
            this.Position = sFVector32;
            this.jdx = sFVector3;
        }
    }

    @Override
    public void dne() {
        throw new UnsupportedOperationException("Do not use!");
    }

    @Override
    public void dng() {
        throw new UnsupportedOperationException("Do not use!");
    }

    @Override
    public void dmv() {
        if (this.jff > this.jfg) {
            return;
        }
        int n = this.jdq;
        int n2 = this.jdr;
        this.jdq = this.jfh + this.jff * (this.jfj - this.jfh) / this.jfg;
        this.jdr = this.jfi + this.jff * (this.jfk - this.jfi) / this.jfg;
        if (this.jff > 0 && Math.abs(this.jdq - n) > 0 && Math.abs(this.jdr - n2) > 0) {
            this.jdq = n;
        } else {
            ++this.jff;
        }
        this.acm(this.Position);
        if (this.jff > this.jfg) {
            this.jei = 0;
        }
    }

    @Override
    public SFAINavMeshGenerator$MeshCreationPhases dmw() {
        return SFAINavMeshGenerator$MeshCreationPhases.CREATING_RAW_GRID;
    }

    @Override
    public boolean aac(float f, float f2, float f3) {
        return true;
    }
}

