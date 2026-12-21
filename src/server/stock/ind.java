// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ind
extends SFGUID {
    public ind(int n2, int n3, int n4) {
        super(n2, n3, n4);
    }

    public ind(SFGUID sFGUID) {
        super(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
    }
}

