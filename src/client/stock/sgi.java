// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sgi
implements ndk {
    final /* synthetic */ String cvkl;
    final /* synthetic */ sgg cvkm;

    sgi(sgg sgg2, String string) {
        this.cvkm = sgg2;
        this.cvkl = string;
    }

    @Override
    public void observeEvent() {
        String string = "return".equals(this.cvkl) ? "gm_instance_return" : "gm_instance_goto " + this.cvkl;
        this.cvkm.cvkh.aad(string, null, "");
    }
}

