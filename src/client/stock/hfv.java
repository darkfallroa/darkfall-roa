// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hfv {
    public hfu cvg(int n) {
        hfu hfu2 = null;
        switch (n) {
            case 8193: {
                hfu2 = new hfo();
                break;
            }
            case 8194: {
                hfu2 = new hfs();
                break;
            }
            case 8195: {
                hfu2 = new hfq();
                break;
            }
            case 8196: {
                hfu2 = new hfr();
                break;
            }
            case 8197: {
                hfu2 = new hfw();
                break;
            }
            case 8198: {
                hfu2 = new hfx();
                break;
            }
            case 8199: {
                hfu2 = new hfp();
                break;
            }
            case 8200: {
                hfu2 = new hft();
                break;
            }
            default: {
                nhv.aav(5, "SFWiretapMessageFactory", "createWiretapMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return hfu2;
    }
}

