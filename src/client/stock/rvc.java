// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rvc
implements Runnable {
    final /* synthetic */ int crzq;
    final /* synthetic */ int crzr;
    final /* synthetic */ rva crzs;

    rvc(rva rva2, int n, int n2) {
        this.crzs = rva2;
        this.crzq = n;
        this.crzr = n2;
    }

    @Override
    public void run() {
        try {
            if (this.crzq == 2) {
                qyy.aad(this.crzs.crwh, this.crzr);
            } else {
                qyy.aae(this.crzs.crwh, this.crzr);
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFSlayerGuideClient", "objective card book " + this.crzq + ":" + this.crzr + " failed to open: " + String.valueOf(runtimeException));
        }
    }
}

