// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jqr {
    public jno NL = null;
    public SFGUID bp = null;
    public int lh = 0;
    public int dh = 0;
    public String Hj = null;
    public int[] baa = null;

    public boolean equals(Object object) {
        assert (this.NL != null);
        assert (this.NL.GUID != null);
        assert (this.bp != null);
        assert (this.lh >= 0);
        assert (this.dh >= 0);
        assert (this.Hj != null);
        if (object instanceof jqr) {
            jqr jqr2 = (jqr)object;
            if (!this.NL.GUID.equals(jqr2.yd())) {
                return false;
            }
            if (!this.bp.equals(jqr2.bp)) {
                return false;
            }
            if (this.lh != jqr2.lh) {
                return false;
            }
            if (this.dh != jqr2.dh) {
                return false;
            }
            return this.Hj.equalsIgnoreCase(jqr2.Hj);
        }
        return false;
    }

    public SFGUID yd() {
        assert (this.NL != null);
        return this.NL.GUID;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFShaderMapping: ItemGUID=");
        stringBuilder.append(this.NL.GUID);
        stringBuilder.append(" MeshObjectGUID=");
        stringBuilder.append(this.bp);
        stringBuilder.append(" SubsetID=");
        stringBuilder.append(this.lh);
        stringBuilder.append(" MaterialID=");
        stringBuilder.append(this.dh);
        stringBuilder.append(" ShaderName='");
        stringBuilder.append(this.Hj);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

