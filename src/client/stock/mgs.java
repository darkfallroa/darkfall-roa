// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mgs
extends mfs {
    @Override
    public mfr doa(int n) {
        mgr mgr2 = null;
        switch (n) {
            case 1281: {
                mgr2 = new mgq();
                break;
            }
            case 1282: {
                mgr2 = new mgv();
                break;
            }
            case 1283: {
                mgr2 = new mgn();
                break;
            }
            case 1284: {
                mgr2 = new mgu();
                break;
            }
            case 1285: {
                mgr2 = new mgt();
                break;
            }
            case 1286: {
                mgr2 = new mgm();
                break;
            }
            case 1287: {
                mgr2 = new mgp();
                break;
            }
            case 1288: {
                mgr2 = new mgo();
                break;
            }
            default: {
                return null;
            }
        }
        return mgr2;
    }
}

