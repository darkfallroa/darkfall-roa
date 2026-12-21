// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gxz {
    public cbx yf(int n2) {
        cbx cbx2 = null;
        switch (n2) {
            case 11265: {
                cbx2 = new jef();
                break;
            }
            case 11266: {
                cbx2 = new irc();
                break;
            }
            default: {
                dkh.c(5, "SFTransactionMessageFactory", "createTransactionMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return cbx2;
    }
}

