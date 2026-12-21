// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gbk {
    public gbj cqb(int n) {
        gbj gbj2 = null;
        switch (n) {
            case 28673: {
                gbj2 = new gbl();
                break;
            }
            case 28674: {
                gbj2 = new gbm();
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getName(), "createMessage() :  Invalid messagetype provided: " + n);
                return null;
            }
        }
        return gbj2;
    }
}

