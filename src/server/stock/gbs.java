// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gbs
extends epq {
    dkh Ua = dkh.aqz();

    @Override
    public jad aQ(int n2) {
        emy emy2 = null;
        switch (n2) {
            case 1537: {
                emy2 = new cyi();
                break;
            }
            case 1538: {
                emy2 = new bbg();
                break;
            }
            case 1540: {
                emy2 = new kyj();
                break;
            }
            case 1539: {
                emy2 = new iny();
                break;
            }
            case 1541: {
                emy2 = new iob();
                break;
            }
            default: {
                dkh.c(4, "SFLightRequestFactory", "createObject() : Cannot create unknown LightRequest: [" + n2 + "]");
                assert (false) : "Unknown lightrequest. Update factory.";
                break;
            }
        }
        return emy2;
    }
}

