// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jjv
extends cos {
    private fdx jGR = new fdx();
    private hgm jGS = new hgm();
    private ly jGT = new ly();
    private csu jGU = new csu();
    private bb jGV = new bb();
    private gbs jGW = new gbs();
    private gqb jGX = new gqb();
    private ui jGY = new ui();
    private cgb jGZ = new cgb();
    private eze jHa = new eze();
    private bkg jHb = new bkg();
    private hod jHc = new hod();
    private atk jHd = new atk();
    private cwi jHe = new cwi();
    private gkq jHf = new gkq();
    private jiy jHg = new jiy();

    public jad uk(int n2) {
        jad jad2 = null;
        switch ((n2 & 0xFFF00) >> 8) {
            case 1: {
                jad2 = this.jHb.aQ(n2);
                break;
            }
            case 2: {
                jad2 = this.jHc.aQ(n2);
                break;
            }
            case 3: {
                jad2 = this.jHa.aQ(n2);
                break;
            }
            case 4: {
                jad2 = this.jGX.aQ(n2);
                break;
            }
            case 5: {
                jad2 = this.jGT.aQ(n2);
                break;
            }
            case 6: {
                jad2 = this.jGW.aQ(n2);
                break;
            }
            case 7: {
                jad2 = this.jGR.sJ(n2);
                break;
            }
            case 8: {
                jad2 = this.jGU.ml(n2);
                break;
            }
            case 9: {
                jad2 = this.jHe.mF(n2);
                break;
            }
            case 10: {
                jad2 = this.jGY.ce(n2);
                break;
            }
            case 11: {
                jad2 = this.jGV.k(n2);
                break;
            }
            case 12: {
                jad2 = this.jGS.zi(n2);
                break;
            }
            case 13: {
                jad2 = this.jGZ.lq(n2);
                break;
            }
            case 14: {
                jad2 = this.jHd.fP(n2);
                break;
            }
            case 15: {
                jad2 = this.jHf.ws(n2);
                break;
            }
            case 16: {
                jad2 = this.jHg.Fo(n2);
                break;
            }
            default: {
                dkh.c(5, "SFEngineRequestFactory", "createRequest() Unsuported RequestType = " + n2);
                assert (false);
                break;
            }
        }
        if (jad2 == null) {
            assert (false);
            dkh.c(5, this.getClass().getSimpleName(), "createRequest() : Request is null for Type = " + n2);
            return null;
        }
        SFGUID sFGUID = this.ais();
        jad2.setGUID(sFGUID);
        return jad2;
    }
}

