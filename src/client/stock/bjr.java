// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bjr
extends bja {
    private static final int kaq = 0;
    private static final int kar = 1;
    private static final int kas = 2;
    private static final int kat = 4;
    private static final int kau = 5;
    private static final int kav = 6;
    private static final int kaw = 7;
    private static final int kax = 8;
    private static final int kay = 9;
    private static final int kaz = 10;
    private static final int kba = 11;
    private static final int kbb = 12;
    private static final int kbc = 13;
    private static final int kbd = 14;
    private static final int kbe = 15;
    private static final int kbf = 16;
    private static final int kbg = 17;
    private static final int kbh = 18;
    private static final int kbi = 19;
    private static final int kbj = 20;
    private static final int kbk = 21;
    private static final int kbl = 22;
    private static final int kbm = 23;
    private static final int kbn = 24;
    private static final int kbo = 25;
    private static final int cbzs = 26;
    private static final int cbzt = 27;
    private static final int cbzu = 28;
    private static final int cdwb = 29;
    protected static final int kbp = 29;
    private static final SFChatCommandParameter[] kbq = new SFChatCommandParameter[]{new SFChatCommandParameter("filename", SFChatCommandParameter$TYPE.STRING, false, nfb.bqfz)};
    private static final SFChatCommandParameter[] kbr = new SFChatCommandParameter[]{new SFChatCommandParameter("toggle", SFChatCommandParameter$TYPE.BOOLEAN, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kbs = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] kbt = new SFChatCommandParameter[]{new SFChatCommandParameter("DENSITY", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kbu = new SFChatCommandParameter[]{new SFChatCommandParameter("X", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("Y", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("Z", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kbv = new SFChatCommandParameter[]{new SFChatCommandParameter("r", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("g", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("b", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kbw = new SFChatCommandParameter[]{new SFChatCommandParameter("FOG_END", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kbx = new SFChatCommandParameter[]{new SFChatCommandParameter("Foat Value", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kby = new SFChatCommandParameter[]{new SFChatCommandParameter("Percentage", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final dao[] kbz = new dao[0];
    public static final bbf kca = new bbf(bjr.class, bja.jtu, "ChatProxyRenderingEngine", kbz, null);
    private boolean Initialized;
    private float kcb = 0.05f;
    private float kcc = 1.0f;
    private SFGUID bdy;
    private SFGUID bdz;
    private SFGUID cbzv;
    private pzf cbzw;
    private SFGUID jva = null;
    private boolean cbzx;
    private boolean kcd;
    private SFGUID kce;
    private SFGUID bea;

    private void aaa(mqs mqs2) {
        nlg nlg2 = nfb.brar.aad(new nly("" + mqs2.kph()));
        this.aab(nlg2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 2321) {
            ett ett2 = (ett)sFMessageBase;
            if (ett2.jva != null) {
                this.jva = ett2.jva;
            }
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    private void bcr(float f) {
        if (this.jva == null) {
            this.aab(new nly("env_seastorm_server: no player server GUID yet - try again in a moment"));
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = f != 0.0f ? 74 : 75;
        this.MessageDelegator.abd(feg2);
        this.aab(new nly(f != 0.0f ? "Requested SERVER sea storm at your tile (ramps in over the next weather tick)" : "Requested SERVER sea storm OFF"));
    }

    public bjr() {
        super(kca);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 2, "env_rain", nfb.bqhv, kbt);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 8, "env_snow", nfb.bqhv, kbt);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 28, "env_seastorm", nfb.bqhv, kbt);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 29, "env_seastorm_server", nfb.bqhv, kbt);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 1, "env_fog_end", nfb.bqhv, kbw);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 9, "env_fog_start", nfb.bqhv, kbw);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 10, "env_ambient_multiplier", nfb.bqhv, kbw);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "env_sun", nfb.bqhv, kbs);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 7, "env_sun_rot", nfb.bqhv, kbu);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 4, "env_meteor_belt", nfb.bqhv, kbs);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 24, "env_wind_direction", nfb.bqhv, kbu);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 25, "env_wind_speed", nfb.bqhv, kbt);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 27, "env_sandstorm", nfb.bqhv, kbt);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 26, "env_season", nfb.bqhv, kbt);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 5, "env_stardome", nfb.bqhv, kbs);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 13, "env_cloud_color", nfb.bqhv, kbv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 14, "env_atmosphere_color", nfb.bqhv, kbv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 11, "env_cloud_cover", nfb.bqhv, kbx);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 12, "env_cloud_thickness", nfb.bqhv, kbx);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 15, "env_fog_color", nfb.bqhv, kbv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 16, "env_fog_density", nfb.bqhv, kbx);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 17, "env_sun_color", nfb.bqhv, kbv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 18, "env_moon_blue_rot", nfb.bqhv, kbu);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 19, "env_moon_red_rot", nfb.bqhv, kbu);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 20, "env_moon_ghost_rot", nfb.bqhv, kbu);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 6, "env_load", nfb.bqfy, kbq);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 21, "env_config", nfb.bqdp, kby);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 22, "env_enable", nfb.bqdp, kbr);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 23, "env_set", nfb.bqdp, kbq);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 256: {
                this.aaa((mqs)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected void aab(int n, Object[] objectArray, String string) {
        assert (this.Initialized);
        switch (n) {
            case 0: {
                assert (objectArray.length == 0) : objectArray.length;
                this.dtm();
                return;
            }
            case 7: {
                if (objectArray.length != 3) {
                    return;
                }
                this.aad(((nfu)objectArray[0]).sbe(), ((nfu)objectArray[1]).sbe(), ((nfu)objectArray[2]).sbe());
                return;
            }
            case 18: {
                if (objectArray.length != 3) {
                    return;
                }
                this.aae(((nfu)objectArray[0]).sbe(), ((nfu)objectArray[1]).sbe(), ((nfu)objectArray[2]).sbe());
                return;
            }
            case 19: {
                if (objectArray.length != 3) {
                    return;
                }
                this.aaf(((nfu)objectArray[0]).sbe(), ((nfu)objectArray[1]).sbe(), ((nfu)objectArray[2]).sbe());
                return;
            }
            case 20: {
                if (objectArray.length != 3) {
                    return;
                }
                this.aag(((nfu)objectArray[0]).sbe(), ((nfu)objectArray[1]).sbe(), ((nfu)objectArray[2]).sbe());
                return;
            }
            case 1: {
                if (objectArray.length != 1) {
                    return;
                }
                this.afk(((nfu)objectArray[0]).sbe());
                return;
            }
            case 9: {
                if (objectArray.length != 1) {
                    return;
                }
                this.afl(((nfu)objectArray[0]).sbe());
                return;
            }
            case 10: {
                if (objectArray.length != 1) {
                    return;
                }
                this.afm(((nfu)objectArray[0]).sbe());
                return;
            }
            case 2: {
                if (objectArray.length != 1) {
                    return;
                }
                this.afn(((nfu)objectArray[0]).sbe());
                return;
            }
            case 24: {
                if (objectArray.length != 3) {
                    return;
                }
                this.aah(((nfu)objectArray[0]).sbe(), ((nfu)objectArray[1]).sbe(), ((nfu)objectArray[2]).sbe());
                return;
            }
            case 25: {
                if (objectArray.length != 1) {
                    return;
                }
                this.afo(((nfu)objectArray[0]).sbe());
                return;
            }
            case 4: {
                this.dtn();
                return;
            }
            case 5: {
                this.dto();
                return;
            }
            case 6: {
                if (objectArray.length != 1) {
                    return;
                }
                this.aic((String)objectArray[0]);
                return;
            }
            case 8: {
                if (objectArray.length != 1) {
                    return;
                }
                this.afp(((nfu)objectArray[0]).sbe());
                return;
            }
            case 27: {
                if (objectArray.length != 1) {
                    return;
                }
                this.bca(((nfu)objectArray[0]).sbe());
                return;
            }
            case 28: {
                if (objectArray.length != 1) {
                    return;
                }
                this.bcb(((nfu)objectArray[0]).sbe());
                return;
            }
            case 29: {
                if (objectArray.length != 1) {
                    return;
                }
                this.bcr(((nfu)objectArray[0]).sbe());
                return;
            }
            case 26: {
                if (objectArray.length != 1) {
                    return;
                }
                this.eee((int)((nfu)objectArray[0]).sbe());
                return;
            }
            case 13: {
                if (objectArray.length != 3) {
                    return;
                }
                SFColorRGBA sFColorRGBA = new SFColorRGBA(((nfu)objectArray[0]).sbe(), ((nfu)objectArray[1]).sbe(), ((nfu)objectArray[2]).sbe());
                this.aaf(sFColorRGBA);
                return;
            }
            case 14: {
                if (objectArray.length != 3) {
                    return;
                }
                SFColorRGBA sFColorRGBA = new SFColorRGBA(((nfu)objectArray[0]).sbe(), ((nfu)objectArray[1]).sbe(), ((nfu)objectArray[2]).sbe());
                this.aag(sFColorRGBA);
                return;
            }
            case 11: {
                if (objectArray.length != 1) {
                    return;
                }
                this.afj(((nfu)objectArray[0]).sbe());
                return;
            }
            case 12: {
                if (objectArray.length != 1) {
                    return;
                }
                this.afi(((nfu)objectArray[0]).sbe());
                return;
            }
            case 15: {
                if (objectArray.length != 3) {
                    return;
                }
                SFColorRGBA sFColorRGBA = new SFColorRGBA(((nfu)objectArray[0]).sbe(), ((nfu)objectArray[1]).sbe(), ((nfu)objectArray[2]).sbe());
                this.aae(sFColorRGBA);
                return;
            }
            case 16: {
                if (objectArray.length != 1) {
                    return;
                }
                this.afh(((nfu)objectArray[0]).sbe());
                return;
            }
            case 17: {
                if (objectArray.length != 3) {
                    return;
                }
                SFColorRGBA sFColorRGBA = new SFColorRGBA(((nfu)objectArray[0]).sbe(), ((nfu)objectArray[1]).sbe(), ((nfu)objectArray[2]).sbe());
                this.aad(sFColorRGBA);
                return;
            }
            case 22: {
                if (objectArray.length != 1) {
                    return;
                }
                this.ahr(((nek)objectArray[0]).rzh());
                return;
            }
            case 23: {
                if (objectArray.length != 1) {
                    return;
                }
                this.aib((String)objectArray[0]);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    private void aib(String string) {
        SFEnvironment sFEnvironment = new SFEnvironment();
        String string2 = "xml-files/object/environment/" + string;
        lty lty2 = new lty();
        lty2.aaa(string2, sFEnvironment);
        if (sFEnvironment.evz() == 0) {
            return;
        }
        flr flr2 = (flr)this.MessageDelegator.aap(1805, this.GUID, net.bpfd);
        flr2.ahqv = sFEnvironment;
        flr2.ahqw = 2.0f;
        this.MessageDelegator.abd(flr2);
    }

    private void ahr(boolean bl) {
        flg flg2 = (flg)this.MessageDelegator.aap(1804, this.GUID, net.bpfd);
        flg2.ahhx = bl;
        this.aaj(flg2);
    }

    private void aad(SFColorRGBA sFColorRGBA) {
        assert (this.MessageDelegator != null);
        int n = 64;
        flk flk2 = (flk)this.MessageDelegator.aap(1797, this.GUID, net.bpfh);
        flk2.cnw(n);
        flk2.aao(sFColorRGBA);
        this.aaj(flk2);
    }

    private void afh(float f) {
        assert (this.MessageDelegator != null);
        fls fls2 = (fls)this.MessageDelegator.aap(1793, this.GUID, net.bpfo);
        fls2.afh(f);
        fls2.coa(64);
        this.MessageDelegator.abd(fls2);
    }

    private void aae(SFColorRGBA sFColorRGBA) {
        assert (this.MessageDelegator != null);
        fls fls2 = (fls)this.MessageDelegator.aap(1793, this.GUID, net.bpfo);
        fls2.aae(sFColorRGBA);
        fls2.coa(4);
        this.MessageDelegator.abd(fls2);
    }

    private void afi(float f) {
        flh flh2 = (flh)this.MessageDelegator.aap(1795, this.GUID, net.bpfn);
        flh2.afi(f);
        flh2.cnu(16);
        this.MessageDelegator.abd(flh2);
    }

    private void afj(float f) {
        flh flh2 = (flh)this.MessageDelegator.aap(1795, this.GUID, net.bpfn);
        flh2.afj(f);
        flh2.cnu(4);
        this.MessageDelegator.abd(flh2);
    }

    private void aaf(SFColorRGBA sFColorRGBA) {
        flh flh2 = (flh)this.MessageDelegator.aap(1795, this.GUID, net.bpfn);
        flh2.aaf(sFColorRGBA);
        flh2.cnu(8);
        this.MessageDelegator.abd(flh2);
    }

    private void aag(SFColorRGBA sFColorRGBA) {
        flh flh2 = (flh)this.MessageDelegator.aap(1795, this.GUID, net.bpfn);
        flh2.aam(sFColorRGBA);
        flh2.cnu(32);
        this.MessageDelegator.abd(flh2);
    }

    private void aic(String object) {
        if (object == null || ((String)object).isEmpty()) {
            return;
        }
        if (!((String)(object = ((String)object).toLowerCase())).endsWith(".xml")) {
            object = (String)object + ".xml";
        }
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/environment/" + (String)object;
        String string2 = "xml-files/objectspace/environment/" + (String)object;
        if (!new lqo(string).exists()) {
            return;
        }
        fxx fxx2 = (fxx)this.MessageDelegator.aap(11521, this.GUID, net.bowh);
        fxx2.avo(string2);
        this.MessageDelegator.abd(fxx2);
    }

    private void aad(float f, float f2, float f3) {
        this.aaa(f, f2, f3, net.bpfh);
    }

    private void aae(float f, float f2, float f3) {
        this.aaa(f, f2, f3, net.bpfi);
    }

    private void aaf(float f, float f2, float f3) {
        this.aaa(f, f2, f3, net.bpfj);
    }

    private void aag(float f, float f2, float f3) {
        this.aaa(f, f2, f3, net.bpfk);
    }

    private void aaa(float f, float f2, float f3, SFGUID sFGUID) {
        assert (this.MessageDelegator != null);
        int n = 2064;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        flk flk2 = (flk)this.MessageDelegator.aap(1797, this.GUID, sFGUID);
        flk2.agi(new SFVector3(f, f2, f3));
        flk2.cnw(n);
        flk2.agg(sFVector3);
        this.aaj(flk2);
    }

    private void afk(float f) {
        assert (this.MessageDelegator != null);
        fls fls2 = (fls)this.MessageDelegator.aap(1793, this.GUID, net.bpfo);
        fls2.afk(f);
        fls2.coa(16);
        this.MessageDelegator.abd(fls2);
    }

    private void afl(float f) {
        assert (this.MessageDelegator != null);
        fls fls2 = (fls)this.MessageDelegator.aap(1793, this.GUID, net.bpfo);
        fls2.afl(f);
        fls2.coa(8);
        this.MessageDelegator.abd(fls2);
    }

    private void afm(float f) {
        assert (this.MessageDelegator != null);
        flh flh2 = (flh)this.MessageDelegator.aap(1795, this.GUID, net.bpfn);
        flh2.hlv = f;
        flh2.cnu(64);
        this.MessageDelegator.abd(flh2);
    }

    private void dtm() {
        assert (this.MessageDelegator != null);
        int n = 2048;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        flk flk2 = (flk)this.MessageDelegator.aap(1797, this.GUID, net.bpfh);
        if (!this.kcd) {
            sFVector3 = new SFVector3(0.0f, 0.0f, this.kcb * this.kcc);
            n |= 0x10;
            flk2.agi(new SFVector3(0.0f, 0.0f, -0.7853982f));
            this.kcd = true;
        } else {
            this.kcd = false;
        }
        flk2.cnw(n);
        flk2.agg(sFVector3);
        this.aaj(flk2);
    }

    private void afn(float f) {
        if (this.bdy != null) {
            dvv dvv2 = (dvv)this.MessageDelegator.kbw().kbs().aad(this.bdy);
            if (dvv2 != null) {
                dvv2.bum(true);
                dvv2.att(false);
            } else {
                this.MessageDelegator.aoi(this.bdy);
            }
            this.bdy = null;
        } else {
            this.bdy = this.MessageDelegator.kbu();
            dvv dvv3 = new dvv();
            dvv3.apv(f);
            dvv3.att(true);
            dvv3.setGUID(this.bdy);
            this.MessageDelegator.aaa(dvv3);
        }
    }

    private void aah(float f, float f2, float f3) {
        dvs dvs2 = (dvs)this.MessageDelegator.kbw().kbs().aad(net.bpfl);
        if (dvs2 == null) {
            return;
        }
        f = nhd.aax(f, 0.0f, (float)Math.PI);
        f2 = nhd.aax(f2, 0.0f, (float)Math.PI);
        f3 = nhd.aax(f3, 0.0f, (float)Math.PI);
        dvs2.agl(new SFVector3(f, f2, f3));
    }

    private void afo(float f) {
        dvs dvs2 = (dvs)this.MessageDelegator.kbw().kbs().aad(net.bpfl);
        if (dvs2 == null) {
            return;
        }
        f = nhd.aax(f, 0.0f, 1.0f);
        dvs2.setSpeed(f);
    }

    private void afp(float f) {
        if (this.bdz != null) {
            dvw dvw2 = (dvw)this.MessageDelegator.kbw().kbs().aad(this.bdz);
            if (dvw2 != null) {
                dvw2.bum(true);
                dvw2.atu(false);
            } else {
                this.MessageDelegator.aoi(this.bdz);
            }
            this.bdz = null;
        } else {
            this.bdz = this.MessageDelegator.kbu();
            dvw dvw3 = new dvw();
            dvw3.setGUID(this.bdz);
            dvw3.apw(f);
            dvw3.atu(true);
            this.MessageDelegator.aaa(dvw3);
        }
    }

    private void bca(float f) {
        dvx dvx2 = (dvx)this.MessageDelegator.kbw().kbs().aad(net.bpfo);
        if (this.cbzv != null) {
            this.MessageDelegator.aoi(this.cbzv);
            this.cbzv = null;
            if (dvx2 != null) {
                dvx2.afh(0.0f);
                dvx2.atx(false);
            }
            this.aaf(new SFColorRGBA(0.52f, 0.65f, 0.94f, 1.0f));
        } else {
            this.cbzv = this.MessageDelegator.kbu();
            pze pze2 = new pze();
            pze2.setGUID(this.cbzv);
            pze2.bcd(f);
            pze2.bsz(true);
            this.MessageDelegator.aaa(pze2);
            if (dvx2 != null) {
                dvx2.aae(new SFColorRGBA(0.78f, 0.66f, 0.48f, 1.0f));
                dvx2.afh(1.0f);
                dvx2.afk(50.0f);
                dvx2.afl(20.0f);
                dvx2.atx(true);
            }
            this.aaf(new SFColorRGBA(0.74f, 0.62f, 0.44f, 1.0f));
        }
    }

    private void bcb(float f) {
        dvx dvx2 = (dvx)this.MessageDelegator.kbw().kbs().aad(net.bpfo);
        dvv dvv2 = (dvv)this.MessageDelegator.kbw().kbs().aad(net.bpfp);
        if (this.cbzw == null) {
            this.cbzw = new pzf();
            this.cbzw.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.cbzw);
        }
        if (this.cbzx) {
            this.cbzx = false;
            this.cbzw.bta(false);
            if (dvv2 != null) {
                dvv2.att(false);
            }
            if (dvx2 != null) {
                dvx2.afh(0.0f);
                dvx2.atx(false);
            }
            this.aaf(new SFColorRGBA(0.52f, 0.65f, 0.94f, 1.0f));
        } else {
            this.cbzx = true;
            this.cbzw.aaa(2, Float.valueOf(f > 0.0f ? f : 1.0f));
            this.cbzw.bta(true);
            if (dvv2 != null) {
                dvv2.apv(1.0f);
                dvv2.att(true);
            }
            if (dvx2 != null) {
                dvx2.aae(new SFColorRGBA(0.25f, 0.28f, 0.32f, 1.0f));
                dvx2.afh(0.62f);
                dvx2.afl(0.12f);
                dvx2.afk(0.22f);
                dvx2.atx(true);
            }
            this.aaf(new SFColorRGBA(0.18f, 0.18f, 0.22f, 1.0f));
        }
    }

    private void eee(int n) {
        brm brm2 = (brm)this.MessageDelegator.kbw().kbs().aad(net.bpfd);
        if (brm2 == null) {
            return;
        }
        brm2.eeh(n);
    }

    private void dtn() {
        if (this.kce != null) {
            this.MessageDelegator.aoi(this.kce);
            this.kce = null;
        } else {
            this.kce = this.MessageDelegator.kbu();
            dvu dvu2 = new dvu();
            dvu2.setGUID(this.kce);
            this.MessageDelegator.aaa(dvu2);
        }
    }

    private void dto() {
        if (this.bea != null) {
            this.MessageDelegator.aoi(this.bea);
            this.bea = null;
        } else {
            this.bea = this.MessageDelegator.kbu();
            dvr dvr2 = new dvr();
            dvr2.setGUID(this.bea);
            this.MessageDelegator.aaa(dvr2);
        }
    }
}

