// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gmm
extends cos {
    public ayp wA(int n2) {
        SFGUID sFGUID;
        ayp ayp2 = null;
        switch (n2) {
            case 1: {
                ayp2 = new dps();
                break;
            }
            case 2: {
                ayp2 = new amn();
                break;
            }
            case 3: {
                ayp2 = new dur();
                break;
            }
            case 4: {
                ayp2 = new kim();
                break;
            }
            case 5: {
                ayp2 = new fbx();
                break;
            }
            case 6: {
                ayp2 = new jvy();
                break;
            }
            case 7: {
                ayp2 = new kpi();
                break;
            }
            case 8: {
                ayp2 = new hvj();
                break;
            }
            case 9: {
                ayp2 = new ghm();
                break;
            }
            case 10: {
                ayp2 = new gr();
                break;
            }
            case 11: {
                ayp2 = new fyz();
                break;
            }
            case 12: {
                ayp2 = new maf();
                break;
            }
            case 13: {
                ayp2 = new cvl();
                break;
            }
            case 14: {
                ayp2 = new ipi();
                break;
            }
            case 15: {
                ayp2 = new kos();
                break;
            }
            case 16: {
                ayp2 = new brf();
                break;
            }
            case 17: {
                ayp2 = new hlz();
                break;
            }
            default: {
                dkh.c(5, this.getClass().getName(), "createRenderRequest() : Unknown RenderRequestType [" + n2 + "] !");
                assert (false);
                return null;
            }
        }
        ayp2.pt = sFGUID = this.ais();
        return ayp2;
    }
}

