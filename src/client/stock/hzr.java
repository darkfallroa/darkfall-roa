// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hzr
implements ndk {
    final /* synthetic */ hzl aphe;

    hzr(hzl hzl2) {
        this.aphe = hzl2;
    }

    @Override
    public void observeEvent() {
        String string = this.aphe.csxl == null || this.aphe.csxl.getText() == null ? "" : this.aphe.csxl.getText().trim();
        String string2 = string.toLowerCase();
        if (string2.equals(this.aphe.awba)) {
            return;
        }
        this.aphe.awba = string2;
        this.aphe.mtv();
    }
}

