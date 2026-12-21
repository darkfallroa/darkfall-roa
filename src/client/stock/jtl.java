// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jtl
implements ndk {
    final /* synthetic */ jti avvu;

    jtl(jti jti2) {
        this.avvu = jti2;
    }

    @Override
    public final void observeEvent() {
        if (!this.avvu.lyu().aogi.ohi()) {
            this.avvu.bay(false);
            this.avvu.cvyd = false;
            if (this.avvu.cvyc != null) {
                this.avvu.cqy("session ended");
            }
        } else {
            if (this.avvu.mfm()) {
                this.avvu.mfp();
            }
            if (jti.aac(this.avvu).yor()) {
                this.avvu.cvyd = true;
                this.avvu.byw(true);
            } else {
                this.avvu.mfo();
            }
        }
    }
}

