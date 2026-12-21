// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rzl
implements ndk {
    final /* synthetic */ qye ctmh;

    rzl(qye qye2) {
        this.ctmh = qye2;
    }

    @Override
    public void observeEvent() {
        boolean bl = false;
        for (sdu sdu2 : this.ctmh.ctmd) {
            if (!sdu2.yjh()) continue;
            bl = true;
        }
        this.ctmh.ydh();
        if (bl) {
            this.ctmh.ydi();
        } else {
            this.ctmh.bzc(false);
            this.ctmh.vxn();
        }
    }
}

