// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gnl {
    public lcp wL(int n2) {
        lcp lcp2 = null;
        switch (n2) {
            case 17153: {
                lcp2 = new nx();
                break;
            }
            case 17154: {
                lcp2 = new dbl();
                break;
            }
            default: {
                dkh.c(5, "SFTeamMessageFactory", "createTeamMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return lcp2;
    }
}

