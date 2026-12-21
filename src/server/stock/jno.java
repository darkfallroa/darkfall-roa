// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public abstract class jno {
    public SFGUID GUID = null;
    public int ResourceType = 0;

    public abstract kxp aAV();

    public SFPaperdollConstants$LayerTypes zr() {
        cex cex2 = (cex)hsj.bvJ().pi(this.ResourceType);
        return cex2.zr();
    }

    public final String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }
}

