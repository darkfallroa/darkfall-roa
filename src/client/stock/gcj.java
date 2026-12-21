// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gcj {
    public gci cqe(int n) {
        gci gci2 = null;
        switch (n) {
            case 20481: {
                gci2 = new gcf();
                break;
            }
            case 20482: {
                gci2 = new gch();
                break;
            }
            case 20483: {
                gci2 = new gck();
                break;
            }
            case 20484: {
                gci2 = new gcg();
                break;
            }
            default: {
                nhv.aav(5, "SFMovementMessageFactory", "createMovementMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return gci2;
    }
}

