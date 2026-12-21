// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;

public class fld {
    public static final xr bK = xr.Xf;
    private final grc eoR;
    private final HashMap ggA = new HashMap();
    private final int ggB;

    public fld(grc grc2, int n2) {
        this.eoR = grc2;
        this.ggB = n2;
    }

    public void dispose() {
        for (dto dto2 : this.ggA.values()) {
            dto2.cleanup();
        }
    }

    public final dto e(dhe dhe2) {
        dto dto2 = (dto)this.ggA.get(dhe2);
        if (dto2 == null) {
            if (this.ggA.size() >= this.ggB) {
                // empty if block
            }
            dto2 = new dto(this.eoR.aHz, null);
            dto2.setName(dhe2.era);
            dto2.setSize(dhe2.erb);
            dto2.oO(dhe2.erc);
            dto2.setItalic(dhe2.erd);
            this.ggA.put(dhe2, dto2);
        }
        return dto2;
    }
}

