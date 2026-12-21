// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gww {
    public col xV(int n2) {
        col col2 = null;
        switch (n2) {
            case 4353: {
                col2 = new bbw();
                break;
            }
            case 4354: {
                col2 = new dzr();
                break;
            }
            case 4355: {
                col2 = new cju();
                break;
            }
            case 4356: {
                col2 = new bgw();
                break;
            }
            case 4357: {
                col2 = new idt();
                break;
            }
            case 4358: {
                col2 = new ci();
                break;
            }
            default: {
                dkh.c(5, "SFTimerMessageFactory", "createTimerMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return col2;
    }
}

