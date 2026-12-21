// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFVector3;

public class ffz
extends kof
implements bnz {
    private Map gbC = kvs.cgz();
    protected SFVector3 Position = null;
    protected jei Rotation = null;
    protected float Scale = 1.0f;
    protected int gbD = 0;
    protected n flU = null;
    protected float gbE = 0.0f;
    protected boolean gbF = false;

    @Override
    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    @Override
    public SFVector3 uX() {
        if (this.Rotation == null) {
            return null;
        }
        return this.Rotation.bPb();
    }

    @Override
    public void x(SFVector3 sFVector3) {
        if (this.Rotation == null) {
            this.Rotation = new jei(sFVector3);
        } else {
            this.Rotation.cw(sFVector3);
        }
    }

    @Override
    public jei getRotation() {
        return this.Rotation;
    }

    @Override
    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f2) {
        this.Scale = f2;
    }

    public void ac(Object object) {
        if (object != null) {
            if (object instanceof esw) {
                esw esw2 = (esw)object;
                this.gbC.put(esw2.getGUID(), object);
            } else if (object instanceof abg) {
                abg abg2 = (abg)object;
                this.gbC.put(abg2.getGUID(), object);
            }
        } else {
            return;
        }
    }

    public Map aOD() {
        return this.gbC;
    }

    public int aOE() {
        return this.gbD;
    }

    public void tb(int n2) {
        this.gbD = n2;
    }

    public n aCK() {
        return this.flU;
    }

    public void d(n n2) {
        this.flU = n2;
    }

    public boolean aOF() {
        return this.gbF;
    }

    public void setShowGrid(boolean bl2) {
        this.gbF = bl2;
    }

    public float aOG() {
        return this.gbE;
    }

    public void gf(float f2) {
        this.gbE = f2;
    }
}

