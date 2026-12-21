// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.UUID;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterConfig;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterEntry;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterStockRow;
import spenefett.gamelogic.framework.object.inventory.SFItemBaseManager;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class rjm {
    public static final int cnef = 0x4E000000;
    private static final int cneg = 0xFFFFFF;
    private static final long cneh = 30000L;
    private static final int cnei = 0;
    private static final int cnej = 1;
    private static final int cnek = 2;
    private static final int cnel = 3;
    private final aiq cnem;
    private int Sequence = 0;
    private int lrz = 0;
    private int agaa = -1;
    private long cnen = 0L;
    private long cneo = 0L;
    private SFFactionQuartermasterStockRow cnep = null;
    private int clih = 0;
    private int asm = 0;
    private int cneq = -1;
    private int cner = -1;
    private long cnes = 0L;
    private int cnet = 0;
    private int cneu = -1;
    private static final rix cnev = new rjn();

    public rjm(aiq aiq2) {
        this.cnem = aiq2;
    }

    public static boolean exr(int n) {
        return (n & 0xFF000000) == 0x4E000000;
    }

    public void abe(int n, int n2, int n3, int n4) {
        try {
            SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow;
            if (nju.cjmg || !this.cnem.awu()) {
                return;
            }
            SFFactionQuartermasterConfig sFFactionQuartermasterConfig = SFGamelogicInfo.yro();
            if (!sFFactionQuartermasterConfig.isEnabled()) {
                nhv.aav(5, "SFFactionWarQuartermaster", "purchase refused: quartermasters are off on this node");
                return;
            }
            long l = System.currentTimeMillis();
            SFFactionQuartermasterEntry sFFactionQuartermasterEntry = sFFactionQuartermasterConfig.entryForAlliance(n);
            SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow2 = sFFactionQuartermasterStockRow = n4 >= 0 ? sFFactionQuartermasterConfig.rowAt(sFFactionQuartermasterEntry, n4, n2) : sFFactionQuartermasterConfig.rowFor(sFFactionQuartermasterEntry, n2);
            if (sFFactionQuartermasterStockRow == null && n4 >= 0) {
                nhv.aav(5, "SFFactionWarQuartermaster", "character " + this.utg() + ": stock row " + n4 + " of alliance " + n + " is not resource " + n2 + "; refused");
            }
            int n5 = SFRaceAlliance.getRaceAllianceFromRaceType(this.cnem.axu()).ordinal();
            int n6 = rjk.aaa(this.lrz != 0, n5, this.cnem.isLawful(), n, sFFactionQuartermasterStockRow != null);
            switch (n6) {
                case 0: {
                    break;
                }
                case 1: {
                    nhv.aav(3, "SFFactionWarQuartermaster", "purchase ignored for character " + this.utg() + ": another purchase is still in progress");
                    return;
                }
                case 2: 
                case 3: {
                    SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(n);
                    if (sFRaceAlliance != null && sFRaceAlliance != SFRaceAlliance.UNKNOWN) {
                        this.cnem.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_QM_REFUSED_ALLIANCE, sFRaceAlliance.getDisplayUtterance());
                    }
                    return;
                }
                default: {
                    nhv.aav(5, "SFFactionWarQuartermaster", "character " + this.utg() + " asked quartermaster of alliance " + n + " for resource " + n2 + ", which it does not sell");
                    return;
                }
            }
            int n7 = rjk.and(n3, sFFactionQuartermasterStockRow.MaxPerPurchase);
            long l2 = rjk.ang(sFFactionQuartermasterStockRow.aqwa, n7);
            if (l2 > Integer.MAX_VALUE) {
                nhv.aav(5, "SFFactionWarQuartermaster", "purchase refused: cost " + l2 + " is out of range");
                return;
            }
            int n8 = 0;
            if (sFFactionQuartermasterStockRow.MinRank > 0) {
                rjr rjr2 = rjr.aac(SFGamelogicInfo.yrm());
                int n9 = n8 = rjr2.isValid() ? rjr2.exv(sFFactionQuartermasterStockRow.MinRank - 1) : -1;
                if (n8 <= 0) {
                    this.cnem.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_QM_RANK_TOO_LOW, new nls(sFFactionQuartermasterStockRow.MinRank));
                    return;
                }
            }
            if (sFFactionQuartermasterStockRow.Skin != null) {
                String string;
                int n10;
                boolean bl;
                Boolean bl2 = (bl = SFResourceConstants.fdn(sFFactionQuartermasterStockRow.ResourceType)) ? this.cnem.wfs().cik(sFFactionQuartermasterStockRow.Skin) : this.cnem.azl().cnt(sFFactionQuartermasterStockRow.Skin);
                if (riu.aaa(bl, bl2, !bl && this.cnem.azl().xrd())) {
                    this.cnem.azl().kfg();
                }
                if ((n10 = riu.aaa(bl, bl2, string = bl ? this.cnem.wfs().cij(sFFactionQuartermasterStockRow.Skin) : null)) == 1) {
                    this.cnem.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_QM_SKIN_OWNED, rjm.aaa(sFFactionQuartermasterStockRow));
                    return;
                }
                if (n10 != 0) {
                    this.cnem.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_QM_SKIN_UNAVAILABLE, rjm.aaa(sFFactionQuartermasterStockRow));
                    return;
                }
            }
            this.cnep = sFFactionQuartermasterStockRow;
            this.clih = n7;
            this.asm = (int)l2;
            this.Sequence = this.Sequence + 1 & 0xFFFFFF;
            this.cneo = rjk.aaf(l, this.Sequence);
            this.agaa = 0x4E000000 | this.Sequence;
            this.lrz = 1;
            this.cnen = l;
            this.ckj(rjl.aaa(SFDarkfallConfig.abkw, SFDarkfallConfig.abkx, this.utg(), this.cnem.awb(), n5, sFFactionQuartermasterStockRow.Resource, sFFactionQuartermasterStockRow.gjm * n7, this.asm, this.cneo, SFGamelogicInfo.yrm().getPointsConversionRate(), n8));
        }
        catch (RuntimeException runtimeException) {
            this.aab("tryBuy", runtimeException);
            this.reset();
        }
    }

    public void acm(man man2) {
        try {
            if (man2.qqw() == this.cner) {
                this.aax(man2.qrc());
                return;
            }
            if (man2.qqw() == this.cneu) {
                noo noo2 = man2.qrc();
                this.cneu = -1;
                if (noo2 == null || noo2.lrj() != 0 || noo2.sqm() != 1) {
                    nhv.aav(5, "SFFactionWarQuartermaster", "late refund failed: token " + this.cnes + ", cost " + this.cnet + ", character " + this.utg() + " - refund by hand");
                }
                this.cnem.uxq().aek(System.currentTimeMillis());
                return;
            }
            if (man2.qqw() != this.agaa) {
                return;
            }
            noo noo3 = man2.qrc();
            long l = System.currentTimeMillis();
            if (this.lrz == 1) {
                if (noo3 == null || noo3.lrj() != 0) {
                    nhv.aav(5, "SFFactionWarQuartermaster", "charge failed for character " + this.utg() + (String)(noo3 == null ? "" : ": error " + noo3.lrj()) + "; nothing was charged");
                    this.reset();
                    return;
                }
                if (noo3.sqm() == 1) {
                    this.cnem.uxq().ext(this.asm);
                    this.cneq = this.acv(this.cnep.ResourceType, this.cnep.Skin);
                    this.lrz = 2;
                    this.cnen = l;
                    this.wuc();
                    return;
                }
                int n = riv.aab(this.cnem, 4689, 0);
                if (rjk.ane(n, this.cnep.MinRank) == 5) {
                    this.cnem.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_QM_RANK_TOO_LOW, new nls(this.cnep.MinRank));
                } else {
                    this.cnem.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_QM_NOT_ENOUGH_POINTS, new nls(this.asm), new nls(riv.aab(this.cnem, 4688, 0)));
                }
                this.reset();
                return;
            }
            if (this.lrz == 3) {
                if (noo3 == null || noo3.lrj() != 0 || noo3.sqm() != 1) {
                    nhv.aav(5, "SFFactionWarQuartermaster", "refund failed: token " + this.cneo + ", cost " + this.asm + ", character " + this.utg() + (String)(noo3 == null ? "" : " (error " + noo3.lrj() + ", rows " + noo3.sqm() + ")") + " - refund by hand");
                } else {
                    nhv.aav(3, "SFFactionWarQuartermaster", "refunded token " + this.cneo + " (" + this.asm + " faction points) to character " + this.utg());
                }
                this.cnem.uxq().aek(l);
                this.reset();
            }
        }
        catch (RuntimeException runtimeException) {
            this.aab("handleSqlResult", runtimeException);
            this.reset();
        }
    }

    public boolean aab(fwx fwx2) {
        try {
            if (this.lrz != 2 || fwx2 == null || fwx2.hqo() != this.agaa) {
                return false;
            }
            this.aaa(System.currentTimeMillis(), fwx2.aikq);
            return true;
        }
        catch (RuntimeException runtimeException) {
            this.aab("handleItemsCreated", runtimeException);
            this.reset();
            return true;
        }
    }

    public void adf(long l) {
        try {
            if (this.lrz == 0 || l - this.cnen < 30000L) {
                return;
            }
            switch (this.lrz) {
                case 1: {
                    nhv.aav(5, "SFFactionWarQuartermaster", "no reply to a charge: token " + this.cneo + " (" + this.asm + " faction points, character " + this.utg() + "); a late paid reply will be refunded");
                    this.cner = this.agaa;
                    this.cnes = this.cneo;
                    this.cnet = this.asm;
                    this.reset();
                    break;
                }
                case 2: {
                    this.aaa(l, null);
                    break;
                }
                default: {
                    nhv.aav(5, "SFFactionWarQuartermaster", "refund reply lost: token " + this.cneo + ", cost " + this.asm + ", character " + this.utg());
                    this.reset();
                    break;
                }
            }
        }
        catch (RuntimeException runtimeException) {
            this.aab("tick", runtimeException);
            this.reset();
        }
    }

    private void aax(noo noo2) {
        this.cner = -1;
        if (noo2 == null || noo2.lrj() != 0 || noo2.sqm() != 1) {
            nhv.aav(3, "SFFactionWarQuartermaster", "late charge reply for token " + this.cnes + ": nothing was charged");
            return;
        }
        nhv.aav(5, "SFFactionWarQuartermaster", "late charge reply for token " + this.cnes + " (" + this.cnet + " faction points, character " + this.utg() + "): nothing was delivered, refunding");
        this.cnem.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_QM_REFUNDED, new nls(this.cnet));
        this.Sequence = this.Sequence + 1 & 0xFFFFFF;
        this.cneu = 0x4E000000 | this.Sequence;
        this.acv(rjl.aaa(SFDarkfallConfig.abkw, SFDarkfallConfig.abkx, this.utg(), this.cnes), this.cneu);
    }

    private void aaa(long l, Boolean bl) {
        int n = this.cnep.gjm * this.clih;
        int n2 = this.acv(this.cnep.ResourceType, this.cnep.Skin);
        int n3 = rjk.aaa(this.cneq, n2, n, bl);
        int n4 = rjk.anf(this.cneq, n2);
        if (n3 == 3) {
            nhv.aav(5, "SFFactionWarQuartermaster", "delivery not confirmed for token " + this.cneo + " (" + n + " " + this.cnep.Resource + ", character " + this.utg() + ", carried " + this.cneq + " -> " + n2 + ", created " + bl + "); charged, not refunded - check by hand");
            this.cnem.uxq().aek(l);
            this.reset();
            return;
        }
        if (n3 == 0) {
            this.cnem.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_QM_BOUGHT, new nls(n), this.wud(), new nls(this.asm));
            this.cnem.uxq().aek(l);
            this.reset();
            return;
        }
        if (n3 == 1) {
            nhv.aav(5, "SFFactionWarQuartermaster", "part delivery: " + n4 + " of " + n + " " + this.cnep.Resource + " for character " + this.utg() + ", token " + this.cneo + " - not refunded");
            this.cnem.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_QM_BOUGHT, new nls(n4), this.wud(), new nls(this.asm));
            this.cnem.uxq().aek(l);
            this.reset();
            return;
        }
        nhv.aav(5, "SFFactionWarQuartermaster", "nothing delivered for token " + this.cneo + " (" + n + " " + this.cnep.Resource + ", character " + this.utg() + "); refunding " + this.asm + " faction points");
        this.cnem.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_QM_REFUNDED, new nls(this.asm));
        this.Sequence = this.Sequence + 1 & 0xFFFFFF;
        this.agaa = 0x4E000000 | this.Sequence;
        this.lrz = 3;
        this.cnen = l;
        this.ckj(rjl.aaa(SFDarkfallConfig.abkw, SFDarkfallConfig.abkx, this.utg(), this.cneo));
    }

    private void wuc() {
        fww fww2 = (fww)this.cnem.getMessageDelegator().aap(7955, this.cnem.getGUID(), this.cnem.getGUID());
        fww2.ResourceTypes = new int[]{this.cnep.ResourceType};
        fww2.ahtg = new int[]{this.cnep.gjm * this.clih};
        if (this.cnep.Skin != null) {
            dem dem2 = SFResourceConstants.bsp(this.cnep.ResourceType);
            String string = SFResourceConstants.fdn(this.cnep.ResourceType) ? UUID.randomUUID().toString() : null;
            fww2.aiko = new afn[]{new afn(riu.aaa(dem2 != null ? dem2.bpj() : null, this.cnep.Skin, string))};
        }
        fww2.acom = true;
        fww2.blt(this.agaa);
        this.cnem.receiveMessage(fww2);
    }

    private void ckj(String string) {
        this.acv(string, this.agaa);
    }

    private void acv(String string, int n) {
        mam mam2 = (mam)this.cnem.getMessageDelegator().aaq(259, this.cnem.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(n);
        mam2.blh(string);
        this.cnem.getMessageDelegator().aab(mam2);
    }

    private int acv(int n, String string) {
        cem cem2;
        cux cux2 = this.cnem.axi();
        if (cux2 == null || cux2.hag() == null || !(cux2.hag().fgb() instanceof cec)) {
            return -1;
        }
        SFItemBaseManager sFItemBaseManager = ((cec)cux2.hag().fgb()).fmi();
        cem cem3 = cem2 = sFItemBaseManager == null ? null : sFItemBaseManager.fri();
        if (cem2 == null) {
            return -1;
        }
        int n2 = riw.aaa(cem2.frv(), cnev, n, string);
        cem cem4 = sFItemBaseManager.frh();
        if (cem4 != null && cem4 != cem2) {
            n2 += riw.aaa(cem4.frv(), cnev, n, string);
        }
        return n2;
    }

    private nmc wud() {
        if (this.cnep.Skin != null) {
            return rjm.aaa(this.cnep);
        }
        return new nmc("display_name_" + this.cnep.Resource);
    }

    private static nmc aaa(SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow) {
        return SFResourceConstants.fdn(sFFactionQuartermasterStockRow.ResourceType) ? new nmc("cosmetic_name_" + sFFactionQuartermasterStockRow.Skin) : new nmc(sFFactionQuartermasterStockRow.Skin);
    }

    private int utg() {
        return this.cnem.getGUID().getObjectSpaceGUID();
    }

    private static String eww(int n) {
        switch (n) {
            case 0: {
                return "IDLE";
            }
            case 1: {
                return "CHARGING";
            }
            case 2: {
                return "DELIVERING";
            }
            case 3: {
                return "REFUNDING";
            }
        }
        return String.valueOf(n);
    }

    private void reset() {
        this.lrz = 0;
        this.agaa = -1;
        this.cnep = null;
        this.clih = 0;
        this.asm = 0;
        this.cneq = -1;
    }

    private void aab(String string, RuntimeException runtimeException) {
        nhv.aav(5, "SFFactionWarQuartermaster", string + "() failed in phase " + rjm.eww(this.lrz) + ": character " + (this.cnem.getGUID() != null ? this.utg() : -1) + ", token " + this.cneo + ", cost " + this.asm + ", units " + this.clih + ", resource " + (this.cnep != null ? this.cnep.Resource : "none") + ": " + String.valueOf(runtimeException));
        nhv.aad("SFFactionWarQuartermaster", runtimeException);
    }
}

