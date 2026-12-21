// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mfq
extends niz {
    private mie bjuu = new mie();
    private mgf bjuv = new mgf();
    private mgs bjuw = new mgs();
    private mhd bjux = new mhd();
    private mhk bjuy = new mhk();
    private mio bjuz = new mio();
    private mjf bjva = new mjf();
    private mjr bjvb = new mjr();
    private mko bjvc = new mko();
    private mll bjvd = new mll();
    private mls bjve = new mls();
    private mng bjvf = new mng();
    private mnr bjvg = new mnr();
    private mpc bjvh = new mpc();
    private moc bjvi = new moc();
    private mon bjvj = new mon();

    public mfr atj(int n) {
        mfr mfr2 = null;
        switch ((n & 0xFFF00) >> 8) {
            case 1: {
                mfr2 = this.bjve.doa(n);
                break;
            }
            case 2: {
                mfr2 = this.bjvf.doa(n);
                break;
            }
            case 3: {
                mfr2 = this.bjvd.doa(n);
                break;
            }
            case 4: {
                mfr2 = this.bjva.doa(n);
                break;
            }
            case 5: {
                mfr2 = this.bjuw.doa(n);
                break;
            }
            case 6: {
                mfr2 = this.bjuz.doa(n);
                break;
            }
            case 7: {
                mfr2 = this.bjuu.dpx(n);
                break;
            }
            case 8: {
                mfr2 = this.bjux.dpj(n);
                break;
            }
            case 9: {
                mfr2 = this.bjvh.dty(n);
                break;
            }
            case 10: {
                mfr2 = this.bjvb.dqy(n);
                break;
            }
            case 11: {
                mfr2 = this.bjuy.dpm(n);
                break;
            }
            case 12: {
                mfr2 = this.bjuv.doi(n);
                break;
            }
            case 13: {
                mfr2 = this.bjvc.dri(n);
                break;
            }
            case 14: {
                mfr2 = this.bjvg.dtr(n);
                break;
            }
            case 15: {
                mfr2 = this.bjvi.dts(n);
                break;
            }
            case 16: {
                mfr2 = this.bjvj.dtv(n);
                break;
            }
            default: {
                nhv.aav(5, "SFEngineRequestFactory", "createRequest() Unsuported RequestType = " + n);
                assert (false);
                break;
            }
        }
        if (mfr2 == null) {
            assert (false);
            nhv.aav(5, this.getClass().getSimpleName(), "createRequest() : Request is null for Type = " + n);
            return null;
        }
        SFGUID sFGUID = this.sjb();
        mfr2.setGUID(sFGUID);
        return mfr2;
    }
}

