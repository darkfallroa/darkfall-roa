// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hdi {
    public hdh cuy(int n) {
        hdh hdh2 = null;
        switch (n) {
            case 11265: {
                hdh2 = new hdj();
                break;
            }
            case 11266: {
                hdh2 = new hdk();
                break;
            }
            default: {
                nhv.aav(5, "SFTransactionMessageFactory", "createTransactionMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return hdh2;
    }
}

