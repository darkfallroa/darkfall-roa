// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class qsy
extends cgf
implements dua {
    private static final double chvm = 0.5;
    private static final long cogc = 60000L;
    private static final int cogd = 24;
    private final cux chvn;
    private duc chvo;
    private long coge = 0L;
    private int cogf = 0;

    public qsy(cux cux2) {
        this.chvn = cux2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.chvo = new duc(0.5, this, 0);
        this.chvo.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.chvo);
    }

    @Override
    public void aha(int n) {
        aiq aiq2 = this.chvn.bes();
        if (aiq2 == null || aiq2.vin() == null) {
            return;
        }
        try {
            aiq2.vin().vkn();
        }
        catch (RuntimeException runtimeException) {
            this.aaa(aiq2, runtimeException);
        }
    }

    private void aaa(aiq aiq2, RuntimeException runtimeException) {
        ++this.cogf;
        long l = System.currentTimeMillis();
        if (this.coge != 0L && l - this.coge < 60000L) {
            return;
        }
        this.coge = l;
        int n = this.cogf;
        this.cogf = 0;
        nhv.aav(5, "SFPveMasteryAuraTicker", "onInterval() the mastery beat threw for " + aiq2.awb() + " " + String.valueOf(aiq2.getGUID()) + " (" + n + " failed beat(s) since the last report) - that beat skipped, the node and every other player kept ticking: " + String.valueOf(runtimeException));
        StackTraceElement[] stackTraceElementArray = runtimeException.getStackTrace();
        for (int i = 0; i < stackTraceElementArray.length && i < 24; ++i) {
            nhv.aav(5, "SFPveMasteryAuraTicker", "    at " + String.valueOf(stackTraceElementArray[i]));
        }
    }

    @Override
    public void cleanUp() {
        if (this.chvo != null) {
            this.chvo.stop();
            this.chvo = null;
        }
        super.cleanUp();
    }
}

