// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFMessageGuiPersist;

public class fpv {
    public fpu cop(int n) {
        fpu fpu2 = null;
        switch (n) {
            case 2561: {
                fpu2 = new fqa();
                break;
            }
            case 2562: {
                fpu2 = new fqf();
                break;
            }
            case 2563: {
                fpu2 = new fqk();
                break;
            }
            case 2564: {
                fpu2 = new fpq();
                break;
            }
            case 2565: {
                fpu2 = new fpx();
                break;
            }
            case 2566: {
                fpu2 = new fpr();
                break;
            }
            case 2567: {
                fpu2 = new fqh();
                break;
            }
            case 2568: {
                fpu2 = new fqi();
                break;
            }
            case 2569: {
                fpu2 = new fqj();
                break;
            }
            case 2570: {
                fpu2 = new fqg();
                break;
            }
            case 2571: {
                fpu2 = new SFGuiMarkerRequestMessage();
                break;
            }
            case 2572: {
                fpu2 = new fpt();
                break;
            }
            case 2573: {
                fpu2 = new SFMessageGuiPersist();
                break;
            }
            case 2574: {
                fpu2 = new fpz();
                break;
            }
            case 2575: {
                fpu2 = new fpy();
                break;
            }
            case 2576: {
                fpu2 = new fpm();
                break;
            }
            case 2577: {
                fpu2 = new fqb();
                break;
            }
            case 2584: {
                fpu2 = new fqe();
                break;
            }
            case 2578: {
                fpu2 = new fqc();
                break;
            }
            case 2579: {
                fpu2 = new fpl();
                break;
            }
            case 2586: {
                fpu2 = new fpo();
                break;
            }
            case 2580: {
                fpu2 = new fqd();
                break;
            }
            case 2582: {
                fpu2 = new fpn();
                break;
            }
            case 2583: {
                fpu2 = new fpw();
                break;
            }
            case 2585: {
                fpu2 = new fpp();
                break;
            }
            case 2581: {
                fpu2 = new fps();
                break;
            }
            default: {
                nhv.aav(5, "SFGuiMessageFactory", "createGuiMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return fpu2;
    }
}

