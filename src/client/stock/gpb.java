// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gpb {
    public gpa csv(int n) {
        gpa gpa2 = null;
        switch (n) {
            case 513: {
                gpa2 = new goy();
                break;
            }
            case 514: {
                gpa2 = new goz();
                break;
            }
            case 515: {
                gpa2 = new gpl();
                break;
            }
            case 516: {
                gpa2 = new gpm();
                break;
            }
            case 517: {
                gpa2 = new gpn();
                break;
            }
            case 518: {
                gpa2 = new gpf();
                break;
            }
            case 519: {
                gpa2 = new gpg();
                break;
            }
            case 520: {
                gpa2 = new gph();
                break;
            }
            case 522: {
                gpa2 = new gpd();
                break;
            }
            case 521: {
                gpa2 = new gpc();
                break;
            }
            case 523: {
                gpa2 = new gox();
                break;
            }
            case 524: {
                gpa2 = new gpk();
                break;
            }
            case 525: {
                gpa2 = new gpj();
                break;
            }
            case 526: {
                gpa2 = new gpi();
                break;
            }
            case 527: {
                gpa2 = new gpe();
                break;
            }
            default: {
                nhv.aav(5, "SFSensorMessageFactory", "createSensorMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return gpa2;
    }
}

