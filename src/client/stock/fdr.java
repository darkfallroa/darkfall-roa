// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fdr {
    public fdq clx(int n) {
        fdq fdq2 = null;
        switch (n) {
            case 9473: {
                nhv.aav(5, "SFCollectionMessageFactory", "createMessage() Can't create CollectionCreateMessage.");
                break;
            }
            case 9474: {
                fdq2 = new fdt();
                break;
            }
            case 9475: {
                fdq2 = new fdu();
                break;
            }
            case 9476: {
                fdq2 = new fds();
                break;
            }
            default: {
                nhv.aav(5, "SFCollectionMessageFactory", "createMessage() Unhandled messagetype provided: " + n);
                return null;
            }
        }
        return fdq2;
    }
}

