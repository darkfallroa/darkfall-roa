// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class dlc
implements aps {
    final /* synthetic */ fta euk;

    dlc(fta fta2) {
        this.euk = fta2;
    }

    public void a(jlb jlb2) {
        boolean bl2 = false;
        if (fta.a(this.euk) != jlb2.jJG) {
            fta.a(this.euk, jlb2.jJG);
            bl2 = true;
        }
        if (fta.a(this.euk)) {
            Object[] objectArray = jlb2.jZ;
            if (!eoq.a(objectArray, fta.b(this.euk))) {
                fta.a(this.euk, (dsy[])objectArray);
                bl2 = true;
            }
            if (jlb2.ResourceType != (fta.c(this.euk) == null ? -1 : fta.c((fta)this.euk).Type)) {
                fta.a(this.euk, aur.gb(jlb2.ResourceType));
                bl2 = true;
            }
            if (!koz.E(jlb2.bcp, fta.d(this.euk))) {
                fta.a(this.euk, jlb2.bcp);
                bl2 = true;
            }
            if (jlb2.jJH != fta.e(this.euk)) {
                fta.b(this.euk, jlb2.jJH);
                bl2 = true;
            }
        }
        if (bl2) {
            fta.f(this.euk).aKM();
        }
    }
}

