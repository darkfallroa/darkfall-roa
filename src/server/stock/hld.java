// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hld {
    public luw zI(int n2) {
        luw luw2 = null;
        switch (n2) {
            case 10497: {
                luw2 = new din();
                break;
            }
            case 10498: {
                luw2 = new tv();
                break;
            }
            case 10499: {
                luw2 = new dga();
                break;
            }
            default: {
                dkh.c(5, "SFWebMessageFactory", "createUpdateMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return luw2;
    }
}

