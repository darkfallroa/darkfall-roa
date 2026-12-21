// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gbf {
    public gbe cqa(int n) {
        gbe gbe2 = null;
        switch (n) {
            case 5377: {
                gbe2 = new gbd();
                break;
            }
            case 5378: {
                gbe2 = new gbg();
                break;
            }
            case 5379: {
                gbe2 = new gbh();
                break;
            }
            case 5380: {
                gbe2 = new gbi();
                break;
            }
            default: {
                nhv.aav(5, "SFModifierMessageFactory", "createModifierMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return gbe2;
    }
}

