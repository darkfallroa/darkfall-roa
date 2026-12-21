// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ikf {
    public ehq CX(int n2) {
        ehq ehq2 = null;
        switch (n2) {
            case 12545: {
                ehq2 = new sg();
                break;
            }
            case 12546: {
                ehq2 = new htf();
                break;
            }
            case 12547: {
                ehq2 = new knj();
                break;
            }
            case 12548: {
                ehq2 = new kpu();
                break;
            }
            default: {
                dkh.c(5, "SFEventMessageFactory", "createEventMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return ehq2;
    }
}

