// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;

public class mda {
    public mcz ajk(int n, int n2) {
        mcz mcz2 = null;
        ngg ngg2 = ngh.sfl();
        switch (n) {
            case 2: {
                mcz2 = new mcy();
                break;
            }
            case 27: {
                mcz2 = new mek();
                break;
            }
            case 28: {
                mcz2 = new mej();
                break;
            }
            case 29: {
                mcz2 = new mel();
                break;
            }
            case 30: {
                mcz2 = new mee();
                break;
            }
            case 7: {
                mcz2 = new meb();
                break;
            }
            case 14: {
                mcz2 = new mea();
                break;
            }
            case 11: {
                mcz2 = new mem();
                break;
            }
            case 12: {
                mcz2 = new meg();
                break;
            }
            case 50: {
                mcz2 = new meh();
                break;
            }
            case 51: {
                mcz2 = new mei();
                break;
            }
            case 116: {
                mcz2 = new mdj();
                break;
            }
            case 123: {
                mcz2 = new mdc();
                break;
            }
            case 117: {
                mcz2 = new mdg();
                break;
            }
            case 118: {
                mcz2 = new mdh();
                break;
            }
            case 217: {
                mcz2 = new mdq();
                break;
            }
            case 219: {
                mcz2 = new mdr();
                break;
            }
            case 216: {
                mcz2 = new mdt();
                break;
            }
            case 218: {
                mcz2 = new mdl();
                break;
            }
            case 21: {
                mcz2 = new mdy();
                break;
            }
            case 22: {
                mcz2 = new mef();
                break;
            }
            case 301: {
                mcz2 = new men();
                break;
            }
            case 34: {
                mcz2 = new mdz();
                break;
            }
            case 125: {
                mcz2 = new mdi();
                break;
            }
            case 220: {
                mcz2 = new mds();
                break;
            }
            case 38: {
                mcz2 = new mec();
                break;
            }
            case 39: {
                mcz2 = new med();
                break;
            }
            case 126: {
                mcz2 = new mdf();
                break;
            }
            case 221: {
                mcz2 = new mdp();
                break;
            }
            case 127: {
                mcz2 = new mdk();
                break;
            }
            case 222: {
                mcz2 = new mdu();
                break;
            }
            case 129: {
                mcz2 = new mde();
                break;
            }
            case 224: {
                mcz2 = new mdn();
                break;
            }
            case 225: {
                mcz2 = new mdo();
                break;
            }
            default: {
                nhv.aav(5, "SFModulePipeFactory", "requestPipe() Invalid pipetype provided: " + n);
                assert (false);
                return null;
            }
        }
        mcz2.dmi(n2);
        mcz2.aag(ngg2);
        return mcz2;
    }

    public boolean aaa(maw maw2, int n) {
        if (n == 2) {
            return true;
        }
        Integer n2 = new Integer(n);
        Integer n3 = new Integer(maw2.kec());
        Map map2 = maw2.qrs();
        List list = (List)map2.get(n3);
        if (list == null) {
            nhv.aav(5, "spenefett.gamelogic.pipe.SFModulePipeFactory", "moduleAcceptPipe() : Module [" + maw2.getName() + "] has no List for this module lvl!");
            return false;
        }
        Integer n4 = null;
        boolean bl = false;
        for (int i = 0; i < list.size(); ++i) {
            n4 = (Integer)list.get(i);
            if (!n4.equals(n2)) continue;
            bl = true;
        }
        if (!bl) {
            nhv.aav(5, "spenefett.gamelogic.pipe.SFModulePipeFactory", "moduleAcceptPipe() : InModule [" + maw2.getName() + "] does not accept PipeType [" + n2 + "] at lvl [" + n3 + "] !");
            return false;
        }
        return true;
    }

    public void aae(mcz mcz2) {
    }
}

