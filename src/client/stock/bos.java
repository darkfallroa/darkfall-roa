// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bos
extends cgf {
    private bnl lje = null;
    private bov lpd = null;
    private static final int luz = 1;
    private static final int lva = 2;
    private SFGUID lpe = null;
    private String lpf = null;
    private SFGUID lvb = null;
    private String lvc = null;
    private String lvd = null;
    private boolean lpg = false;
    private int lve = 0;
    private SFClanAccessLevelType lvf = null;
    private SFGUID lpz = null;
    private int lvg = 0;
    private double lpj = 0.0;
    private int lvh = 0;
    private int lpr = 0;
    private SFVector3[] lsl = null;
    private String[] lsk = null;
    private int[] lvi = null;
    private long lvj = -1L;

    private void biv() {
        if (this.lvb != null && this.lpg) {
            this.lpd.aar(this.lvb, false);
        }
        this.lpd.lwg = false;
        this.lpe = null;
        this.lpf = null;
        this.lvb = null;
        this.lvc = null;
        this.lvd = null;
        this.lvf = null;
        this.lpz = null;
        this.lvg = 0;
        this.lpj = 0.0;
        this.lpr = 0;
        this.lvh = 0;
        this.lvj = -1L;
        this.lsl = null;
        this.lsk = null;
        this.lvi = null;
        this.lpg = false;
        this.lve = 0;
        this.aio(false);
    }

    public bos(bnl bnl2, bov bov2) {
        this.lje = bnl2;
        this.lpd = bov2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.lpe != null) {
            assert (this.lpr != 0);
            if (this.lpr == 5) {
                if (this.lpj + bov.lwm < this.MessageDelegator.fcs().TotalTime) {
                    this.lpd.aap(this.lpz, true);
                    this.lpr = 6;
                    this.lpj += bov.lwm;
                    this.epm();
                    this.aio(true);
                }
            } else {
                assert (this.lpr == 6);
                if (this.lpj + bov.lwn < this.MessageDelegator.fcs().TotalTime) {
                    this.lpd.aap(this.lpz, false);
                    this.eke();
                    this.biv();
                }
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19971: {
                this.aaa((ffx)sFMessageBase);
                break;
            }
            case 19973: {
                this.aaa((ffh)sFMessageBase);
                break;
            }
            case 18697: {
                this.aaa((ewd)sFMessageBase);
                break;
            }
            case 19977: {
                this.aaa((fgt)sFMessageBase);
                break;
            }
            case 19974: {
                this.aaa((ffq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public boolean ejz() {
        return this.lpe != null;
    }

    private void aaa(ffx ffx2) {
        if (this.lpd.lwg) {
            this.aaa(ffx2, false, 2, 0.0);
            return;
        }
        if (this.lpe != null || this.lje.efq().ejz()) {
            this.aaa(ffx2, false, 2, 0.0);
            return;
        }
        if (!this.lje.efe().aob(ffx2.kxo())) {
            this.aaa(ffx2, false, 1, 0.0);
            return;
        }
        if (!this.lje.akw(ffx2.kxp())) {
            this.aaa(ffx2, false, 3, 0.0);
            return;
        }
        double d = this.lje.efq().epu() + 1.0 - this.MessageDelegator.fcs().TotalTime;
        if (d > 0.0) {
            this.aaa(ffx2, false, 4, d);
            return;
        }
        this.lpe = ffx2.kxo();
        assert (this.lpe != null);
        this.lpf = ffx2.kxq();
        assert (this.lpf != null);
        this.lvb = ffx2.kxr();
        assert (this.lvb != null);
        this.lvc = ffx2.kxs();
        this.lvd = ffx2.kxt();
        this.lvf = SFClanAccessLevelType.getValueByOrdinal(ffx2.kxu());
        this.lpg = !ffx2.kxx();
        this.lve = ffx2.kxy();
        this.lvj = ffx2.kxv();
        this.lpj = ffx2.eij();
        this.lpr = 5;
        this.lsk = ffx2.elp();
        this.lsl = ffx2.elq();
        this.lvi = ffx2.kxw();
        this.aaa(ffx2, true, 0, 0.0);
        this.lpz = ffx2.kxp();
        this.lvg = (int)this.lje.eey().alz(this.lpz).ehw();
        if (this.lpg) {
            this.epk();
        } else {
            this.epl();
        }
        if (this.lpg) {
            this.lpd.aar(this.lvb, true);
        }
        this.aio(true);
    }

    private void aaa(SFGUID sFGUID, String string, int n, int n2, SFGUID sFGUID2, String string2, boolean bl) {
        gtf gtf2 = (gtf)this.MessageDelegator.aap(3601, this.getGUID(), net.bpgk);
        gtf2.ahev = sFGUID;
        gtf2.ahew = string;
        gtf2.ldq = this.lvj;
        gtf2.eer = sFGUID2;
        gtf2.ahx = string2;
        gtf2.ajvb = n2;
        gtf2.ObjectType = n;
        gtf2.ajvc = bl;
        this.MessageDelegator.abd(gtf2);
    }

    private void aaa(ffx ffx2, boolean bl, int n, double d) {
        ffz ffz2 = (ffz)this.MessageDelegator.aap(19972, this.getGUID(), ffx2.aej());
        this.MessageDelegator.aab(ffx2, ffz2);
        ffz2.avm(bl);
        ffz2.cmp(n);
        ffz2.ahp(this.lje.getGUID());
        ffz2.acy(this.lje.awc());
        ffz2.agk(d);
        this.MessageDelegator.abd(ffz2);
    }

    private void aaa(ffh ffh2) {
        if (this.lpe == null) {
            return;
        }
        assert (this.lje.akw(ffh2.bod()));
        this.aaa(ffh2.bod(), ffh2.dxa(), this.lpe, this.lpf);
        this.aik(3);
        this.ekb();
        this.biv();
    }

    protected void aaa(SFGUID sFGUID, String string, SFGUID sFGUID2, String string2) {
        ewc ewc2 = (ewc)this.MessageDelegator.aap(18696, this.getGUID(), sFGUID);
        ewc2.avz(false);
        ewc2.ahp(sFGUID2);
        ewc2.acy(string2);
        ewc2.blt(2);
        ewc2.avf(true);
        ewc2.ahy(false);
        this.MessageDelegator.abd(ewc2);
        this.aaa(sFGUID2, string2, SFCityType.ClanCity.ordinal(), 0, sFGUID, string, true);
    }

    private void aaa(ffq ffq2) {
        if (this.lpe != null) {
            if (ffq2.agoz == 5) {
                this.ekd();
                if (this.lpg) {
                    this.lje.acc(SFResourceConstants.ukv, this.lve);
                }
            } else {
                this.ekc();
                if (this.lpg) {
                    this.lje.acc(SFResourceConstants.ukv, this.lve);
                }
            }
        }
        this.biv();
    }

    private void aaa(ewd ewd2) {
        assert (ewd2.hqo() == 2);
        assert (ewd2.kqb());
    }

    protected void aik(int n) {
        assert (this.lpe != null);
        ffq ffq2 = (ffq)this.MessageDelegator.aap(19974, this.getGUID(), this.lpe);
        ffq2.cmh(n);
        this.MessageDelegator.abd(ffq2);
    }

    private void eke() {
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(this.lpf);
        if (this.lpg) {
            nmc nmc4 = new nmc(Integer.toString(this.lve));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT_DEFENDER_RABBIT, nmc2, nmc3, nmc4);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT, nmc2, nmc3);
        }
        if (this.lpg) {
            this.lje.acc(SFResourceConstants.ukv, this.lve);
        }
        this.lje.efq().adj(this.MessageDelegator.fcs().TotalTime);
        this.biv();
    }

    protected void epk() {
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(this.lpf);
        Float f = new Float(bov.lwm / 3600.0);
        nmc nmc4 = new nmc(f.toString());
        nmc nmc5 = new nmc(this.lje.eey().ama(this.lpz));
        nmc nmc6 = new nmc(this.lvf.toString());
        nmc nmc7 = new nmc(this.lvc + " " + this.lvd);
        nmc nmc8 = new nmc(Integer.toString(this.lve));
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_DEFEND_START_CHALLENGE_WITH_RABBIT, nmc2, nmc3, nmc4, nmc5, nmc6, nmc7, nmc8);
    }

    protected void epl() {
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(this.lpf);
        Float f = new Float(bov.lwm / 3600.0);
        nmc nmc4 = new nmc(f.toString());
        nmc nmc5 = new nmc(this.lje.eey().ama(this.lpz));
        nmc nmc6 = new nmc(Integer.toString(this.lvg));
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_DEFEND_START_CHALLENGE_WITHOUT_RABBIT, nmc2, nmc3, nmc4, nmc5, nmc6);
    }

    protected void epm() {
        nmc nmc2 = new nmc(this.lje.eey().ama(this.lpz));
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_VULNERABLE_DEFENDER, nmc2);
    }

    private void ekb() {
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(this.lpf);
        this.lje.efq().adj(this.MessageDelegator.fcs().TotalTime);
        if (this.lpg) {
            nmc nmc4 = new nmc(Integer.toString(this.lve));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_LOST_DEFENDER_RABBIT, nmc2, nmc3, nmc4);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_LOST_DEFENDER, nmc2, nmc3);
        }
    }

    private void ekc() {
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(this.lpf);
        this.lje.efq().adj(this.MessageDelegator.fcs().TotalTime);
        if (this.lpg) {
            nmc nmc4 = new nmc(Integer.toString(this.lve));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON_DEFENDER_RABBIT, nmc2, nmc3, nmc4);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON, nmc2, nmc3);
        }
        this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON_GLOBAL, nmc2, nmc3);
    }

    private void ekd() {
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(this.lpf);
        if (this.lpg) {
            nmc nmc4 = new nmc(Integer.toString(this.lve));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY_DEFENDER_RABBIT, nmc2, nmc3, nmc4);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY, nmc2, nmc3);
        }
    }

    private void aaa(fgt fgt2) {
        if (this.lpe == null) {
            return;
        }
        assert (this.lpg);
        if (this.lpg) {
            this.lpd.aar(this.lvb, false);
        }
        this.lpr = 6;
        this.lpj += bov.lwm;
        this.aio(true);
        nmc nmc2 = new nmc(this.lvf.toString());
        nmc nmc3 = new nmc(this.lvc + " " + this.lvd);
        if (this.lpz != null) {
            nmc nmc4 = new nmc(this.lje.eey().ama(this.lpz));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_DEFEND_END_RABBIT_DEAD, nmc2, nmc3, nmc4);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_DEFEND_END_RABBIT_DEAD, nmc2, nmc3, new nmc("Challenged City"));
        }
        this.lvb = null;
    }

    public void aaa(bnv bnv2) {
        if (this.lpe == null) {
            return;
        }
        if (this.lvb != null && this.lpg) {
            this.lpd.aaa(this.lvb, bnv2, bnv2.bla());
        }
        if (bnv2.bla()) {
            this.aaa(bnv2, true);
        }
    }

    public void aab(bnv bnv2) {
        if (this.lpe == null) {
            return;
        }
        if (this.lvb != null && this.lpg) {
            this.lpd.aaa(this.lvb, bnv2, false);
        }
        if (bnv2.bla()) {
            this.aaa(bnv2, false);
        }
    }

    public void aae(bnv bnv2) {
        if (this.lpe == null) {
            return;
        }
        if (this.lvb != null && this.lpg) {
            this.lpd.aaa(this.lvb, bnv2, true);
        }
        if (bnv2.bla()) {
            this.aaa(bnv2, true);
        }
    }

    public void amn(SFGUID sFGUID) {
        if (this.lpe == null) {
            return;
        }
        if (!this.lpe.equals(sFGUID)) {
            return;
        }
        this.aik(5);
        this.lpd.aap(this.lpz, false);
        this.ekd();
        this.biv();
    }

    public void ehj() {
    }

    private void awl(int n) {
        this.lvh += n;
        fgc fgc2 = (fgc)this.MessageDelegator.aap(19979, this.lje.getGUID(), net.bper);
        fgc2.ahgs = 3;
        fgc2.lsd = this.lvh;
        this.lje.aam(fgc2);
    }

    public void akx(SFGUID sFGUID) {
        if (this.lpe == null) {
            return;
        }
        bof bof2 = this.lje.eey().alz(sFGUID);
        if (bof2 == null) {
            return;
        }
        this.awl((int)bof2.ehw());
        if (this.lsk == null) {
            return;
        }
        boolean bl = false;
        for (int i = 0; i < this.lsk.length; ++i) {
            if (this.lsk[i] == null || !this.lsk[i].equals(bof2.dxa())) continue;
            bl = true;
            break;
        }
        if (!bl) {
            return;
        }
        SFVector3[] sFVector3Array = new SFVector3[this.lsk.length - 1];
        String[] stringArray = new String[this.lsk.length - 1];
        int n = 0;
        for (int i = 0; i < this.lsk.length; ++i) {
            if (this.lsk[i] != null && this.lsk[i].equals(bof2.dxa())) continue;
            stringArray[n] = this.lsk[i];
            sFVector3Array[n] = this.lsl[i];
            ++n;
        }
        this.lsk = stringArray;
        this.lsl = sFVector3Array;
        this.aio(true);
    }

    private void aio(boolean bl) {
        fgc fgc2 = (fgc)this.MessageDelegator.aap(19979, this.lje.getGUID(), net.bper);
        fgc2.pfg = bl;
        fgc2.ahgs = 1;
        fgc2.lpr = this.lpr;
        fgc2.ahgt = this.lpg;
        fgc2.lsd = this.lvh;
        if (this.lpg) {
            fgc2.pfk = this.lvc;
            fgc2.pfl = this.lvd;
        }
        if (this.lpz != null && this.lje.eey().ama(this.lpz) != null) {
            bof bof2 = this.lje.eey().alz(this.lpz);
            fgc2.pfh = bof2.dxa();
            fgc2.pfi = bof2.dxc();
            fgc2.pfj = (int)bof2.ehw();
        } else {
            if (bl) assert (false);
            fgc2.pfh = null;
            fgc2.pfi = null;
            fgc2.pfj = 0;
        }
        fgc2.pfe = false;
        fgc2.lpj = this.lpj;
        fgc2.ahgu = this.lsk;
        fgc2.ahgv = this.lsl;
        fgc2.ahgw = this.lvi;
        fgc2.pff = this.lpr == 5 ? bov.lwm : bov.lwn;
        this.lje.aam(fgc2);
    }

    private void aaa(bnv bnv2, boolean bl) {
        SFGUID sFGUID = new SFGUID(bnv2.axt(), net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
        fgc fgc2 = (fgc)this.MessageDelegator.aap(19979, this.lje.getGUID(), sFGUID);
        fgc2.pfg = bl;
        fgc2.ahgs = 1;
        fgc2.lpr = this.lpr;
        fgc2.lsd = this.lvh;
        fgc2.ahgt = this.lpg;
        if (this.lpg) {
            fgc2.pfk = this.lvc;
            fgc2.pfl = this.lvd;
        }
        if (this.lpz != null && this.lje.eey().ama(this.lpz) != null) {
            bof bof2 = this.lje.eey().alz(this.lpz);
            fgc2.pfh = bof2.dxa();
            fgc2.pfi = bof2.dxc();
            fgc2.pfj = (int)bof2.ehw();
        } else {
            if (bl) assert (false);
            fgc2.pfh = null;
            fgc2.pfi = null;
            fgc2.pfj = 0;
        }
        fgc2.pfe = false;
        fgc2.lpj = this.lpj;
        fgc2.ahgu = this.lsk;
        fgc2.ahgv = this.lsl;
        fgc2.ahgw = this.lvi;
        fgc2.pff = this.lpr == 5 ? bov.lwm : bov.lwn;
        this.MessageDelegator.abd(fgc2);
    }
}

