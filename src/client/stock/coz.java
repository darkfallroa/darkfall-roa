// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public class coz {
    public String AttachPointName = null;
    public SFGUID dho = null;
    public SFGUID qnh = null;
    public SFPaperdollConstants$LayerTypes hdo = null;

    public boolean equals(Object object) {
        assert (this.AttachPointName != null);
        assert (this.dho != null);
        assert (this.qnh != null);
        if (object instanceof coz) {
            coz coz2 = (coz)object;
            if (!this.AttachPointName.equals(coz2.AttachPointName)) {
                return false;
            }
            if (!this.dho.equals(coz2.dho)) {
                return false;
            }
            if (!this.qnh.equals(coz2.qnh)) {
                return false;
            }
            return this.hdo == null || this.hdo.equals((Object)coz2.hdo);
        }
        return false;
    }

    public String toString() {
        assert (this.AttachPointName != null);
        assert (this.dho != null);
        assert (this.qnh != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAttachmentInfo: AttachPointName='");
        stringBuilder.append(this.AttachPointName);
        stringBuilder.append("' MeshObjectGUID=");
        stringBuilder.append(this.dho);
        stringBuilder.append(" PositionalRelationGUID=");
        stringBuilder.append(this.qnh);
        if (this.hdo != null) {
            stringBuilder.append(" '");
            stringBuilder.append(this.hdo.name());
            stringBuilder.append("'");
        }
        return stringBuilder.toString();
    }
}

