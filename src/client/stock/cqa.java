// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cqa {
    public cpb qoa = null;
    public SFGUID dho = null;
    public int gpt = 0;
    public int qnt = 0;
    public String oia = null;
    public int[] nok = null;

    public boolean equals(Object object) {
        assert (this.qoa != null);
        assert (this.qoa.GUID != null);
        assert (this.dho != null);
        assert (this.gpt >= 0);
        assert (this.qnt >= 0);
        assert (this.oia != null);
        if (object instanceof cqa) {
            cqa cqa2 = (cqa)object;
            if (!this.qoa.GUID.equals(cqa2.fto())) {
                return false;
            }
            if (!this.dho.equals(cqa2.dho)) {
                return false;
            }
            if (this.gpt != cqa2.gpt) {
                return false;
            }
            if (this.qnt != cqa2.qnt) {
                return false;
            }
            return this.oia.equalsIgnoreCase(cqa2.oia);
        }
        return false;
    }

    public SFGUID fto() {
        assert (this.qoa != null);
        return this.qoa.GUID;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFShaderMapping: ItemGUID=");
        stringBuilder.append(this.qoa.GUID);
        stringBuilder.append(" MeshObjectGUID=");
        stringBuilder.append(this.dho);
        stringBuilder.append(" SubsetID=");
        stringBuilder.append(this.gpt);
        stringBuilder.append(" MaterialID=");
        stringBuilder.append(this.qnt);
        stringBuilder.append(" ShaderName='");
        stringBuilder.append(this.oia);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

