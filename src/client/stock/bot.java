// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bot
extends cgf {
    private final bnl lvl;
    private final bov lvm;
    private SFGUID lpe;
    private String lpf;
    private SFGUID lvn;
    private String lvo;
    private String lvp;
    private boolean lvq;
    private int lve = 0;
    private SFClanAccessLevelType lvr = null;
    private SFGUID lpz = null;
    private int lvg = 0;
    private double lpj = 0.0;
    private int lvh = 0;
    private int lpr = 0;
    private SFVector3[] lsl = null;
    private String[] lsk = null;
    private int[] lvi = null;
    private long lvj = -1L;
    private int lqd;
    private int lqe;
    private boolean lvs = false;
    private boolean lql = false;
    private Map lvt = ner.rzk();

    public bot(bnl bnl2, bov bov2) {
        this.lvl = bnl2;
        this.lvm = bov2;
    }

    private void biv() {
        this.lvs = false;
        this.lql = false;
        this.lvt.clear();
        if (this.lpz != null) {
            this.anf(this.lpz);
            this.lvm.aaq(this.lpz, true);
        }
        this.lvl.efe().aoc(this.lpe);
        this.lvm.lwg = false;
        this.lpe = null;
        this.lpf = null;
        this.lpz = null;
        this.lvg = 0;
        this.lpj = 0.0;
        this.lpr = 0;
        this.lvh = 0;
        this.lvj = -1L;
        this.lsl = null;
        this.lsk = null;
        this.lvi = null;
        this.lve = 0;
        this.aio(false);
        this.lqd = 0;
        this.lqe = 0;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.lpe != null) {
            assert (this.lpr != 0);
            this.lvm.adk(this.lvm.epv() - sFGameTime.FrameTime);
            if (this.lpr == 1) {
                if (this.lpj + 3600.0 < this.MessageDelegator.fcs().TotalTime) {
                    this.lpr = 2;
                    this.lvm.aaq(this.lpz, bpa.aws(this.lpr));
                    this.lvl.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONE_PLACEMENT_OVER);
                    this.aio(true);
                }
            } else if (this.lpr == 2) {
                if (this.lvm.epv() <= 0.0) {
                    this.lpj = this.MessageDelegator.fcs().TotalTime;
                    this.lpr = 3;
                    this.lvm.aaq(this.lpz, bpa.aws(this.lpr));
                    this.ekm();
                    this.aio(true);
                }
            } else if (this.lpr == 3) {
                if (this.lpj + 3600.0 < this.MessageDelegator.fcs().TotalTime) {
                    if (this.ekj() < this.lqe) {
                        if (!this.lvs) {
                            int n = this.lqe - this.ekj();
                            this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_NOT_ENOUGH_WALLS_DESTROYED_DEFENDER, new nmc(this.lpf), new nmc(Integer.toString(n)), this.lvl.eey().amb(this.lpz));
                            this.lvs = true;
                        }
                        double d = this.lpj + 3600.0;
                        if ((d += 7200.0) < this.MessageDelegator.fcs().TotalTime) {
                            this.lvm.aap(this.lpz, false);
                            this.eke();
                            this.biv();
                        }
                    } else {
                        this.lpr = 4;
                        this.lvm.aap(this.lpz, true);
                        this.lvm.aaq(this.lpz, bpa.aws(this.lpr));
                        this.epm();
                        this.aio(true);
                    }
                }
            } else {
                assert (this.lpr == 4);
                if (this.lpj + 7200.0 + 3600.0 < this.MessageDelegator.fcs().TotalTime) {
                    this.lvm.aap(this.lpz, false);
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
            case 19974: {
                this.aaa((ffq)sFMessageBase);
                break;
            }
            case 19985: {
                this.aaa((ffj)sFMessageBase);
                break;
            }
            case 19987: {
                this.aaa((fhg)sFMessageBase);
                break;
            }
            case 19986: {
                this.aaa((fha)sFMessageBase);
                break;
            }
            case 19988: {
                this.aaa((fhe)sFMessageBase);
                break;
            }
            case 19991: {
                this.aaa((fft)sFMessageBase);
                break;
            }
            case 19993: {
                this.aaa((fhl)sFMessageBase);
                break;
            }
            case 19994: {
                this.aaa((ffl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fhl fhl2) {
        if (this.lpr != 1 && this.lpr != 2) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - fhl2.ahks + fhl2.ahkr;
        this.lvm.adk(d);
        this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_COUTDOWN_TIME_EXTENDED, new nmc(fhl2.fnw));
        this.aio(true);
    }

    public boolean ejz() {
        return this.lpe != null;
    }

    public boolean amp(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false);
            return false;
        }
        return this.lpe != null && this.lpe.equals(sFGUID);
    }

    private void aaa(ffx ffx2) {
        if (this.lvm.lwg) {
            this.aaa(ffx2, false, 2, 0.0);
            return;
        }
        if (this.lpe != null || this.lvl.efq().ejz()) {
            this.aaa(ffx2, false, 2, 0.0);
            return;
        }
        if (!this.lvl.efe().aob(ffx2.kxo())) {
            this.aaa(ffx2, false, 1, 0.0);
            return;
        }
        if (!this.lvl.akw(ffx2.kxp())) {
            this.aaa(ffx2, false, 3, 0.0);
            return;
        }
        double d = this.lvl.efq().epu() + 1.0 - this.MessageDelegator.fcs().TotalTime;
        if (d > 0.0) {
            this.aaa(ffx2, false, 4, d);
            return;
        }
        this.lpe = ffx2.kxo();
        assert (this.lpe != null);
        this.lpf = ffx2.kxq();
        assert (this.lpf != null);
        this.lvn = ffx2.kxr();
        assert (this.lvn != null);
        this.lvo = ffx2.kxs();
        this.lvp = ffx2.kxt();
        this.lvr = SFClanAccessLevelType.getValueByOrdinal(ffx2.kxu());
        this.lvq = ffx2.kxx();
        this.lve = ffx2.kxy();
        this.lvj = ffx2.kxv();
        this.lpj = ffx2.eij();
        this.lpr = 1;
        this.lsk = ffx2.elp();
        this.lsl = ffx2.elq();
        this.lvi = ffx2.kxw();
        this.aaa(ffx2, true, 0, 0.0);
        double d2 = nhd.aae(this.MessageDelegator.fcs().TotalTime - this.lpj, 0.0, Double.MAX_VALUE);
        this.lvm.adk(79200.0 - d2);
        this.lpz = ffx2.kxp();
        this.lvg = (int)this.lvl.eey().alz(this.lpz).ehw();
        this.lvm.aaq(this.lpz, bpa.aws(this.lpr));
        if (!this.lvq) {
            this.epn();
        } else {
            this.epo();
        }
        this.aio(true);
        this.ane(this.lpz);
    }

    private void aaa(fft fft2) {
        ffv ffv2 = (ffv)this.MessageDelegator.aap(19992, this.lvl.getGUID(), fft2.aej());
        this.MessageDelegator.aab(fft2, ffv2);
        if (this.lpe != null || this.lvl.efq().ejz()) {
            assert (false);
            ffv2.agf = false;
            this.MessageDelegator.abd(ffv2);
            return;
        }
        if (!this.lvl.akw(fft2.lpz)) {
            assert (false);
            ffv2.agf = false;
            this.MessageDelegator.abd(ffv2);
            return;
        }
        this.lpe = fft2.ahev;
        assert (this.lpe != null);
        this.lpf = fft2.ahew;
        assert (this.lpf != null);
        this.lvn = fft2.lqf;
        assert (this.lvn != null);
        this.lvo = fft2.lqg;
        this.lvp = fft2.lqh;
        this.lvr = SFClanAccessLevelType.getValueByOrdinal(fft2.ahey);
        this.lvq = fft2.lvq;
        this.lve = fft2.lve;
        this.lvj = fft2.ahex;
        this.lpj = fft2.lnr;
        this.lpr = fft2.lpr;
        this.lsk = fft2.lsk;
        this.lsl = fft2.lsl;
        this.lvi = fft2.lvi;
        this.lpz = fft2.lpz;
        this.lvg = (int)this.lvl.eey().alz(this.lpz).ehw();
        this.lvm.adk(fft2.ahez);
        ffv2.agf = true;
        this.MessageDelegator.abd(ffv2);
        this.lvm.aaq(this.lpz, bpa.aws(this.lpr));
        this.ane(this.lpz);
    }

    private void ane(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false);
            return;
        }
        ffi ffi2 = (ffi)this.MessageDelegator.aap(19984, this.lvl.getGUID(), sFGUID);
        ffi2.ahde = true;
        ffi2.ahdd = SFResourceConstants.uxz;
        this.MessageDelegator.abd(ffi2);
    }

    private void anf(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false);
            return;
        }
        ffi ffi2 = (ffi)this.MessageDelegator.aap(19984, this.lvl.getGUID(), sFGUID);
        ffi2.ahde = false;
        ffi2.ahdd = SFResourceConstants.uxz;
        this.MessageDelegator.abd(ffi2);
    }

    private void epn() {
        nmc nmc2 = new nmc(this.lvl.awc());
        nmc nmc3 = new nmc(this.lpf);
        Float f = new Float(Math.round(22.0));
        nmc nmc4 = new nmc(f.toString());
        nmc nmc5 = this.lvl.eey().amb(this.lpz);
        this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_INITIATED, nmc3, nmc2, nmc4, nmc5);
    }

    private void epo() {
        nmc nmc2 = new nmc(this.lvl.awc());
        nmc nmc3 = new nmc(this.lpf);
        Float f = new Float(Math.round(22.0));
        nmc nmc4 = new nmc(f.toString());
        nmc nmc5 = this.lvl.eey().amb(this.lpz);
        this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_INITIATED, nmc3, nmc2, nmc4, nmc5);
    }

    private void aaa(ffx ffx2, boolean bl, int n, double d) {
        ffz ffz2 = (ffz)this.MessageDelegator.aap(19972, this.getGUID(), ffx2.aej());
        this.MessageDelegator.aab(ffx2, ffz2);
        ffz2.avm(bl);
        ffz2.cmp(n);
        ffz2.ahp(this.lvl.getGUID());
        ffz2.acy(this.lvl.awc());
        ffz2.agk(d);
        this.MessageDelegator.abd(ffz2);
    }

    private void epp() {
    }

    private fgc aip(boolean bl) {
        fgc fgc2 = (fgc)this.MessageDelegator.aap(19979, this.lvl.getGUID(), net.bper);
        fgc2.pfg = bl;
        fgc2.ahgs = 1;
        fgc2.lpr = this.lpr;
        fgc2.ahgt = false;
        fgc2.ahgx = this.lvq;
        fgc2.lsd = this.lvh;
        fgc2.pfe = false;
        fgc2.pfv = this.lqe;
        fgc2.pfw = this.lqd;
        fgc2.ahgy = this.ekj();
        fgc2.lsp = null;
        fgc2.lso = null;
        if (!bl) {
            return fgc2;
        }
        if (this.lpz != null && this.lvl.eey().ama(this.lpz) != null) {
            bof bof2 = this.lvl.eey().alz(this.lpz);
            fgc2.pfh = bof2.dxa();
            fgc2.pfi = bof2.dxc();
            fgc2.pfj = (int)bof2.ehw();
        } else {
            if (bl) assert (false);
            fgc2.pfh = null;
            fgc2.pfi = null;
            fgc2.pfj = 0;
        }
        fgc2.lpj = this.lpj;
        fgc2.ahgu = this.lsk;
        fgc2.ahgv = this.lsl;
        fgc2.ahgw = this.lvi;
        if (this.lpr == 1) {
            fgc2.pff = 3600.0;
        } else if (this.lpr == 2) {
            fgc2.pff = this.lvm.epv();
            fgc2.lpj = this.MessageDelegator.fcs().TotalTime;
        } else if (this.lpr == 3) {
            fgc2.pff = 3600.0;
            this.aaa(fgc2);
        } else {
            assert (this.lpr == 4);
            fgc2.pff = 10800.0;
            this.aaa(fgc2);
        }
        return fgc2;
    }

    private void aaa(fgc fgc2) {
        if (!this.lvt.isEmpty()) {
            int[] nArray = new int[this.lvt.size()];
            SFVector3[] sFVector3Array = new SFVector3[this.lvt.size()];
            int n = 0;
            for (nhz nhz2 : this.lvt.values()) {
                nArray[n] = (Integer)nhz2.bszv;
                sFVector3Array[n] = (SFVector3)nhz2.bszw;
                ++n;
            }
            fgc2.lso = nArray;
            fgc2.lsp = sFVector3Array;
        }
    }

    private void aio(boolean bl) {
        fgc fgc2 = this.aip(bl);
        this.lvl.aam(fgc2);
    }

    private void aaa(bnv bnv2, boolean bl) {
        SFGUID sFGUID = new SFGUID(bnv2.axt(), net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
        fgc fgc2 = this.aip(bl);
        fgc2.bfa(sFGUID);
        this.MessageDelegator.abd(fgc2);
    }

    private void aaa(ffh ffh2) {
        if (this.lpe == null) {
            return;
        }
        assert (this.lvl.akw(ffh2.bod()));
        this.aaa(ffh2.bod(), ffh2.dxa(), this.lpe, this.lpf, ffh2.dzz());
        this.aik(3);
        this.ekb();
        this.biv();
    }

    protected void aaa(SFGUID sFGUID, String string, SFGUID sFGUID2, String string2, int n) {
        ewc ewc2 = (ewc)this.MessageDelegator.aap(18696, this.getGUID(), sFGUID);
        ewc2.avz(false);
        ewc2.ahp(sFGUID2);
        ewc2.acy(string2);
        ewc2.blt(2);
        ewc2.avf(true);
        ewc2.ahy(false);
        ewc2.awa(true);
        this.MessageDelegator.abd(ewc2);
        this.aaa(sFGUID2, string2, n, 0, sFGUID, string, true);
    }

    protected void aik(int n) {
        assert (this.lpe != null);
        ffq ffq2 = (ffq)this.MessageDelegator.aap(19974, this.getGUID(), this.lpe);
        ffq2.cmh(n);
        this.MessageDelegator.abd(ffq2);
    }

    private void ekb() {
        nmc nmc2 = new nmc(this.lvl.awc());
        nmc nmc3 = new nmc(this.lpf);
        this.lvl.efq().adj(this.MessageDelegator.fcs().TotalTime);
        this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_LOST_DEFENDER, nmc2, nmc3);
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

    private void aaa(ewd ewd2) {
        assert (ewd2.hqo() == 2);
        assert (ewd2.kqb());
    }

    private void aaa(ffq ffq2) {
        if (this.lpe != null) {
            if (ffq2.agoz == 5) {
                this.ekd();
                if (!this.lvq) {
                    this.lvl.acc(SFResourceConstants.ukv, this.lve);
                    cei[] ceiArray = new cei[]{new cei(SFResourceConstants.ukv, this.lve, true)};
                    gta gta2 = (gta)this.MessageDelegator.aap(3585, this.getGUID(), net.bpgk);
                    gta2.esz = this.lvl.getGUID();
                    gta2.ObjectType = 4;
                    gta2.zdi = ceiArray;
                    gta2.aayw = this.lpe;
                    this.MessageDelegator.abd(gta2);
                }
            } else {
                this.ekc();
                if (!this.lvq) {
                    this.lvl.acc(SFResourceConstants.ukv, this.lve);
                    cei[] ceiArray = new cei[]{new cei(SFResourceConstants.ukv, this.lve, true)};
                    gta gta3 = (gta)this.MessageDelegator.aap(3585, this.getGUID(), net.bpgk);
                    gta3.esz = this.lvl.getGUID();
                    gta3.ObjectType = 4;
                    gta3.zdi = ceiArray;
                    gta3.aayw = this.lpe;
                    this.MessageDelegator.abd(gta3);
                }
            }
        }
        this.biv();
    }

    private void aaa(ffj ffj2) {
        if (this.lpe == null) {
            return;
        }
        this.lqe = ffj2.ahdh;
        this.lqd = ffj2.ahdg;
        if (this.lqd > 0) {
            ffk ffk2 = (ffk)this.MessageDelegator.aap(19980, this.lvl.getGUID(), this.lpe);
            ffk2.ahdh = this.lqe;
            ffk2.ahdg = this.lqd;
            this.MessageDelegator.abd(ffk2);
            if (this.lqe <= this.ekj()) {
                if (!this.lql) {
                    this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_ENOUGH_WALLS_DESTROYED, this.lvl.eey().amb(this.lpz));
                    this.lql = true;
                } else {
                    this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_ENOUGH_WALLS_DESTROYED_RUBBING_IT, this.lvl.eey().amb(this.lpz));
                }
            } else {
                int n = this.lqe - this.ekj();
                this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_WALL_DESTROYED, this.lvl.eey().amb(this.lpz), new nmc(Integer.toString(n)));
            }
        }
        this.aio(true);
    }

    private void ekd() {
        nmc nmc2 = new nmc(this.lvl.awc());
        nmc nmc3 = new nmc(this.lpf);
        this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY, nmc2, nmc3);
    }

    private void ekc() {
        nmc nmc2 = new nmc(this.lvl.awc());
        nmc nmc3 = new nmc(this.lpf);
        this.lvl.efq().adj(this.MessageDelegator.fcs().TotalTime);
        this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON, nmc2, nmc3);
        this.lvl.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON_GLOBAL, nmc2, nmc3);
    }

    private void aaa(fhg fhg2) {
        assert (fhg2.ahkd != null && fhg2.ahkd.length > 0);
        assert (fhg2.ahkd.length == fhg2.lsp.length);
        assert (fhg2.ahkd.length == fhg2.ahke.length);
        for (int i = 0; i < fhg2.ahkd.length; ++i) {
            this.lvt.put(fhg2.ahkd[i], new nhz(fhg2.ahke[i], fhg2.lsp[i]));
        }
        nmc nmc2 = this.lvl.eey().amb(this.lpz);
        nmc nmc3 = new nmc(Integer.toString(this.lvt.size()));
        nmc nmc4 = new nmc(this.lpf);
        if (this.lvq) {
            this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONES_ATTACKER_HAS_CITIES, nmc4, nmc3, nmc2);
        } else {
            this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONES_ATTACKER_HAS_NO_CITIES, nmc4, nmc3, nmc2);
        }
        this.aio(true);
    }

    private void aaa(fha fha2) {
        assert (fha2.ahji != null);
        assert (!this.lvt.isEmpty());
        assert (this.lvt.containsKey(fha2.ahji));
        nhz nhz2 = (nhz)this.lvt.remove(fha2.ahji);
        this.aio(true);
        nmc nmc2 = new nmc(this.lpf);
        nmc nmc3 = this.lvl.eey().amb(this.lpz);
        if (!this.lvt.isEmpty()) {
            nmc nmc4 = new nmc(Integer.toString(this.lvt.size()));
            this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONES_DEFENDER_DESTROYED_SOME_LEFT, nmc2, nmc4, nmc3);
        } else {
            this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONES_DEFENDER_DESTROYED_NO_LEFT, nmc2, nmc3);
        }
    }

    private void aaa(fhe fhe2) {
        assert (fhe2.esz != null);
        assert (fhe2.esz.equals(this.lpe));
        if (!this.ejz()) {
            return;
        }
        if (this.lpr != 1) {
            return;
        }
        this.lpr = 2;
        this.lvm.aaq(this.lpz, bpa.aws(this.lpr));
        this.lvl.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONE_PLACEMENT_OVER);
        this.aio(true);
    }

    private void aaa(ffl ffl2) {
        ffn ffn2 = (ffn)this.MessageDelegator.aap(19995, this.GUID, ffl2.aej());
        if (ffl2.bod() != null && this.lvl.efq().ang(ffl2.bod())) {
            ffl2.bfa(this.lpe);
            ffl2.aal(this.lvl.getGUID());
            this.MessageDelegator.abd(ffl2);
        }
        if (this.lpz != null) {
            this.lvm.aap(this.lpz, false);
        }
        this.biv();
        this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_GLOBAL, new nmc("Challenge aborted due to administrator intervention!"));
        ffn2.cib(2);
        this.MessageDelegator.abd(ffn2);
    }

    public void akx(SFGUID sFGUID) {
        if (this.lpe == null) {
            return;
        }
        bof bof2 = this.lvl.eey().alz(sFGUID);
        if (bof2 == null) {
            return;
        }
        this.awl((int)bof2.ehw());
        if (this.lsk == null) {
            assert (false);
            return;
        }
        boolean bl = false;
        for (int i = 0; i < this.lsk.length; ++i) {
            if (this.lsk[i] == null || !this.lsk[i].equals(bof2.dxa())) continue;
            bl = true;
            break;
        }
        if (!bl) {
            assert (false);
            return;
        }
        SFVector3[] sFVector3Array = new SFVector3[this.lsk.length - 1];
        String[] stringArray = new String[this.lsk.length - 1];
        int[] nArray = new int[this.lsk.length - 1];
        int n = 0;
        for (int i = 0; i < this.lsk.length; ++i) {
            if (this.lsk[i] != null && this.lsk[i].equals(bof2.dxa())) continue;
            stringArray[n] = this.lsk[i];
            sFVector3Array[n] = this.lsl[i];
            nArray[n] = this.lvi[i];
            ++n;
        }
        this.lsk = stringArray;
        this.lsl = sFVector3Array;
        this.lvi = nArray;
        this.aio(true);
    }

    private void awl(int n) {
        this.lvh += n;
        this.aio(true);
    }

    public void aaa(bnv bnv2) {
        if (this.lpe == null) {
            return;
        }
        if (bnv2.bla()) {
            this.aaa(bnv2, true);
        }
    }

    public void aab(bnv bnv2) {
        if (this.lpe == null) {
            return;
        }
        if (bnv2.bla()) {
            this.aaa(bnv2, false);
        }
    }

    public void aae(bnv bnv2) {
        if (this.lpe == null) {
            return;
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
        this.lvm.aap(this.lpz, false);
        this.ekd();
        this.biv();
    }

    public void ehj() {
        if (!this.ejz()) {
            return;
        }
        bof bof2 = this.lvl.eey().alz(this.lpz);
        assert (bof2 != null);
        if (bof2 != null) {
            this.aaa(this.lpz, bof2.dxa(), this.lpe, this.lpf, bof2.dxi().ordinal());
        }
        this.aik(9);
        this.ekb();
        this.biv();
    }

    protected void ekm() {
        nmc nmc2 = new nmc(this.lvl.awc());
        nmc nmc3 = new nmc(this.lpf);
        Float f = new Float(2.0);
        nmc nmc4 = new nmc(f.toString());
        nmc nmc5 = this.lvl.eey().amb(this.lpz);
        this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_ATTACK_START_DEFENDERS, nmc3, nmc2, nmc4, nmc5);
    }

    protected void epm() {
        nmc nmc2 = new nmc(this.lvl.eey().ama(this.lpz));
        this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_VULNERABLE_DEFENDER, nmc2);
    }

    private void eke() {
        nmc nmc2 = new nmc(this.lvl.awc());
        nmc nmc3 = new nmc(this.lpf);
        this.lvl.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT, nmc2, nmc3);
        this.lvl.efq().adj(this.MessageDelegator.fcs().TotalTime);
        this.biv();
    }

    private int ekj() {
        if (this.lqd <= 0) {
            return 0;
        }
        int n = (int)((double)this.lqd * 0.5);
        int n2 = this.lqd - n;
        return nhd.aad(n2, 0, this.lqd);
    }

    public boolean amr(SFGUID sFGUID) {
        return this.lpz != null && this.lpz.equals(sFGUID);
    }
}

