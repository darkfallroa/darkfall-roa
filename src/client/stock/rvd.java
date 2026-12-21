// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rvd
implements Runnable {
    final /* synthetic */ String crzt;
    final /* synthetic */ rva crzu;

    rvd(rva rva2, String string) {
        this.crzu = rva2;
        this.crzt = string;
    }

    @Override
    public void run() {
        try {
            kgi.aad(this.crzu.crwh, this.crzt);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFSlayerGuideClient", "guide card journal " + this.crzt + " failed to open: " + String.valueOf(runtimeException));
        }
    }
}

