// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jqj {
    public jsr FM(int n2) {
        jsr jsr2 = null;
        switch (n2) {
            case 20481: {
                jsr2 = new cdw();
                break;
            }
            case 20482: {
                jsr2 = new gbk();
                break;
            }
            case 20483: {
                jsr2 = new exx();
                break;
            }
            case 20484: {
                jsr2 = new hsu();
                break;
            }
            default: {
                dkh.c(5, "SFMovementMessageFactory", "createMovementMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return jsr2;
    }
}

