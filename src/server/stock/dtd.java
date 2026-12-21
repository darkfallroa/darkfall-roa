// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dtd {
    public gbp oL(int n2) {
        switch (n2) {
            case 23041: {
                return new fyj();
            }
            case 23042: {
                return new kem();
            }
            case 23043: {
                return new ecc();
            }
            case 23044: {
                return new dpa();
            }
            case 23045: {
                return new ayn();
            }
            case 23046: {
                return new aby();
            }
            case 23047: {
                return new nt();
            }
        }
        assert (false) : "Unknown messagetypes: " + n2;
        return null;
    }
}

