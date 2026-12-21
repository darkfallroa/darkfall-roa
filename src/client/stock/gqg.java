// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gqg {
    public gqf cth(int n) {
        gqf gqf2 = null;
        switch (n) {
            case 6913: {
                gqf2 = new gqb();
                break;
            }
            case 6914: {
                gqf2 = new gqe();
                break;
            }
            case 6915: {
                gqf2 = new gqd();
                break;
            }
            case 6916: {
                gqf2 = new gqc();
                break;
            }
            case 6917: {
                gqf2 = new gqk();
                break;
            }
            case 6918: {
                gqf2 = new gqh();
                break;
            }
            case 6919: {
                gqf2 = new gqi();
                break;
            }
            default: {
                nhv.aav(5, "SFShaderMessageFactory", "createShaderMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return gqf2;
    }
}

