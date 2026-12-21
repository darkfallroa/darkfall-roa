// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class njr
extends SFGUID {
    public njr(int n, int n2, int n3) {
        super(n, n2, n3);
    }

    public njr(SFGUID sFGUID) {
        super(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
    }
}

