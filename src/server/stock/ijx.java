// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ijx {
    public ats CW(int n2) {
        ats ats2 = null;
        switch (n2) {
            case 23553: {
                ats2 = new asm();
                break;
            }
            case 23554: {
                ats2 = new edc();
                break;
            }
            case 23555: {
                ats2 = new ijo();
                break;
            }
            case 23556: {
                ats2 = new hpk();
                break;
            }
            case 23557: {
                ats2 = new asz();
                break;
            }
            case 23558: {
                ats2 = new qf();
                break;
            }
            case 23559: {
                ats2 = new hcd();
                break;
            }
            case 23560: {
                ats2 = new gqo();
                break;
            }
            case 23561: {
                ats2 = new kur();
                break;
            }
            case 23562: {
                ats2 = new axb();
                break;
            }
            default: {
                dkh.c(5, "SFCreatureMessageFactory", "createCreatureMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return ats2;
    }
}

