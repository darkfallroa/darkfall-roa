// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public class kts
extends jno {
    public SFPaperdollConstants$LayerTypes br = null;

    public final kts cgk() {
        kts kts2 = new kts();
        kts2.GUID = this.GUID;
        kts2.ResourceType = this.ResourceType;
        kts2.br = this.br;
        return kts2;
    }

    public boolean equals(Object object) {
        if (object instanceof kts) {
            kts kts2 = (kts)object;
            return SFGUID.equal(this.GUID, kts2.GUID);
        }
        return false;
    }

    @Override
    public final kxp aAV() {
        return null;
    }

    public String WZ() {
        return this.br.name();
    }

    @Override
    public final SFPaperdollConstants$LayerTypes zr() {
        return this.br;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFeatureItem: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' LayerType='");
        stringBuilder.append(this.WZ());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

