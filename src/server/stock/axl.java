// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class axl {
    private int bol = 0;
    private Map bom = kvs.cgz();

    public axl(int n2) {
        this.bol = n2;
    }

    public void F(int n2, int n3) {
        hmv hmv2 = (hmv)this.bom.get(n2);
        if (hmv2 == null) {
            hmv2 = new hmv(this, null);
            this.bom.put(n2, hmv2);
        }
        hmv2.zP(n3);
    }

    public float gu(int n2) {
        hmv hmv2 = (hmv)this.bom.get(n2);
        if (hmv2 == null) {
            return 0.0f;
        }
        return hmv2.bsC();
    }

    static /* synthetic */ int a(axl axl2) {
        return axl2.bol;
    }
}

