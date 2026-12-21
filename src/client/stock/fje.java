// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fje {
    public fjd cnn(int n) {
        fjd fjd2 = null;
        switch (n) {
            case 23553: {
                fjd2 = new fiw();
                break;
            }
            case 23554: {
                fjd2 = new fix();
                break;
            }
            case 23555: {
                fjd2 = new fiy();
                break;
            }
            case 23556: {
                fjd2 = new fiz();
                break;
            }
            case 23557: {
                fjd2 = new fja();
                break;
            }
            case 23558: {
                fjd2 = new fjb();
                break;
            }
            case 23559: {
                fjd2 = new fjc();
                break;
            }
            case 23560: {
                fjd2 = new fjf();
                break;
            }
            case 23561: {
                fjd2 = new fjg();
                break;
            }
            case 23562: {
                fjd2 = new fjh();
                break;
            }
            default: {
                nhv.aav(5, "SFCreatureMessageFactory", "createCreatureMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return fjd2;
    }
}

