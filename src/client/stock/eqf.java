// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eqf {
    public eqe cjd(int n) {
        eqe eqe2 = null;
        switch (n) {
            case 3073: {
                eqe2 = new epw();
                break;
            }
            case 3074: {
                eqe2 = new eqg();
                break;
            }
            case 3075: {
                eqe2 = new epx();
                break;
            }
            case 3076: {
                eqe2 = new epy();
                break;
            }
            case 3077: {
                eqe2 = new epz();
                break;
            }
            case 3078: {
                eqe2 = new eqa();
                break;
            }
            case 3079: {
                eqe2 = new eqb();
                break;
            }
            case 3080: {
                eqe2 = new eqd();
                break;
            }
            case 3081: {
                eqe2 = new eqc();
                break;
            }
            case 3082: {
                eqe2 = new eqh();
                break;
            }
            case 3083: {
                eqe2 = new eqi();
                break;
            }
            default: {
                nhv.aav(5, "SFBoatMessageFactory", "createBoatMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return eqe2;
    }
}

