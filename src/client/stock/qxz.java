// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qxz
implements ndk {
    final /* synthetic */ qii cjze;

    qxz(qii qii2) {
        this.cjze = qii2;
    }

    @Override
    public final void observeEvent() {
        this.cjze.csst = false;
        if (!this.cjze.ouu()) {
            return;
        }
        if (this.cjze.cssr != null) {
            this.cjze.aac(this.cjze.cssr);
        } else if (this.cjze.csss != null) {
            this.cjze.aaa(this.cjze.csss);
        }
    }
}

