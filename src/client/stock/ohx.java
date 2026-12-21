// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ohx
extends Thread {
    final /* synthetic */ oht bxfo;

    ohx(oht oht2) {
        this.bxfo = oht2;
    }

    @Override
    public void run() {
        while (this.bxfo.bxfk) {
            try {
                Thread.sleep(50L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            if (this.bxfo.bxdv == null) continue;
            this.bxfo.bxfj.ahg(this.bxfo.qqd.amy());
            this.bxfo.bxfi.ahg(this.bxfo.qqd.getRotation());
        }
    }
}

