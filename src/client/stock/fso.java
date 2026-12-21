// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.input.SFMessageInputBindResponse;

public class fso {
    public fsn cox(int n) {
        fsn fsn2 = null;
        switch (n) {
            case 2817: {
                fsn2 = new fsj();
                break;
            }
            case 2818: {
                fsn2 = new fsk();
                break;
            }
            case 2819: {
                fsn2 = new fsl();
                break;
            }
            case 2820: {
                fsn2 = new fsm();
                break;
            }
            case 2822: {
                fsn2 = new fsp();
                break;
            }
            case 2823: {
                fsn2 = new fsq();
                break;
            }
            case 2824: {
                fsn2 = new fsr();
                break;
            }
            case 2825: {
                fsn2 = new fss();
                break;
            }
            case 2826: {
                fsn2 = new fsu();
                break;
            }
            case 2827: {
                fsn2 = new fsv();
                break;
            }
            case 2828: {
                fsn2 = new fsw();
                break;
            }
            case 2829: {
                fsn2 = new fsx();
                break;
            }
            case 2830: {
                fsn2 = new fsy();
                break;
            }
            case 2831: {
                fsn2 = new fsz();
                break;
            }
            case 2832: {
                fsn2 = new fta();
                break;
            }
            case 2833: {
                fsn2 = new ftb();
                break;
            }
            case 2834: {
                fsn2 = new ftc();
                break;
            }
            case 2835: {
                fsn2 = new ftd();
                break;
            }
            case 2836: {
                fsn2 = new fte();
                break;
            }
            case 2837: {
                fsn2 = new ftf();
                break;
            }
            case 2838: {
                fsn2 = new fth();
                break;
            }
            case 2839: {
                fsn2 = new ftg();
                break;
            }
            case 2840: {
                fsn2 = new fst();
                break;
            }
            case 2841: {
                fsn2 = new SFMessageInputBindResponse();
                break;
            }
            default: {
                nhv.aav(5, "SFInputMessageFactory", "createInputMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        assert (fsn2.kor() == n);
        return fsn2;
    }
}

