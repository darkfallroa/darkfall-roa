// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bsm {
    public eol jd(int n2) {
        eol eol2 = null;
        switch (n2) {
            case 7681: {
                eol2 = new hvu();
                break;
            }
            case 7682: {
                eol2 = new fyx();
                break;
            }
            case 7683: {
                eol2 = new dob();
                break;
            }
            case 7684: {
                eol2 = new khi();
                break;
            }
            case 7685: {
                eol2 = new jkq();
                break;
            }
            case 7686: {
                eol2 = new aey();
                break;
            }
            case 7688: {
                eol2 = new gfw();
                break;
            }
            default: {
                dkh.c(5, this.getClass().getName(), "createMessage() :  Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return eol2;
    }
}

