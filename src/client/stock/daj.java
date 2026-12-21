// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Set;
import spenefett.util.SFGUID;

public class daj {
    private final Set tce;
    private final SFGUID tcf;

    public daj(Set set2, SFGUID sFGUID) {
        this.tce = set2;
        this.tcf = sFGUID;
    }

    public Set hzd() {
        return this.tce;
    }

    public SFGUID hze() {
        return this.tcf;
    }

    public static daj hzf() {
        return new daj(new HashSet(0), null);
    }
}

