// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kkr
implements ndk {
    final /* synthetic */ kkp ayxi;

    kkr(kkp kkp2) {
        this.ayxi = kkp2;
    }

    @Override
    public void observeEvent() {
        String string;
        String string2 = this.ayxi.ayxd.getText();
        if (string2 == null) {
            string2 = "";
        }
        if (!(string = string2.trim().toLowerCase()).equals(this.ayxi.ayxf)) {
            this.ayxi.ayxf = string;
            if (!this.ayxi.ayxf.isEmpty()) {
                this.ayxi.pif();
            }
            this.ayxi.pig();
        }
    }
}

