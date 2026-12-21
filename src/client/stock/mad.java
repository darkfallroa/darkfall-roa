// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class mad {
    public SFMiddlewareMessage dme(int n) {
        SFMiddlewareMessage sFMiddlewareMessage = null;
        switch (n) {
            case 257: {
                sFMiddlewareMessage = new mag();
                break;
            }
            case 258: {
                sFMiddlewareMessage = new lzu();
                break;
            }
            case 259: {
                sFMiddlewareMessage = new mam();
                break;
            }
            case 260: {
                sFMiddlewareMessage = new man();
                break;
            }
            case 261: {
                sFMiddlewareMessage = new mat();
                break;
            }
            case 262: {
                sFMiddlewareMessage = new lzp();
                break;
            }
            case 263: {
                sFMiddlewareMessage = new lzq();
                break;
            }
            case 264: {
                sFMiddlewareMessage = new lzr();
                break;
            }
            case 513: {
                sFMiddlewareMessage = new mak();
                break;
            }
            case 514: {
                sFMiddlewareMessage = new mal();
                break;
            }
            case 515: {
                sFMiddlewareMessage = new mah();
                break;
            }
            case 516: {
                sFMiddlewareMessage = new mai();
                break;
            }
            case 265: {
                sFMiddlewareMessage = new lzs();
                break;
            }
            case 266: {
                sFMiddlewareMessage = new lzw();
                break;
            }
            case 267: {
                sFMiddlewareMessage = new lzx();
                break;
            }
            case 268: {
                sFMiddlewareMessage = new lzv();
                break;
            }
            case 269: {
                sFMiddlewareMessage = new mao();
                break;
            }
            case 283: {
                sFMiddlewareMessage = new qov();
                break;
            }
            case 270: {
                sFMiddlewareMessage = new lzy();
                break;
            }
            case 271: {
                sFMiddlewareMessage = new lzz();
                break;
            }
            case 272: {
                sFMiddlewareMessage = new maa();
                break;
            }
            case 273: {
                sFMiddlewareMessage = new lzn();
                break;
            }
            case 274: {
                sFMiddlewareMessage = new lzo();
                break;
            }
            case 275: {
                sFMiddlewareMessage = new mar();
                break;
            }
            case 276: {
                sFMiddlewareMessage = new mas();
                break;
            }
            case 277: {
                sFMiddlewareMessage = new maq();
                break;
            }
            case 278: {
                sFMiddlewareMessage = new SFMiddlewareLogMessage();
                break;
            }
            case 279: {
                sFMiddlewareMessage = new map();
                break;
            }
            case 280: {
                sFMiddlewareMessage = new mab();
                break;
            }
            case 281: {
                sFMiddlewareMessage = new maf();
                break;
            }
            case 282: {
                sFMiddlewareMessage = new mac();
                break;
            }
            default: {
                nhv.aav(5, "SFMiddlewareMessageFactory", "createMiddlewareMessage() Invalid messagetype provided: " + n);
                assert (false);
                return null;
            }
        }
        return sFMiddlewareMessage;
    }
}

