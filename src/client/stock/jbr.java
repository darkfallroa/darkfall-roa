// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jbr
implements ndk {
    final /* synthetic */ jbj atge;

    jbr(jbj jbj2) {
        this.atge = jbj2;
    }

    @Override
    public void observeEvent() {
        if (this.atge.atfg == null) {
            return;
        }
        this.atge.atfg.ddx(this.atge.ovu() - this.atge.atfg.ovo());
    }
}

