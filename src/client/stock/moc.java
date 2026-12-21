// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class moc {
    public mfr dts(int n) {
        mob mob2 = null;
        switch (n) {
            case 3841: {
                mob2 = new mnw();
                break;
            }
            case 3842: {
                mob2 = new mnx();
                break;
            }
            case 3843: {
                mob2 = new moa();
                break;
            }
            case 3844: {
                mob2 = new mns();
                break;
            }
            case 3845: {
                mob2 = new mnt();
                break;
            }
            case 3846: {
                mob2 = new mny();
                break;
            }
            case 3847: {
                mob2 = new mnz();
                break;
            }
            case 3848: {
                mob2 = new mnv();
                break;
            }
            case 3849: {
                mob2 = new mnu();
                break;
            }
            default: {
                nhv.aav(5, "SFSystemRequestFactory", "createSystemRequest() Unknown SystemRequestType [" + n + "]");
                assert (false);
                break;
            }
        }
        return mob2;
    }
}

