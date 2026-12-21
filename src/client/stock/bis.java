// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;

class bis
implements ndf {
    final /* synthetic */ bim jrs;

    bis(bim bim2) {
        this.jrs = bim2;
    }

    public void aaa(etu etu2) {
        Set set2 = this.jrs.jrl.keySet();
        String[] stringArray = new String[set2.size()];
        set2.toArray(stringArray);
        etv etv2 = (etv)this.jrs.aaf(2320, etu2.aej());
        etv2.agbc = stringArray;
        this.jrs.aaa(etv2);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((etu)object);
    }
}

