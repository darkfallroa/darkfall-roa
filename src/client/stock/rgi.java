// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class rgi
implements rgl {
    rgi() {
    }

    @Override
    public SFGUID buv(SFGUID sFGUID) {
        int n = net.dwh(sFGUID.getObjectSpaceGUID());
        return net.acu(sFGUID, n);
    }
}

