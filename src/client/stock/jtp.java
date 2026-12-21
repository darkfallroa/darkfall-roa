// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jtp
implements ndk {
    final /* synthetic */ jtn avwh;

    jtp(jtn jtn2) {
        this.avwh = jtn2;
    }

    @Override
    public final void observeEvent() {
        if (this.avwh.avvx.myf()) {
            if (jtn.aaa((jtn)this.avwh).ansa.mfm()) {
                this.avwh.apvw = jtn.aab(this.avwh).aaa("Are you sure?", "Closing the crafting window will clear the crafting queue!", new kuw[]{jtn.avvy, jtn.avvz}, null, jtn.avvy, jtn.avvz, this.avwh.avwd);
            }
        } else {
            this.avwh.mxx();
        }
    }
}

