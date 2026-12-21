// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;

public class kyk {
    public kot bZ(int n2, int n3) {
        kot kot2 = null;
        ajo ajo2 = eg.cG();
        switch (n2) {
            case 2: {
                kot2 = new hkp();
                break;
            }
            case 27: {
                kot2 = new jyf();
                break;
            }
            case 28: {
                kot2 = new iqt();
                break;
            }
            case 29: {
                kot2 = new did();
                break;
            }
            case 30: {
                kot2 = new bod();
                break;
            }
            case 7: {
                kot2 = new hhq();
                break;
            }
            case 14: {
                kot2 = new lja();
                break;
            }
            case 11: {
                kot2 = new fos();
                break;
            }
            case 12: {
                kot2 = new cod();
                break;
            }
            case 50: {
                kot2 = new afy();
                break;
            }
            case 51: {
                kot2 = new acm();
                break;
            }
            case 116: {
                kot2 = new kto();
                break;
            }
            case 123: {
                kot2 = new cta();
                break;
            }
            case 117: {
                kot2 = new xo();
                break;
            }
            case 118: {
                kot2 = new ibe();
                break;
            }
            case 217: {
                kot2 = new gcw();
                break;
            }
            case 219: {
                kot2 = new hkd();
                break;
            }
            case 216: {
                kot2 = new gz();
                break;
            }
            case 218: {
                kot2 = new hul();
                break;
            }
            case 21: {
                kot2 = new cwt();
                break;
            }
            case 22: {
                kot2 = new fno();
                break;
            }
            case 301: {
                kot2 = new ljk();
                break;
            }
            case 34: {
                kot2 = new lg();
                break;
            }
            case 125: {
                kot2 = new cqh();
                break;
            }
            case 220: {
                kot2 = new bja();
                break;
            }
            case 38: {
                kot2 = new jcp();
                break;
            }
            case 39: {
                kot2 = new lbo();
                break;
            }
            case 126: {
                kot2 = new ioy();
                break;
            }
            case 221: {
                kot2 = new jtm();
                break;
            }
            case 127: {
                kot2 = new kha();
                break;
            }
            case 222: {
                kot2 = new ecz();
                break;
            }
            case 129: {
                kot2 = new cwu();
                break;
            }
            case 224: {
                kot2 = new ahc();
                break;
            }
            case 225: {
                kot2 = new hga();
                break;
            }
            default: {
                dkh.c(5, "SFModulePipeFactory", "requestPipe() Invalid pipetype provided: " + n2);
                assert (false);
                return null;
            }
        }
        kot2.setDirection(n3);
        kot2.c(ajo2);
        return kot2;
    }

    public boolean a(jcb jcb2, int n2) {
        if (n2 == 2) {
            return true;
        }
        Integer n3 = new Integer(n2);
        Integer n4 = new Integer(jcb2.getLevel());
        Map map2 = jcb2.bOt();
        List list = (List)map2.get(n4);
        if (list == null) {
            dkh.c(5, "spenefett.gamelogic.pipe.SFModulePipeFactory", "moduleAcceptPipe() : Module [" + jcb2.getName() + "] has no List for this module lvl!");
            return false;
        }
        Integer n5 = null;
        boolean bl2 = false;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            n5 = (Integer)list.get(i2);
            if (!n5.equals(n3)) continue;
            bl2 = true;
        }
        if (!bl2) {
            dkh.c(5, "spenefett.gamelogic.pipe.SFModulePipeFactory", "moduleAcceptPipe() : InModule [" + jcb2.getName() + "] does not accept PipeType [" + n3 + "] at lvl [" + n4 + "] !");
            return false;
        }
        return true;
    }

    public void f(kot kot2) {
    }
}

