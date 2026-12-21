// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rve
implements Runnable {
    final /* synthetic */ rva crzv;

    rve(rva rva2) {
        this.crzv = rva2;
    }

    @Override
    public void run() {
        try {
            kgi.abi(this.crzv.crwh);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFSlayerGuideClient", "contract card journal failed to open: " + String.valueOf(runtimeException));
        }
    }
}

