// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;

public class agg
extends afm {
    private SFPhysicalObject cza = null;
    private age cyy = new age();

    public agg() {
        super(5);
    }

    public void aaa(SFPhysicalObject sFPhysicalObject) {
        this.cza = sFPhysicalObject;
    }

    public age apx() {
        if (this.cza == null) {
            return null;
        }
        if (this.cza.gdz() == null) {
            return null;
        }
        this.cyy.Position = this.cza.gdz().gav();
        this.cyy.Rotation = this.cza.gdz().gax();
        return this.cyy;
    }

    @Override
    public Object anl() {
        if (this.cza == null) {
            return null;
        }
        if (this.cza.gdz() == null) {
            return null;
        }
        this.cyy.Position = this.cza.gdz().gav();
        this.cyy.Rotation = this.cza.gdz().gax();
        return new age(this.cyy);
    }

    @Override
    public void aae(Object object) {
        nhv.aav(5, "SFPositionalInfoAttributeImpl", "setValue() You can't set the value of this attribute.");
        assert (false);
    }

    @Override
    public afm anj() {
        agg agg2 = new agg();
        agg2.setType(this.Type);
        return agg2;
    }

    @Override
    public afm ank() {
        agf agf2 = new agf();
        agf2.setType(this.Type);
        if (this.cza != null && this.cza.gdz() != null) {
            agf2.aae(this.anl());
        }
        return agf2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPositionalInfoAttributeImpl: ");
        if (this.cza == null) {
            stringBuilder.append("PhysicalObject=null MeshObject=null");
        } else {
            stringBuilder.append("PhysicalObject=" + String.valueOf(this.cza.getGUID()));
            if (this.cza.gdz() == null) {
                stringBuilder.append(" MeshObject=null");
            } else {
                stringBuilder.append(" MeshObject=" + String.valueOf(this.cza.gdz().getGUID()));
            }
        }
        return stringBuilder.toString();
    }

    @Override
    public final String ang() {
        assert (false);
        return null;
    }

    @Override
    public final boolean acd(String string) {
        assert (false);
        return false;
    }
}

