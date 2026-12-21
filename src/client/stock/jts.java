// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jts
implements ndk {
    final /* synthetic */ jtq avwn;

    jts(jtq jtq2) {
        this.avwn = jtq2;
    }

    @Override
    public final void observeEvent() {
        if (this.avwn.apyt.myf()) {
            if (jtq.aaa((jtq)this.avwn).ansc.mfm()) {
                this.avwn.apvw = jtq.aab(this.avwn).aaa("Are you sure?", "Closing the crafting queue will cancel all pending queues!", new kuw[]{jtq.avwi, jtq.avwj}, null, jtq.avwi, jtq.avwj, this.avwn.avwk);
            }
        } else {
            this.avwn.mxx();
        }
    }
}

