// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class flc {
    public flb cnr(int n) {
        flb flb2 = null;
        switch (n) {
            case 34305: {
                flb2 = new fla();
                break;
            }
            case 34306: {
                flb2 = new fkz();
                break;
            }
            default: {
                nhv.aav(5, "SFEffectModifierMessageFactory", "createEffectModifierMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return flb2;
    }
}

