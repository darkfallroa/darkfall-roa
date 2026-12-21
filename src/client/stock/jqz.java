// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jqz
implements ndk {
    final /* synthetic */ jqw avpm;

    jqz(jqw jqw2) {
        this.avpm = jqw2;
    }

    @Override
    public void observeEvent() {
        if (this.avpm.avpe != null) {
            jrc jrc2 = this.avpm.avou[this.avpm.avpe.X][this.avpm.avpe.Y];
            if (jrc2 != null) {
                jrc2.ops();
            }
            this.avpm.avpe = null;
            this.avpm.avpf = null;
        }
    }
}

