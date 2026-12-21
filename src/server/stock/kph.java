// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kph
implements aps {
    final /* synthetic */ asp knH;

    kph(asp asp2) {
        this.knH = asp2;
    }

    public final void a(fpn fpn2) {
        dri dri2 = (dri)asp.a(this.knH).get(fpn2.Td());
        if (fpn2.getErrorCode() != 0) {
            if (fpn2.getErrorCode() == -2147024726) {
                return;
            }
            int n2 = 5;
            if (fpn2.getErrorCode() == -2147024891) {
                n2 = 4;
            }
            return;
        }
        asp.b((asp)this.knH).kyU.l(jtw.r(asp.b((asp)this.knH).kyT, fpn2.Td()));
        dri2.asZ();
    }
}

