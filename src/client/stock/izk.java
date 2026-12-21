// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gui.darkfall.components.SFEnchantRecipeCatalog;
import spenefett.util.SFColorRGBA;

final class izk
extends kzu {
    final /* synthetic */ izh aswb;

    izk(izh izh2, izh izh3) {
        this.aswb = izh2;
        super(izh3);
    }

    @Override
    public void aaf(int n, int n2, int n3, int n4) {
        Iterator iterator = this.aswb.asvw.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (this.aswb.aztb.contains(entry.getKey())) {
                ((izj)entry.getValue()).bew(true);
                continue;
            }
            iterator.remove();
        }
        super.aaf(n, n2, n3, n4);
    }

    @Override
    public void aaa(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        super.aaa(n, n2, n3, n4, n5, n6, n7, n8);
        if (this.aztg == null) {
            return;
        }
        izj izj2 = (izj)this.aswb.asvw.get(this.aztg);
        nkh nkh2 = SFEnchantRecipeCatalog.aag((izm)this.aztf);
        if (nkh2 == null) {
            if (izj2 != null) {
                izj2.bew(true);
            }
            return;
        }
        if (izj2 == null) {
            izj2 = new izj(this.aswb);
            ((kzy)this.aztg).aal(izj2);
            this.aswb.asvw.put(this.aztg, izj2);
        }
        izj2.aag(nkh2);
        izj2.bbl(SFEnchantRecipeCatalog.aai((izm)this.aztf));
        izj2.bew(false);
        int n9 = ((kzy)this.aztg).ovu();
        int n10 = Math.max(1, ((kzy)this.aztg).prs() - 16 - 4);
        izj2.aaj(n10, Math.max(0, (n9 - 16) / 2), 16, 16);
    }

    protected SFColorRGBA aaa(izm izm2, String string, int n, int n2, SFColorRGBA sFColorRGBA) {
        boolean bl;
        if (this.aswb.asvx == null || izm2 == null) {
            return sFColorRGBA;
        }
        boolean bl2 = izm2.nqx() ? !this.aswb.aac(izm2) : (bl = izm2.aswd != null && !this.aswb.aab(izm2));
        if (bl) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.aswb.asvt.annr.amqy);
        }
        return sFColorRGBA;
    }
}

