// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fie
extends kgj {
    public fie(SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        super(sFGUID, sFGUID2, n2, true);
    }

    @Override
    public void initialize() {
        this.cat();
        super.initialize();
    }

    @Override
    protected void a(kpu kpu2) {
        Boolean bl2;
        kcj kcj2 = kpu2.kGu;
        if (kcj2 == null) {
            assert (false);
            return;
        }
        switch (kcj2.Type) {
            case 5: 
            case 6: 
            case 7: {
                bl2 = true;
                break;
            }
            case 9: {
                bl2 = false;
                break;
            }
            default: {
                bl2 = null;
            }
        }
        if (bl2 == null) {
            return;
        }
        this.a(new lve(bl2, this.Nr, this.Np));
    }
}

