// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class pzp
implements cxs {
    @Override
    public void aaa(cxn cxn2, hbd hbd2) {
        cxn2.aat(hbd2.mvx, "Leaving Dawnshore is permanent - you can never return. Use the portal again within 30 seconds to depart for your racial capital.");
        cxn2.aac(hbd2);
    }

    @Override
    public boolean aab(cxn cxn2, hbd hbd2) {
        if (hbd2.mvx == null) {
            return false;
        }
        cxn2.bpa(hbd2.mvx);
        return true;
    }
}

