// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$MeshCreationPhases;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFVector3;

final class che
extends rr {
    private int dEp;
    private int dEq;
    private final int dEr;
    private final int dEs;
    private final int dEt;
    private final int dEu;

    protected che(SFVector3 sFVector3, SFVector3 sFVector32, float f2, SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType, String string) {
        assert (sFVector3 != null && sFVector32 != null);
        this.Position = sFVector3.createCopy();
        this.ML = sFVector32.createCopy();
        this.Radius = f2;
        this.f(this.Position, this.ML);
        this.a(sFAINavMeshGenerator$SFAINavMeshType);
        this.FileName = this.e(string, "snm_");
        this.Radius = (float)(Math.floor(this.Radius / this.MW) * (double)this.MW);
        float f3 = (float)(Math.floor((this.ML.z - this.Position.z) / this.MW) * (double)this.MW);
        float f4 = (float)(Math.floor((this.ML.x - this.Position.x) / this.MW) * (double)this.MW);
        float f5 = (float)(Math.floor(15.0f / this.MW) * (double)this.MW);
        this.Nc = f5 * 2.0f;
        this.MG = (int)Math.ceil(this.Nc / this.MW);
        this.MH = (int)Math.ceil(this.Radius * 2.0f / this.MW);
        this.MI = (int)Math.ceil(this.Nc / this.MW);
        this.MJ = (int)(this.Position.x - f5);
        this.MK = (int)(f3 >= 0.0f ? this.Position.z - f5 : this.Position.z - f5 + f3);
        int n2 = (int)(f4 + this.Nc);
        int n3 = (int)(Math.abs(f3) + this.Nc);
        this.MZ = (int)((float)(Math.ceil((float)Math.max(n2, n3) / this.MW) * (double)this.MW) / this.MW);
        this.Ne = this.MZ * this.MZ;
        this.dEr = (int)((this.Position.x - (float)this.MJ) / this.Nc);
        this.dEs = (int)((this.Position.z - (float)this.MK) / this.Nc);
        this.dEt = (int)((this.ML.x - (float)this.MJ) / this.Nc);
        this.dEu = (int)((this.ML.z - (float)this.MK) / this.Nc);
        this.dEp = 0;
        this.dEq = this.dEt - this.dEr;
        if (Math.abs(this.dEu - this.dEs) > this.dEq) {
            this.dEq = Math.abs(this.dEu - this.dEs);
        }
        this.MY = Integer.MAX_VALUE;
        this.MR = "[STRIP GENERATION]: ";
        this.Nb = 1;
        this.setActive(false);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.FileName);
        stringBuilder.append(" Strip from: ");
        stringBuilder.append(this.Position);
        stringBuilder.append(" to: ");
        stringBuilder.append(this.ML);
        stringBuilder.append(" res: ");
        stringBuilder.append(this.MW);
        stringBuilder.append(" type: ");
        stringBuilder.append((Object)this.MT);
        return stringBuilder.toString();
    }

    private void f(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFVector3.x > sFVector32.x) {
            this.Position = sFVector32;
            this.ML = sFVector3;
        }
    }

    @Override
    protected void mB() {
        throw new UnsupportedOperationException("Do not use!");
    }

    @Override
    protected void mD() {
        throw new UnsupportedOperationException("Do not use!");
    }

    @Override
    protected void mE() {
        if (this.dEp > this.dEq) {
            return;
        }
        int n2 = this.ME;
        int n3 = this.MF;
        this.ME = this.dEr + this.dEp * (this.dEt - this.dEr) / this.dEq;
        this.MF = this.dEs + this.dEp * (this.dEu - this.dEs) / this.dEq;
        if (this.dEp > 0 && Math.abs(this.ME - n2) > 0 && Math.abs(this.MF - n3) > 0) {
            this.ME = n2;
        } else {
            ++this.dEp;
        }
        this.t(this.Position);
        if (this.dEp > this.dEq) {
            this.MY = 0;
        }
    }

    @Override
    protected SFAINavMeshGenerator$MeshCreationPhases mI() {
        return SFAINavMeshGenerator$MeshCreationPhases.CREATING_RAW_GRID;
    }

    @Override
    protected boolean a(float f2, float f3, float f4) {
        return true;
    }
}

