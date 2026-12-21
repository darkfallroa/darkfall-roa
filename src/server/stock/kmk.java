// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kmk {
    public klb Hy(int n2) {
        klb klb2 = null;
        switch (n2) {
            case 5377: {
                klb2 = new knr();
                break;
            }
            case 5378: {
                klb2 = new fwk();
                break;
            }
            case 5379: {
                klb2 = new hgs();
                break;
            }
            case 5380: {
                klb2 = new ecs();
                break;
            }
            default: {
                dkh.c(5, "SFModifierMessageFactory", "createModifierMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return klb2;
    }
}

