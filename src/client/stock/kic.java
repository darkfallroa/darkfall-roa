// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kic
implements kio {
    final /* synthetic */ khy aymz;

    kic(khy khy2) {
        this.aymz = khy2;
    }

    @Override
    public void abn(int n, boolean bl) {
        if (n < 0) {
            return;
        }
        if (bl) {
            this.aymz.pfq();
        } else {
            String string = "";
            nkh nkh2 = null;
            for (int i = 0; i < this.aymz.aylz.size(); ++i) {
                kil kil2 = (kil)this.aymz.aylz.get(i);
                if (kil2 == null || kil2.ResourceType != n) continue;
                string = kil2.DisplayName == null ? "" : kil2.DisplayName;
                nkh2 = kil2.ayni;
                break;
            }
            this.aymz.aaa(n, string, nkh2);
        }
    }
}

