// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gpv {
    public gpu csw(int n) {
        gpu gpu2 = null;
        switch (n) {
            case 7681: {
                gpu2 = new gpq();
                break;
            }
            case 7682: {
                gpu2 = new gpr();
                break;
            }
            case 7683: {
                gpu2 = new gpo();
                break;
            }
            case 7684: {
                gpu2 = new gpp();
                break;
            }
            case 7685: {
                gpu2 = new gpw();
                break;
            }
            case 7686: {
                gpu2 = new gps();
                break;
            }
            case 7688: {
                gpu2 = new gpt();
                break;
            }
            case 7689: {
                gpu2 = new gpx();
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getName(), "createMessage() :  Invalid messagetype provided: " + n);
                return null;
            }
        }
        return gpu2;
    }
}

