// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rue
implements Runnable {
    final /* synthetic */ rud crlv;

    rue(rud rud2) {
        this.crlv = rud2;
    }

    @Override
    public void run() {
        try {
            this.crlv.crls.ciht.mfn();
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFGuideMastery", "Open Mastery failed: " + String.valueOf(runtimeException));
        }
    }
}

