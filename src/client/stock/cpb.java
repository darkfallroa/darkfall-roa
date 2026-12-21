// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public abstract class cpb {
    public SFGUID GUID = null;
    public int ResourceType = 0;
    public String qno = "";

    public abstract cpa gqg();

    public SFPaperdollConstants$LayerTypes fnn() {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(this.ResourceType);
        return njb2.fnn();
    }

    public final String gqv() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }
}

