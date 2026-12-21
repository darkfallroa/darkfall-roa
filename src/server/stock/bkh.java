// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bkh
extends dsy {
    private gcu acg = null;
    private dph cxx = new dph();

    public bkh() {
        super(5);
    }

    public void e(gcu gcu2) {
        this.acg = gcu2;
    }

    public dph Pe() {
        if (this.acg == null) {
            return null;
        }
        if (this.acg.bu() == null) {
            return null;
        }
        this.cxx.Position = this.acg.bu().getPosition();
        this.cxx.Rotation = this.acg.bu().getRotation();
        return this.cxx;
    }

    @Override
    public Object getValue() {
        if (this.acg == null) {
            return null;
        }
        if (this.acg.bu() == null) {
            return null;
        }
        this.cxx.Position = this.acg.bu().getPosition();
        this.cxx.Rotation = this.acg.bu().getRotation();
        return new dph(this.cxx);
    }

    @Override
    public void setValue(Object object) {
        dkh.c(5, "SFPositionalInfoAttributeImpl", "setValue() You can't set the value of this attribute.");
        assert (false);
    }

    @Override
    public dsy FE() {
        bkh bkh2 = new bkh();
        bkh2.setType(this.Type);
        return bkh2;
    }

    @Override
    public dsy FF() {
        gka gka2 = new gka();
        gka2.setType(this.Type);
        if (this.acg != null && this.acg.bu() != null) {
            gka2.setValue(this.getValue());
        }
        return gka2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPositionalInfoAttributeImpl: ");
        if (this.acg == null) {
            stringBuilder.append("PhysicalObject=null MeshObject=null");
        } else {
            stringBuilder.append("PhysicalObject=" + this.acg.getGUID());
            if (this.acg.bu() == null) {
                stringBuilder.append(" MeshObject=null");
            } else {
                stringBuilder.append(" MeshObject=" + this.acg.bu().getGUID());
            }
        }
        return stringBuilder.toString();
    }

    @Override
    public final String FG() {
        assert (false);
        return null;
    }

    @Override
    public final boolean cQ(String string) {
        assert (false);
        return false;
    }
}

