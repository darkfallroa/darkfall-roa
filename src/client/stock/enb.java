// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class enb {
    public ena cid(int n) {
        ena ena2;
        switch (n) {
            case 30218: {
                ena2 = new emr();
                break;
            }
            case 30219: {
                ena2 = new ems();
                break;
            }
            case 30216: {
                ena2 = new emt();
                break;
            }
            case 30217: {
                ena2 = new emu();
                break;
            }
            case 30213: {
                ena2 = new emv();
                break;
            }
            case 30209: {
                ena2 = new emw();
                break;
            }
            case 30210: {
                ena2 = new emx();
                break;
            }
            case 30214: {
                ena2 = new emy();
                break;
            }
            case 30215: {
                ena2 = new emz();
                break;
            }
            case 30211: {
                ena2 = new enc();
                break;
            }
            case 30212: {
                ena2 = new end();
                break;
            }
            default: {
                nhv.aav(5, "SFAllianceMessageFactory", "createClanAllianceMessage() Invalid message type: " + n);
                return null;
            }
        }
        return ena2;
    }
}

