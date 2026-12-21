// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lya {
    public kof Ho(int n2) {
        kof kof2 = null;
        switch (n2) {
            case 3: {
                kof2 = new gqz();
                break;
            }
            case 5: 
            case 24: {
                kof2 = new izh();
                break;
            }
            case 6: {
                kof2 = new kof();
                break;
            }
            case 8: {
                kof2 = new afc();
                break;
            }
            case 9: {
                kof2 = new hyj();
                break;
            }
            case 10: {
                kof2 = new brk();
                break;
            }
            case 13: {
                assert (false);
                break;
            }
            case 25: {
                kof2 = new ezy();
                break;
            }
            case 26: {
                kof2 = new ljp();
                break;
            }
            case 33: {
                kof2 = new izm();
                break;
            }
            case 35: {
                kof2 = new gsb();
                break;
            }
            case 36: {
                kof2 = new bjs();
                break;
            }
            case 37: {
                kof2 = new abg();
                break;
            }
            case 38: {
                kof2 = new jxm();
                break;
            }
            case 47: {
                kof2 = new arf();
                break;
            }
            case 50: {
                kof2 = new kbh();
                break;
            }
            case 51: {
                kof2 = new drw();
                break;
            }
            case 54: {
                kof2 = new cnp();
                break;
            }
            case 55: {
                kof2 = new jua();
                break;
            }
            case 63: {
                kof2 = new hzz();
                kof2.setObjectType(63);
                break;
            }
            case 65: {
                kof2 = new inn();
                break;
            }
            case 66: {
                kof2 = new fxh();
                break;
            }
            case 67: {
                kof2 = new lvl();
                break;
            }
            case 127: {
                kof2 = new lbm();
                break;
            }
            case 72: {
                kof2 = new aof();
                break;
            }
            case 74: {
                kof2 = new lyr();
                break;
            }
            case 69: {
                kof2 = new esk();
                break;
            }
            case 57: {
                kof2 = new asd();
                break;
            }
            case 46: {
                kof2 = new fy();
                break;
            }
            default: {
                dkh.c(5, "SFObjectFactory", "createObject() Unable to create SFObject. Invalid ObjectType provided: " + n2);
            }
        }
        return kof2;
    }
}

