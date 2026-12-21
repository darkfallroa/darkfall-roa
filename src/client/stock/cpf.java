// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public class cpf
extends cpb {
    public SFPaperdollConstants$LayerTypes hdo = null;

    public final cpf gqx() {
        cpf cpf2 = new cpf();
        cpf2.GUID = this.GUID;
        cpf2.ResourceType = this.ResourceType;
        cpf2.hdo = this.hdo;
        cpf2.qno = this.qno;
        return cpf2;
    }

    public boolean equals(Object object) {
        if (object instanceof cpf) {
            cpf cpf2 = (cpf)object;
            return SFGUID.equal(this.GUID, cpf2.GUID);
        }
        return false;
    }

    @Override
    public final cpa gqg() {
        return null;
    }

    public String ciz() {
        return this.hdo.name();
    }

    @Override
    public final SFPaperdollConstants$LayerTypes fnn() {
        return this.hdo;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFeatureItem: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.gqv());
        stringBuilder.append("' LayerType='");
        stringBuilder.append(this.ciz());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

