// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aez
extends esw {
    private final asd jM;
    private final iit anX;
    private SFGUID anY;
    private String anZ;
    private SFGUID aoa;
    private String aob;
    private String aoc;
    private boolean aod;
    private int aoe = 0;
    private SFClanAccessLevelType aof = null;
    private SFGUID aog = null;
    private int aoh = 0;
    private double aoi = 0.0;
    private int aoj = 0;
    private int aok = 0;
    private SFVector3[] aol = null;
    private String[] aom = null;
    private int[] aon = null;
    private long aoo = -1L;
    private int aop;
    private int aoq;
    private boolean aor = false;
    private boolean aos = false;
    private Map aot = kvs.cgz();

    public aez(asd asd2, iit iit2) {
        this.jM = asd2;
        this.anX = iit2;
    }

    private void uH() {
        this.aor = false;
        this.aos = false;
        this.aot.clear();
        if (this.aog != null) {
            this.bc(this.aog);
            this.anX.x(this.aog, true);
        }
        this.jM.De().aU(this.anY);
        this.anX.iTi = false;
        this.anY = null;
        this.anZ = null;
        this.aog = null;
        this.aoh = 0;
        this.aoi = 0.0;
        this.aok = 0;
        this.aoj = 0;
        this.aoo = -1L;
        this.aol = null;
        this.aom = null;
        this.aon = null;
        this.aoe = 0;
        this.aP(false);
        this.aop = 0;
        this.aoq = 0;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.anY != null) {
            assert (this.aok != 0);
            this.anX.br(this.anX.bEX() - sFGameTime.FrameTime);
            if (this.aok == 1) {
                if (this.aoi + 3600.0 < this.MessageDelegator.yx().TotalTime) {
                    this.aok = 2;
                    this.anX.x(this.aog, ewv.rS(this.aok));
                    this.jM.c(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONE_PLACEMENT_OVER);
                    this.aP(true);
                }
            } else if (this.aok == 2) {
                if (this.anX.bEX() <= 0.0) {
                    this.aoi = this.MessageDelegator.yx().TotalTime;
                    this.aok = 3;
                    this.anX.x(this.aog, ewv.rS(this.aok));
                    this.uP();
                    this.aP(true);
                }
            } else if (this.aok == 3) {
                if (this.aoi + 3600.0 < this.MessageDelegator.yx().TotalTime) {
                    if (this.uS() < this.aoq) {
                        if (!this.aor) {
                            int n2 = this.aoq - this.uS();
                            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_NOT_ENOUGH_WALLS_DESTROYED_DEFENDER, new fsj(this.anZ), new fsj(Integer.toString(n2)), this.jM.Da().dk(this.aog));
                            this.aor = true;
                        }
                        double d2 = this.aoi + 3600.0;
                        if ((d2 += 7200.0) < this.MessageDelegator.yx().TotalTime) {
                            this.anX.w(this.aog, false);
                            this.uR();
                            this.uH();
                        }
                    } else {
                        this.aok = 4;
                        this.anX.w(this.aog, true);
                        this.anX.x(this.aog, ewv.rS(this.aok));
                        this.uQ();
                        this.aP(true);
                    }
                }
            } else {
                assert (this.aok == 4);
                if (this.aoi + 7200.0 + 3600.0 < this.MessageDelegator.yx().TotalTime) {
                    this.anX.w(this.aog, false);
                    this.uR();
                    this.uH();
                }
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19971: {
                this.a((bhu)sFMessageBase);
                break;
            }
            case 19973: {
                this.a((xh)sFMessageBase);
                break;
            }
            case 18697: {
                this.a((kqb)sFMessageBase);
                break;
            }
            case 19974: {
                this.a((bri)sFMessageBase);
                break;
            }
            case 19985: {
                this.a((jcq)sFMessageBase);
                break;
            }
            case 19987: {
                this.a((ksh)sFMessageBase);
                break;
            }
            case 19986: {
                this.a((jyr)sFMessageBase);
                break;
            }
            case 19988: {
                this.a((jop)sFMessageBase);
                break;
            }
            case 19991: {
                this.a((bqj)sFMessageBase);
                break;
            }
            case 19993: {
                this.a((lbd)sFMessageBase);
                break;
            }
            case 19994: {
                this.a((eui)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(lbd lbd2) {
        if (this.aok != 1 && this.aok != 2) {
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime - lbd2.kTH + lbd2.kTI;
        this.anX.br(d2);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_COUTDOWN_TIME_EXTENDED, new fsj(lbd2.elf));
        this.aP(true);
    }

    public boolean uI() {
        return this.anY != null;
    }

    public boolean kl(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false);
            return false;
        }
        return this.anY != null && this.anY.equals(sFGUID);
    }

    private void a(bhu bhu2) {
        if (this.anX.iTi) {
            this.a(bhu2, false, 2, 0.0);
            return;
        }
        if (this.anY != null || this.jM.Dj().uI()) {
            this.a(bhu2, false, 2, 0.0);
            return;
        }
        if (!this.jM.De().al(bhu2.MF())) {
            this.a(bhu2, false, 1, 0.0);
            return;
        }
        if (!this.jM.bT(bhu2.MG())) {
            this.a(bhu2, false, 3, 0.0);
            return;
        }
        double d2 = this.jM.Dj().bEW() + 1.0 - this.MessageDelegator.yx().TotalTime;
        if (d2 > 0.0) {
            this.a(bhu2, false, 4, d2);
            return;
        }
        this.anY = bhu2.MF();
        assert (this.anY != null);
        this.anZ = bhu2.MH();
        assert (this.anZ != null);
        this.aoa = bhu2.MI();
        assert (this.aoa != null);
        this.aob = bhu2.MK();
        this.aoc = bhu2.ML();
        this.aof = SFClanAccessLevelType.getValueByOrdinal(bhu2.MM());
        this.aod = bhu2.MR();
        this.aoe = bhu2.MS();
        this.aoo = bhu2.MN();
        this.aoi = bhu2.MJ();
        this.aok = 1;
        this.aom = bhu2.MP();
        this.aol = bhu2.MO();
        this.aon = bhu2.MQ();
        this.a(bhu2, true, 0, 0.0);
        double d3 = izc.d(this.MessageDelegator.yx().TotalTime - this.aoi, 0.0, Double.MAX_VALUE);
        this.anX.br(79200.0 - d3);
        this.aog = bhu2.MG();
        this.aoh = (int)this.jM.Da().di(this.aog).Im();
        this.anX.x(this.aog, ewv.rS(this.aok));
        if (!this.aod) {
            this.uJ();
        } else {
            this.uK();
        }
        this.aP(true);
        this.bb(this.aog);
    }

    private void a(bqj bqj2) {
        akm akm2 = (akm)this.MessageDelegator.a(19992, this.jM.getGUID(), bqj2.cC());
        this.MessageDelegator.a(bqj2, akm2);
        if (this.anY != null || this.jM.Dj().uI()) {
            assert (false);
            akm2.fm = false;
            this.MessageDelegator.w(akm2);
            return;
        }
        if (!this.jM.bT(bqj2.aog)) {
            assert (false);
            akm2.fm = false;
            this.MessageDelegator.w(akm2);
            return;
        }
        this.anY = bqj2.Ma;
        assert (this.anY != null);
        this.anZ = bqj2.ctn;
        assert (this.anZ != null);
        this.aoa = bqj2.cLm;
        assert (this.aoa != null);
        this.aob = bqj2.cLn;
        this.aoc = bqj2.cLo;
        this.aof = SFClanAccessLevelType.getValueByOrdinal(bqj2.cLp);
        this.aod = bqj2.aod;
        this.aoe = bqj2.aoe;
        this.aoo = bqj2.cLl;
        this.aoi = bqj2.cts;
        this.aok = bqj2.aok;
        this.aom = bqj2.aom;
        this.aol = bqj2.aol;
        this.aon = bqj2.aon;
        this.aog = bqj2.aog;
        this.aoh = (int)this.jM.Da().di(this.aog).Im();
        this.anX.br(bqj2.cLq);
        akm2.fm = true;
        this.MessageDelegator.w(akm2);
        this.anX.x(this.aog, ewv.rS(this.aok));
        this.bb(this.aog);
    }

    private void bb(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false);
            return;
        }
        hmd hmd2 = (hmd)this.MessageDelegator.a(19984, this.jM.getGUID(), sFGUID);
        hmd2.ipl = true;
        hmd2.ipk = lft.leD;
        this.MessageDelegator.w(hmd2);
    }

    private void bc(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false);
            return;
        }
        hmd hmd2 = (hmd)this.MessageDelegator.a(19984, this.jM.getGUID(), sFGUID);
        hmd2.ipl = false;
        hmd2.ipk = lft.leD;
        this.MessageDelegator.w(hmd2);
    }

    private void uJ() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        Float f2 = new Float(Math.round(22.0));
        fsj fsj4 = new fsj(f2.toString());
        fsj fsj5 = this.jM.Da().dk(this.aog);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_INITIATED, fsj3, fsj2, fsj4, fsj5);
    }

    private void uK() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        Float f2 = new Float(Math.round(22.0));
        fsj fsj4 = new fsj(f2.toString());
        fsj fsj5 = this.jM.Da().dk(this.aog);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_INITIATED, fsj3, fsj2, fsj4, fsj5);
    }

    private void a(bhu bhu2, boolean bl2, int n2, double d2) {
        kyo kyo2 = (kyo)this.MessageDelegator.a(19972, this.getGUID(), bhu2.cC());
        this.MessageDelegator.a(bhu2, kyo2);
        kyo2.bu(bl2);
        kyo2.mG(n2);
        kyo2.ai(this.jM.getGUID());
        kyo2.bM(this.jM.oP());
        kyo2.bR(d2);
        this.MessageDelegator.w(kyo2);
    }

    private void uL() {
    }

    private lxy aO(boolean bl2) {
        lxy lxy2 = (lxy)this.MessageDelegator.a(19979, this.jM.getGUID(), bvd.cYz);
        lxy2.gcZ = bl2;
        lxy2.lBm = 1;
        lxy2.aok = this.aok;
        lxy2.lBn = false;
        lxy2.lzE = this.aod;
        lxy2.gdd = this.aoj;
        lxy2.gcX = false;
        lxy2.aYW = this.aoq;
        lxy2.aYV = this.aop;
        lxy2.lBr = this.uS();
        lxy2.kJg = null;
        lxy2.lzD = null;
        if (!bl2) {
            return lxy2;
        }
        if (this.aog != null && this.jM.Da().dj(this.aog) != null) {
            bbv bbv2 = this.jM.Da().di(this.aog);
            lxy2.gda = bbv2.pe();
            lxy2.gdb = bbv2.zl();
            lxy2.gdc = (int)bbv2.Im();
        } else {
            if (bl2) assert (false);
            lxy2.gda = null;
            lxy2.gdb = null;
            lxy2.gdc = 0;
        }
        lxy2.aoi = this.aoi;
        lxy2.lBo = this.aom;
        lxy2.lBp = this.aol;
        lxy2.lBq = this.aon;
        if (this.aok == 1) {
            lxy2.gcY = 3600.0;
        } else if (this.aok == 2) {
            lxy2.gcY = this.anX.bEX();
            lxy2.aoi = this.MessageDelegator.yx().TotalTime;
        } else if (this.aok == 3) {
            lxy2.gcY = 3600.0;
            this.a(lxy2);
        } else {
            assert (this.aok == 4);
            lxy2.gcY = 10800.0;
            this.a(lxy2);
        }
        return lxy2;
    }

    private void a(lxy lxy2) {
        if (!this.aot.isEmpty()) {
            int[] nArray = new int[this.aot.size()];
            SFVector3[] sFVector3Array = new SFVector3[this.aot.size()];
            int n2 = 0;
            for (gms gms2 : this.aot.values()) {
                nArray[n2] = (Integer)gms2.fGI;
                sFVector3Array[n2] = (SFVector3)gms2.fGJ;
                ++n2;
            }
            lxy2.lzD = nArray;
            lxy2.kJg = sFVector3Array;
        }
    }

    private void aP(boolean bl2) {
        lxy lxy2 = this.aO(bl2);
        this.jM.n(lxy2);
    }

    private void a(bxt bxt2, boolean bl2) {
        SFGUID sFGUID = new SFGUID(bxt2.uD(), bvd.cYz.getObjectSpaceGUID(), bvd.cYz.getObjectGUID());
        lxy lxy2 = this.aO(bl2);
        lxy2.hD(sFGUID);
        this.MessageDelegator.w(lxy2);
    }

    private void a(xh xh2) {
        if (this.anY == null) {
            return;
        }
        assert (this.jM.bT(xh2.el()));
        this.a(xh2.el(), xh2.pe(), this.anY, this.anZ, xh2.pf());
        this.dB(3);
        this.uM();
        this.uH();
    }

    protected void a(SFGUID sFGUID, String string, SFGUID sFGUID2, String string2, int n2) {
        gaq gaq2 = (gaq)this.MessageDelegator.a(18696, this.getGUID(), sFGUID);
        gaq2.jT(false);
        gaq2.ai(sFGUID2);
        gaq2.bM(string2);
        gaq2.j(2);
        gaq2.mP(true);
        gaq2.jU(false);
        gaq2.jV(true);
        this.MessageDelegator.w(gaq2);
        this.a(sFGUID2, string2, n2, 0, sFGUID, string, true);
    }

    protected void dB(int n2) {
        assert (this.anY != null);
        bri bri2 = (bri)this.MessageDelegator.a(19974, this.getGUID(), this.anY);
        bri2.iX(n2);
        this.MessageDelegator.w(bri2);
    }

    private void uM() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        this.jM.Dj().bq(this.MessageDelegator.yx().TotalTime);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_LOST_DEFENDER, fsj2, fsj3);
    }

    private void a(SFGUID sFGUID, String string, int n2, int n3, SFGUID sFGUID2, String string2, boolean bl2) {
        ian ian2 = (ian)this.MessageDelegator.a(3601, this.getGUID(), bvd.cZm);
        ian2.Ma = sFGUID;
        ian2.ctn = string;
        ian2.ai = this.aoo;
        ian2.bT = sFGUID2;
        ian2.dT = string2;
        ian2.iHY = n3;
        ian2.ObjectType = n2;
        ian2.iHZ = bl2;
        this.MessageDelegator.w(ian2);
    }

    private void a(kqb kqb2) {
        assert (kqb2.ac() == 2);
        assert (kqb2.Cv());
    }

    private void a(bri bri2) {
        if (this.anY != null) {
            if (bri2.LZ == 5) {
                this.uN();
                if (!this.aod) {
                    this.jM.y(lft.las, this.aoe);
                    jot[] jotArray = new jot[]{new jot(lft.las, this.aoe, true)};
                    aaa aaa2 = (aaa)this.MessageDelegator.a(3585, this.getGUID(), bvd.cZm);
                    aaa2.L = this.jM.getGUID();
                    aaa2.ObjectType = 4;
                    aaa2.abF = jotArray;
                    aaa2.abE = this.anY;
                    this.MessageDelegator.w(aaa2);
                }
            } else {
                this.uO();
                if (!this.aod) {
                    this.jM.y(lft.las, this.aoe);
                    jot[] jotArray = new jot[]{new jot(lft.las, this.aoe, true)};
                    aaa aaa3 = (aaa)this.MessageDelegator.a(3585, this.getGUID(), bvd.cZm);
                    aaa3.L = this.jM.getGUID();
                    aaa3.ObjectType = 4;
                    aaa3.abF = jotArray;
                    aaa3.abE = this.anY;
                    this.MessageDelegator.w(aaa3);
                }
            }
        }
        this.uH();
    }

    private void a(jcq jcq2) {
        if (this.anY == null) {
            return;
        }
        this.aoq = jcq2.eir;
        this.aop = jcq2.eiq;
        if (this.aop > 0) {
            czf czf2 = (czf)this.MessageDelegator.a(19980, this.jM.getGUID(), this.anY);
            czf2.eir = this.aoq;
            czf2.eiq = this.aop;
            this.MessageDelegator.w(czf2);
            if (this.aoq <= this.uS()) {
                if (!this.aos) {
                    this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_ENOUGH_WALLS_DESTROYED, this.jM.Da().dk(this.aog));
                    this.aos = true;
                } else {
                    this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_ENOUGH_WALLS_DESTROYED_RUBBING_IT, this.jM.Da().dk(this.aog));
                }
            } else {
                int n2 = this.aoq - this.uS();
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_WALL_DESTROYED, this.jM.Da().dk(this.aog), new fsj(Integer.toString(n2)));
            }
        }
        this.aP(true);
    }

    private void uN() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY, fsj2, fsj3);
    }

    private void uO() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        this.jM.Dj().bq(this.MessageDelegator.yx().TotalTime);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON, fsj2, fsj3);
        this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON_GLOBAL, fsj2, fsj3);
    }

    private void a(ksh ksh2) {
        assert (ksh2.kJf != null && ksh2.kJf.length > 0);
        assert (ksh2.kJf.length == ksh2.kJg.length);
        assert (ksh2.kJf.length == ksh2.kJh.length);
        for (int i2 = 0; i2 < ksh2.kJf.length; ++i2) {
            this.aot.put(ksh2.kJf[i2], new gms(ksh2.kJh[i2], ksh2.kJg[i2]));
        }
        fsj fsj2 = this.jM.Da().dk(this.aog);
        fsj fsj3 = new fsj(Integer.toString(this.aot.size()));
        fsj fsj4 = new fsj(this.anZ);
        if (this.aod) {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONES_ATTACKER_HAS_CITIES, fsj4, fsj3, fsj2);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONES_ATTACKER_HAS_NO_CITIES, fsj4, fsj3, fsj2);
        }
        this.aP(true);
    }

    private void a(jyr jyr2) {
        assert (jyr2.jVV != null);
        assert (!this.aot.isEmpty());
        assert (this.aot.containsKey(jyr2.jVV));
        gms gms2 = (gms)this.aot.remove(jyr2.jVV);
        this.aP(true);
        fsj fsj2 = new fsj(this.anZ);
        fsj fsj3 = this.jM.Da().dk(this.aog);
        if (!this.aot.isEmpty()) {
            fsj fsj4 = new fsj(Integer.toString(this.aot.size()));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONES_DEFENDER_DESTROYED_SOME_LEFT, fsj2, fsj4, fsj3);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONES_DEFENDER_DESTROYED_NO_LEFT, fsj2, fsj3);
        }
    }

    private void a(jop jop2) {
        assert (jop2.L != null);
        assert (jop2.L.equals(this.anY));
        if (!this.uI()) {
            return;
        }
        if (this.aok != 1) {
            return;
        }
        this.aok = 2;
        this.anX.x(this.aog, ewv.rS(this.aok));
        this.jM.c(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONE_PLACEMENT_OVER);
        this.aP(true);
    }

    private void a(eui eui2) {
        aju aju2 = (aju)this.MessageDelegator.a(19995, this.GUID, eui2.cC());
        if (eui2.el() != null && this.jM.Dj().jX(eui2.el())) {
            eui2.hD(this.anY);
            eui2.l(this.jM.getGUID());
            this.MessageDelegator.w(eui2);
        }
        if (this.aog != null) {
            this.anX.w(this.aog, false);
        }
        this.uH();
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_GLOBAL, new fsj("Challenge aborted due to administrator intervention!"));
        aju2.aM(2);
        this.MessageDelegator.w(aju2);
    }

    public void bd(SFGUID sFGUID) {
        if (this.anY == null) {
            return;
        }
        bbv bbv2 = this.jM.Da().di(sFGUID);
        if (bbv2 == null) {
            return;
        }
        this.dC((int)bbv2.Im());
        if (this.aom == null) {
            assert (false);
            return;
        }
        boolean bl2 = false;
        for (int i2 = 0; i2 < this.aom.length; ++i2) {
            if (this.aom[i2] == null || !this.aom[i2].equals(bbv2.pe())) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            assert (false);
            return;
        }
        SFVector3[] sFVector3Array = new SFVector3[this.aom.length - 1];
        String[] stringArray = new String[this.aom.length - 1];
        int[] nArray = new int[this.aom.length - 1];
        int n2 = 0;
        for (int i3 = 0; i3 < this.aom.length; ++i3) {
            if (this.aom[i3] != null && this.aom[i3].equals(bbv2.pe())) continue;
            stringArray[n2] = this.aom[i3];
            sFVector3Array[n2] = this.aol[i3];
            nArray[n2] = this.aon[i3];
            ++n2;
        }
        this.aom = stringArray;
        this.aol = sFVector3Array;
        this.aon = nArray;
        this.aP(true);
    }

    private void dC(int n2) {
        this.aoj += n2;
        this.aP(true);
    }

    public void c(bxt bxt2) {
        if (this.anY == null) {
            return;
        }
        if (bxt2.uC()) {
            this.a(bxt2, true);
        }
    }

    public void d(bxt bxt2) {
        if (this.anY == null) {
            return;
        }
        if (bxt2.uC()) {
            this.a(bxt2, false);
        }
    }

    public void a(bxt bxt2) {
        if (this.anY == null) {
            return;
        }
        if (bxt2.uC()) {
            this.a(bxt2, true);
        }
    }

    public void be(SFGUID sFGUID) {
        if (this.anY == null) {
            return;
        }
        if (!this.anY.equals(sFGUID)) {
            return;
        }
        this.dB(5);
        this.anX.w(this.aog, false);
        this.uN();
        this.uH();
    }

    public void ee() {
        if (!this.uI()) {
            return;
        }
        bbv bbv2 = this.jM.Da().di(this.aog);
        assert (bbv2 != null);
        if (bbv2 != null) {
            this.a(this.aog, bbv2.pe(), this.anY, this.anZ, bbv2.Iq().ordinal());
        }
        this.dB(9);
        this.uM();
        this.uH();
    }

    protected void uP() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        Float f2 = new Float(2.0);
        fsj fsj4 = new fsj(f2.toString());
        fsj fsj5 = this.jM.Da().dk(this.aog);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_ATTACK_START_DEFENDERS, fsj3, fsj2, fsj4, fsj5);
    }

    protected void uQ() {
        fsj fsj2 = new fsj(this.jM.Da().dj(this.aog));
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_VULNERABLE_DEFENDER, fsj2);
    }

    private void uR() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT, fsj2, fsj3);
        this.jM.Dj().bq(this.MessageDelegator.yx().TotalTime);
        this.uH();
    }

    private int uS() {
        if (this.aop <= 0) {
            return 0;
        }
        int n2 = (int)((double)this.aop * 0.5);
        int n3 = this.aop - n2;
        return izc.w(n3, 0, this.aop);
    }

    public boolean bf(SFGUID sFGUID) {
        return this.aog != null && this.aog.equals(sFGUID);
    }
}

