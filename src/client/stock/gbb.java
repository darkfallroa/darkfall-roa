// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gbb {
    public gba cpz(int n) {
        gbc gbc2 = null;
        switch (n) {
            case 14081: {
                gbc2 = new gbc();
                break;
            }
            default: {
                nhv.aav(5, "SFMissileMessageFactory", "createMissileMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return gbc2;
    }
}

