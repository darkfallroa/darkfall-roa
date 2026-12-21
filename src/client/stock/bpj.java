// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.glyph.SFGlyphRule;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bpj
extends cgf {
    private final bnl lzy;
    private final Map lzz = new HashMap();
    private int maa = 0;

    public void wgf() {
        List list = qev.abw(this.lzz);
        for (SFGUID sFGUID : list) {
            fbq fbq2 = (fbq)this.MessageDelegator.aap(13952, this.GUID, sFGUID);
            fbq2.blt(bpb.clmf);
            fbq2.ahp(this.lzy.getGUID());
            fbq2.bgu(this.lzy.getGUID());
            fbq2.cbh(this.lzy.awc());
            this.MessageDelegator.abc(fbq2);
        }
        if (!list.isEmpty()) {
            nhv.aav(2, "SFClanGlyphManager", "releaseAllForDisband() deleted clan " + String.valueOf(this.lzy.getGUID()) + " ('" + this.lzy.awc() + "') released " + list.size() + " glyph(s)");
        }
        this.lzz.clear();
    }

    public bpj(bnl bnl2) {
        this.lzy = bnl2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24069: {
                this.aaa((fip)sFMessageBase);
                break;
            }
            case 13954: {
                faa faa2 = (faa)sFMessageBase;
                if (faa2.hqo() == faa.agnn) {
                    this.aaa((faa)sFMessageBase);
                    break;
                }
                if (faa2.hqo() == faa.agno) {
                    this.aac(faa2);
                    break;
                }
                if (faa2.hqo() != faa.agnq) break;
                this.aab((faa)sFMessageBase);
                break;
            }
            case 13955: {
                this.aaa((fab)sFMessageBase);
                break;
            }
            case 17431: {
                this.aaa((epj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fip fip2) {
        if (fip2.afnn != 6) {
            return;
        }
        int n = (int)((float)fip2.ahmk * 0.9f);
        if (n <= 0) {
            nhv.acz("SFClanGlyphManager", "handleControlPointClanUpdateMessage() Gold less than 0 taxPay: " + n);
            return;
        }
        if (n > 9000) {
            nhv.acz("SFClanGlyphManager", "handleControlPointClanUpdateMessage() Gold more than 9000 taxPay: " + n);
            return;
        }
        this.lzy.acc(SFResourceConstants.ukv, n);
        cei[] ceiArray = new cei[]{new cei(SFResourceConstants.ukv, n, true)};
        gta gta2 = (gta)this.MessageDelegator.aap(3585, this.getGUID(), net.bpgk);
        gta2.esz = this.lzy.getGUID();
        gta2.ahx = fip2.ahmm;
        gta2.ObjectType = 6;
        gta2.zdi = ceiArray;
        this.MessageDelegator.abd(gta2);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.erg();
    }

    public void awy(int n) {
        this.maa = n;
    }

    public int erf() {
        return this.maa;
    }

    private void aaa(faa faa2) {
        bpi[] bpiArray = new bpi[]{};
        if (!this.lzz.isEmpty()) {
            bpiArray = this.lzz.values().toArray(new bpi[0]);
        }
        fab fab2 = (fab)this.MessageDelegator.aap(13955, this.GUID, faa2.aej());
        fab2.aaa(bpiArray);
        fab2.awy(this.maa);
        this.MessageDelegator.abd(fab2);
    }

    private void aab(faa faa2) {
        this.maa = faa2.kun();
        this.lzy.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GLYPH_UPDATED_USAGE_COST, new nmc("" + this.maa));
    }

    private void aaa(epj epj2) {
        bpi bpi2 = epj2.kqt();
        if (epj2.hqo() == epj.afst) {
            this.aan(bpi2.era(), bpi2.erb());
        } else if (epj2.hqo() == epj.afsu) {
            this.aaa(bpi2, epj2.fkx());
        }
    }

    private void aan(SFGUID sFGUID, String string) {
        bpi bpi2 = (bpi)this.lzz.remove(sFGUID);
        if (bpi2 == null) {
            nhv.acy("SFClanGlyphManager", "handleLostGlyph() could not find glyphInfo");
            return;
        }
        this.lzy.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_LOST_GLYPH, new nly(string));
    }

    private void aaa(bpi bpi2, SFGUID sFGUID) {
        nhv.acv("SFClanGlyphManager", "handleWonGlyph() clan " + String.valueOf(this.lzy.getGUID()) + " gets ownership of glyph " + String.valueOf(bpi2.era()));
        this.lzz.put(bpi2.era(), bpi2);
        bnv bnv2 = this.lzy.aks(sFGUID);
        String string = "Your clan";
        if (bnv2 != null) {
            string = bnv2.egt();
        }
        this.lzy.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CLAN_CAPTURE_GLYPH, new nly(string), new nly(bpi2.erb()));
    }

    private void erg() {
        faa faa2 = (faa)this.MessageDelegator.aap(13954, this.GUID, net.acu(net.tzr, 101));
        faa2.blt(faa.agnp);
        faa2.ahp(this.lzy.getGUID());
        this.MessageDelegator.abc(faa2);
    }

    private void aac(faa faa2) {
        faa2.aal(this.getGUID());
        faa2.bfa(faa2.era());
        this.MessageDelegator.abc(faa2);
    }

    private void aaa(fab fab2) {
        if (!fab2.bsg()) {
            this.lzy.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Rune Glyph failed to update."));
            return;
        }
        if (fab2.hqo() == fab.agnu) {
            for (bpi bpi2 : fab2.kup()) {
                this.lzz.put(bpi2.era(), bpi2);
                nhv.acv("SFClanGlyphManager", "handleClanGlyphResponseMessage() loading from persistence: " + String.valueOf(bpi2.era()));
            }
            return;
        }
        bpi bpi3 = fab2.kup()[0];
        if (bpi3 == null) {
            return;
        }
        bpi bpi4 = (bpi)this.lzz.get(fab2.era());
        if (bpi4 == null) {
            return;
        }
        SFGlyphRule sFGlyphRule = SFGlyphRule.getValuesArray()[bpi3.erc()];
        bpi4.aww(bpi3.erc());
        bpi4.awx(bpi3.ere());
        bpi4.aix(bpi3.erd());
        this.lzy.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly(bpi4.erb() + " Rune Glyph rule set to: " + sFGlyphRule.getDisplayName() + " tax override: " + bpi4.erd() + " tax amount: " + bpi4.ere()));
    }
}

