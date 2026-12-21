// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class jtf
extends esw {
    private asd jM = null;
    private iit anX = null;
    private static final int iTm = 1;
    private static final int iTn = 2;
    private SFGUID anY = null;
    private String anZ = null;
    private SFGUID jQe = null;
    private String ctp = null;
    private String ctq = null;
    private boolean gde = false;
    private int aoe = 0;
    private SFClanAccessLevelType jQf = null;
    private SFGUID aog = null;
    private int aoh = 0;
    private double aoi = 0.0;
    private int aoj = 0;
    private int aok = 0;
    private SFVector3[] aol = null;
    private String[] aom = null;
    private int[] aon = null;
    private long aoo = -1L;

    private void uH() {
        if (this.jQe != null && this.gde) {
            this.anX.y(this.jQe, false);
        }
        this.anX.iTi = false;
        this.anY = null;
        this.anZ = null;
        this.jQe = null;
        this.ctp = null;
        this.ctq = null;
        this.jQf = null;
        this.aog = null;
        this.aoh = 0;
        this.aoi = 0.0;
        this.aok = 0;
        this.aoj = 0;
        this.aoo = -1L;
        this.aol = null;
        this.aom = null;
        this.aon = null;
        this.gde = false;
        this.aoe = 0;
        this.aP(false);
    }

    public jtf(asd asd2, iit iit2) {
        this.jM = asd2;
        this.anX = iit2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.anY != null) {
            assert (this.aok != 0);
            if (this.aok == 5) {
                if (this.aoi + iit.iTo < this.MessageDelegator.yx().TotalTime) {
                    this.anX.w(this.aog, true);
                    this.aok = 6;
                    this.aoi += iit.iTo;
                    this.uQ();
                    this.aP(true);
                }
            } else {
                assert (this.aok == 6);
                if (this.aoi + iit.iTp < this.MessageDelegator.yx().TotalTime) {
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
            case 19977: {
                this.a((igj)sFMessageBase);
                break;
            }
            case 19974: {
                this.a((bri)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public boolean uI() {
        return this.anY != null;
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
        this.jQe = bhu2.MI();
        assert (this.jQe != null);
        this.ctp = bhu2.MK();
        this.ctq = bhu2.ML();
        this.jQf = SFClanAccessLevelType.getValueByOrdinal(bhu2.MM());
        this.gde = !bhu2.MR();
        this.aoe = bhu2.MS();
        this.aoo = bhu2.MN();
        this.aoi = bhu2.MJ();
        this.aok = 5;
        this.aom = bhu2.MP();
        this.aol = bhu2.MO();
        this.aon = bhu2.MQ();
        this.a(bhu2, true, 0, 0.0);
        this.aog = bhu2.MG();
        this.aoh = (int)this.jM.Da().di(this.aog).Im();
        if (this.gde) {
            this.bUp();
        } else {
            this.bUq();
        }
        if (this.gde) {
            this.anX.y(this.jQe, true);
        }
        this.aP(true);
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

    private void a(xh xh2) {
        if (this.anY == null) {
            return;
        }
        assert (this.jM.bT(xh2.el()));
        this.a(xh2.el(), xh2.pe(), this.anY, this.anZ);
        this.dB(3);
        this.uM();
        this.uH();
    }

    protected void a(SFGUID sFGUID, String string, SFGUID sFGUID2, String string2) {
        gaq gaq2 = (gaq)this.MessageDelegator.a(18696, this.getGUID(), sFGUID);
        gaq2.jT(false);
        gaq2.ai(sFGUID2);
        gaq2.bM(string2);
        gaq2.j(2);
        gaq2.mP(true);
        gaq2.jU(false);
        this.MessageDelegator.w(gaq2);
        this.a(sFGUID2, string2, SFCityType.ClanCity.ordinal(), 0, sFGUID, string, true);
    }

    private void a(bri bri2) {
        if (this.anY != null) {
            if (bri2.LZ == 5) {
                this.uN();
                if (this.gde) {
                    this.jM.y(lft.las, this.aoe);
                }
            } else {
                this.uO();
                if (this.gde) {
                    this.jM.y(lft.las, this.aoe);
                }
            }
        }
        this.uH();
    }

    private void a(kqb kqb2) {
        assert (kqb2.ac() == 2);
        assert (kqb2.Cv());
    }

    protected void dB(int n2) {
        assert (this.anY != null);
        bri bri2 = (bri)this.MessageDelegator.a(19974, this.getGUID(), this.anY);
        bri2.iX(n2);
        this.MessageDelegator.w(bri2);
    }

    private void uR() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        if (this.gde) {
            fsj fsj4 = new fsj(Integer.toString(this.aoe));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT_DEFENDER_RABBIT, fsj2, fsj3, fsj4);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT, fsj2, fsj3);
        }
        if (this.gde) {
            this.jM.y(lft.las, this.aoe);
        }
        this.jM.Dj().bq(this.MessageDelegator.yx().TotalTime);
        this.uH();
    }

    protected void bUp() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        Float f2 = new Float(iit.iTo / 3600.0);
        fsj fsj4 = new fsj(f2.toString());
        fsj fsj5 = new fsj(this.jM.Da().dj(this.aog));
        fsj fsj6 = new fsj(this.jQf.toString());
        fsj fsj7 = new fsj(this.ctp + " " + this.ctq);
        fsj fsj8 = new fsj(Integer.toString(this.aoe));
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_DEFEND_START_CHALLENGE_WITH_RABBIT, fsj2, fsj3, fsj4, fsj5, fsj6, fsj7, fsj8);
    }

    protected void bUq() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        Float f2 = new Float(iit.iTo / 3600.0);
        fsj fsj4 = new fsj(f2.toString());
        fsj fsj5 = new fsj(this.jM.Da().dj(this.aog));
        fsj fsj6 = new fsj(Integer.toString(this.aoh));
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_DEFEND_START_CHALLENGE_WITHOUT_RABBIT, fsj2, fsj3, fsj4, fsj5, fsj6);
    }

    protected void uQ() {
        fsj fsj2 = new fsj(this.jM.Da().dj(this.aog));
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_VULNERABLE_DEFENDER, fsj2);
    }

    private void uM() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        this.jM.Dj().bq(this.MessageDelegator.yx().TotalTime);
        if (this.gde) {
            fsj fsj4 = new fsj(Integer.toString(this.aoe));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_LOST_DEFENDER_RABBIT, fsj2, fsj3, fsj4);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_LOST_DEFENDER, fsj2, fsj3);
        }
    }

    private void uO() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        this.jM.Dj().bq(this.MessageDelegator.yx().TotalTime);
        if (this.gde) {
            fsj fsj4 = new fsj(Integer.toString(this.aoe));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON_DEFENDER_RABBIT, fsj2, fsj3, fsj4);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON, fsj2, fsj3);
        }
        this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON_GLOBAL, fsj2, fsj3);
    }

    private void uN() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        if (this.gde) {
            fsj fsj4 = new fsj(Integer.toString(this.aoe));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY_DEFENDER_RABBIT, fsj2, fsj3, fsj4);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY, fsj2, fsj3);
        }
    }

    private void a(igj igj2) {
        if (this.anY == null) {
            return;
        }
        assert (this.gde);
        if (this.gde) {
            this.anX.y(this.jQe, false);
        }
        this.aok = 6;
        this.aoi += iit.iTo;
        this.aP(true);
        fsj fsj2 = new fsj(this.jQf.toString());
        fsj fsj3 = new fsj(this.ctp + " " + this.ctq);
        if (this.aog != null) {
            fsj fsj4 = new fsj(this.jM.Da().dj(this.aog));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_DEFEND_END_RABBIT_DEAD, fsj2, fsj3, fsj4);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_DEFEND_END_RABBIT_DEAD, fsj2, fsj3, new fsj("Challenged City"));
        }
        this.jQe = null;
    }

    public void c(bxt bxt2) {
        if (this.anY == null) {
            return;
        }
        if (this.jQe != null && this.gde) {
            this.anX.a(this.jQe, bxt2, bxt2.uC());
        }
        if (bxt2.uC()) {
            this.a(bxt2, true);
        }
    }

    public void d(bxt bxt2) {
        if (this.anY == null) {
            return;
        }
        if (this.jQe != null && this.gde) {
            this.anX.a(this.jQe, bxt2, false);
        }
        if (bxt2.uC()) {
            this.a(bxt2, false);
        }
    }

    public void a(bxt bxt2) {
        if (this.anY == null) {
            return;
        }
        if (this.jQe != null && this.gde) {
            this.anX.a(this.jQe, bxt2, true);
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
    }

    private void dC(int n2) {
        this.aoj += n2;
        lxy lxy2 = (lxy)this.MessageDelegator.a(19979, this.jM.getGUID(), bvd.cYz);
        lxy2.lBm = 3;
        lxy2.gdd = this.aoj;
        this.jM.n(lxy2);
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
            return;
        }
        boolean bl2 = false;
        for (int i2 = 0; i2 < this.aom.length; ++i2) {
            if (this.aom[i2] == null || !this.aom[i2].equals(bbv2.pe())) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            return;
        }
        SFVector3[] sFVector3Array = new SFVector3[this.aom.length - 1];
        String[] stringArray = new String[this.aom.length - 1];
        int n2 = 0;
        for (int i3 = 0; i3 < this.aom.length; ++i3) {
            if (this.aom[i3] != null && this.aom[i3].equals(bbv2.pe())) continue;
            stringArray[n2] = this.aom[i3];
            sFVector3Array[n2] = this.aol[i3];
            ++n2;
        }
        this.aom = stringArray;
        this.aol = sFVector3Array;
        this.aP(true);
    }

    private void aP(boolean bl2) {
        lxy lxy2 = (lxy)this.MessageDelegator.a(19979, this.jM.getGUID(), bvd.cYz);
        lxy2.gcZ = bl2;
        lxy2.lBm = 1;
        lxy2.aok = this.aok;
        lxy2.lBn = this.gde;
        lxy2.gdd = this.aoj;
        if (this.gde) {
            lxy2.gdf = this.ctp;
            lxy2.gdg = this.ctq;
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
        lxy2.gcX = false;
        lxy2.aoi = this.aoi;
        lxy2.lBo = this.aom;
        lxy2.lBp = this.aol;
        lxy2.lBq = this.aon;
        lxy2.gcY = this.aok == 5 ? iit.iTo : iit.iTp;
        this.jM.n(lxy2);
    }

    private void a(bxt bxt2, boolean bl2) {
        SFGUID sFGUID = new SFGUID(bxt2.uD(), bvd.cYz.getObjectSpaceGUID(), bvd.cYz.getObjectGUID());
        lxy lxy2 = (lxy)this.MessageDelegator.a(19979, this.jM.getGUID(), sFGUID);
        lxy2.gcZ = bl2;
        lxy2.lBm = 1;
        lxy2.aok = this.aok;
        lxy2.gdd = this.aoj;
        lxy2.lBn = this.gde;
        if (this.gde) {
            lxy2.gdf = this.ctp;
            lxy2.gdg = this.ctq;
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
        lxy2.gcX = false;
        lxy2.aoi = this.aoi;
        lxy2.lBo = this.aom;
        lxy2.lBp = this.aol;
        lxy2.lBq = this.aon;
        lxy2.gcY = this.aok == 5 ? iit.iTo : iit.iTp;
        this.MessageDelegator.w(lxy2);
    }
}

