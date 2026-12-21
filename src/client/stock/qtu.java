// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qtu
implements ndk {
    final /* synthetic */ int cmch;
    final /* synthetic */ qto ciog;

    qtu(qto qto2, int n) {
        this.ciog = qto2;
        this.cmch = n;
    }

    @Override
    public void observeEvent() {
        this.ciog.cel("set_mastery " + this.ciog.cinu + " " + this.cmch);
    }
}

