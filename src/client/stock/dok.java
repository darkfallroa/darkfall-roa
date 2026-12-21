// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dok {
    public final int xuz;
    public final dmm[] xva;

    public dok(int n, dmm[] dmmArray) {
        this.xuz = n;
        this.xva = dmmArray;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.xuz);
    }
}

