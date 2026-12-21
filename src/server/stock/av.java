// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public class av {
    public String AttachPointName = null;
    public SFGUID bp = null;
    public SFGUID bq = null;
    public SFPaperdollConstants$LayerTypes br = null;

    public boolean equals(Object object) {
        assert (this.AttachPointName != null);
        assert (this.bp != null);
        assert (this.bq != null);
        if (object instanceof av) {
            av av2 = (av)object;
            if (!this.AttachPointName.equals(av2.AttachPointName)) {
                return false;
            }
            if (!this.bp.equals(av2.bp)) {
                return false;
            }
            if (!this.bq.equals(av2.bq)) {
                return false;
            }
            return this.br == null || this.br.equals((Object)av2.br);
        }
        return false;
    }

    public String toString() {
        assert (this.AttachPointName != null);
        assert (this.bp != null);
        assert (this.bq != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAttachmentInfo: AttachPointName='");
        stringBuilder.append(this.AttachPointName);
        stringBuilder.append("' MeshObjectGUID=");
        stringBuilder.append(this.bp);
        stringBuilder.append(" PositionalRelationGUID=");
        stringBuilder.append(this.bq);
        if (this.br != null) {
            stringBuilder.append(" '");
            stringBuilder.append(this.br.name());
            stringBuilder.append("'");
        }
        return stringBuilder.toString();
    }
}

