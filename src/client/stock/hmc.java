// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hmc
implements ndk {
    final /* synthetic */ hmb alwd;

    hmc(hmb hmb2) {
        this.alwd = hmb2;
    }

    @Override
    public final void observeEvent() {
        String string = hmb.aaa(hmb.xsh());
        if (string == null || string.equals(this.alwd.crcu)) {
            return;
        }
        this.alwd.crcu = string;
        if (System.currentTimeMillis() < hmb.crcv) {
            return;
        }
        if (hmb.xsi()) {
            hmb.crcv = System.currentTimeMillis() + 3000L;
        }
    }
}

