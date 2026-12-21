// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fyx {
    nhv ajf = nhv.sgx();

    public fyw cps(int n) {
        fyw fyw2 = null;
        switch (n) {
            case 1537: {
                fyw2 = new fyy();
                break;
            }
            case 1538: {
                fyw2 = new fyz();
                break;
            }
            case 1539: {
                fyw2 = new fyv();
                break;
            }
            default: {
                nhv.aav(5, "spenefett.gamelogic.message.light.SFLightMessageFactory", "createMessage() : Invalid messagetype provided [" + n + "]!");
            }
        }
        return fyw2;
    }
}

