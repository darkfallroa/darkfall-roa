// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fqp {
    public fqo cot(int n) {
        fqo fqo2 = null;
        switch (n) {
            case 8449: {
                fqo2 = new fql();
                break;
            }
            case 8450: {
                fqo2 = new fqq();
                break;
            }
            case 8451: {
                fqo2 = new fqm();
                break;
            }
            case 8452: {
                fqo2 = new fqn();
                break;
            }
            default: {
                nhv.aav(5, "SFGunMessageFactory", "createGunMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return fqo2;
    }
}

