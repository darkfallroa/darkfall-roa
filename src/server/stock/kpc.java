// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kpc
implements aps {
    final /* synthetic */ asp knH;

    kpc(asp asp2) {
        this.knH = asp2;
    }

    public final void a(azr azr2) {
        dri dri2 = (dri)asp.a(this.knH).get(azr2.Td());
        if (azr2.getErrorCode() != 0) {
            if (azr2.getErrorCode() == -2147024884) {
                return;
            }
            return;
        }
        dri2.ata();
    }
}

