// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cfl {
    public kp lm(int n2) {
        kp kp2 = null;
        switch (n2) {
            case 513: {
                kp2 = new jkg();
                break;
            }
            case 514: {
                kp2 = new fnh();
                break;
            }
            case 515: {
                kp2 = new jdp();
                break;
            }
            case 516: {
                kp2 = new pm();
                break;
            }
            case 517: {
                kp2 = new agm();
                break;
            }
            case 518: {
                kp2 = new kdj();
                break;
            }
            case 519: {
                kp2 = new eoh();
                break;
            }
            case 520: {
                kp2 = new bdi();
                break;
            }
            case 522: {
                kp2 = new bes();
                break;
            }
            case 521: {
                kp2 = new ev();
                break;
            }
            case 523: {
                kp2 = new mcr();
                break;
            }
            default: {
                dkh.c(5, "SFSensorMessageFactory", "createSensorMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return kp2;
    }
}

