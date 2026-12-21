// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bgl
extends bgn {
    public bgl(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        super(sFGUID, sFGUID2, n, true);
    }

    @Override
    public void initialize() {
        this.dqc();
        super.initialize();
    }

    @Override
    protected void aaa(fme fme2) {
        bse bse2 = fme2.ahsd;
        if (bse2 == null) {
            assert (false);
            return;
        }
        Boolean bl = switch (bse2.Type) {
            case 5, 6, 7 -> true;
            case 9 -> false;
            default -> null;
        };
        if (bl == null) {
            return;
        }
        this.aab(new bft(bl, this.jje, this.izn));
    }
}

