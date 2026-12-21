// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class fop {
    private dkh Ua = dkh.aqz();

    public SFMessageBase tV(int n2) {
        jjp jjp2 = null;
        switch (n2) {
            case 11521: {
                jjp2 = new iqx();
                break;
            }
            case 11522: {
                jjp2 = new bvh();
                break;
            }
            case 11523: {
                jjp2 = new ipl();
                break;
            }
            case 11526: {
                jjp2 = new anh();
                break;
            }
            case 11527: {
                jjp2 = new fmo();
                break;
            }
            case 11528: {
                jjp2 = new klu();
                break;
            }
            case 11529: {
                jjp2 = new lax();
                break;
            }
            case 11530: {
                jjp2 = new hfj();
                break;
            }
            case 11531: {
                jjp2 = new gtu();
                break;
            }
            case 11532: {
                jjp2 = new kjy();
                break;
            }
            case 11533: {
                jjp2 = new fbh();
                break;
            }
            case 11534: {
                jjp2 = new jge();
                break;
            }
            case 11535: {
                jjp2 = new bad();
                break;
            }
            case 11536: {
                jjp2 = new awv();
                break;
            }
            case 11537: {
                jjp2 = new fkz();
                break;
            }
            case 11538: {
                jjp2 = new bs();
                break;
            }
            default: {
                dkh.c(5, "SFIOMessageFactory", "createIOMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return jjp2;
    }
}

