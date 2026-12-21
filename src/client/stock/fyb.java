// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.io.SFIOLoadResponseMessage;
import spenefett.gamelogic.message.io.SFIOTextFileLoadResponseMessage;

public class fyb {
    private nhv ajf = nhv.sgx();

    public SFMessageBase cpj(int n) {
        fya fya2 = null;
        switch (n) {
            case 11521: {
                fya2 = new fxx();
                break;
            }
            case 11522: {
                fya2 = new fyd();
                break;
            }
            case 11523: {
                fya2 = new fxt();
                break;
            }
            case 11526: {
                fya2 = new fyi();
                break;
            }
            case 11527: {
                fya2 = new fyh();
                break;
            }
            case 11528: {
                fya2 = new fyf();
                break;
            }
            case 11529: {
                fya2 = new fyg();
                break;
            }
            case 11530: {
                fya2 = new fxw();
                break;
            }
            case 11531: {
                fya2 = new fyc();
                break;
            }
            case 11532: {
                fya2 = new fxy();
                break;
            }
            case 11533: {
                fya2 = new fxz();
                break;
            }
            case 11534: {
                fya2 = new fxu();
                break;
            }
            case 11535: {
                fya2 = new fxv();
                break;
            }
            case 11536: {
                fya2 = new fye();
                break;
            }
            case 11537: {
                fya2 = new SFIOTextFileLoadResponseMessage();
                break;
            }
            case 11538: {
                fya2 = new SFIOLoadResponseMessage();
                break;
            }
            default: {
                nhv.aav(5, "SFIOMessageFactory", "createIOMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return fya2;
    }
}

