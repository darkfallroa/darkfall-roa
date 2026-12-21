// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bph
extends cgf {
    private final bnl lzq;
    private Map lzr = ner.rzk();

    public bph(bnl bnl2) {
        this.lzq = bnl2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24837: {
                this.aaa((fmt)sFMessageBase);
                break;
            }
            case 24838: {
                this.aaa((fmu)sFMessageBase);
                break;
            }
            case 24840: {
                this.aaa((fmr)sFMessageBase);
                break;
            }
            case 24847: {
                this.aaa((fmv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fmt fmt2) {
        bnv bnv2;
        assert (fmt2.lzm != null);
        bnv bnv3 = bnv2 = fmt2.ahlx == null ? null : this.lzq.aks(fmt2.ahlx);
        if (fmt2.agoz == 1) {
            if (bnv2 != null) {
                this.lzq.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_RE_CAPTURED_CLAN, bnv2.egq(), bnv2.egw(), new nmc(fmt2.lzo));
            } else {
                nmc nmc2 = new nmc("Unknown");
                this.lzq.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_RE_CAPTURED_CLAN, nmc2, nmc2, new nmc(fmt2.lzo));
            }
            this.lzq.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAPTURED_GLOBAL, this.lzq.eet(), new nmc(fmt2.lzo));
            if (bnv2 != null) {
                this.aaa(fmt2, bnv2);
            }
        } else if (fmt2.agoz == 3) {
            assert (!this.lzr.containsKey(fmt2.lzm));
            bpg bpg2 = new bpg();
            bpg2.anr(fmt2.lzm);
            bpg2.acv(fmt2.lzn);
            bpg2.ajz(fmt2.lzo);
            bpg2.aka("Unknown");
            bpg2.aad(fmt2.ahtc);
            this.lzr.put(fmt2.lzm, bpg2);
        } else {
            assert (!this.lzr.containsKey(fmt2.lzm));
            bpg bpg3 = new bpg();
            bpg3.anr(fmt2.lzm);
            bpg3.acv(fmt2.lzn);
            bpg3.ajz(fmt2.lzo);
            bpg3.aad(fmt2.ahtc);
            if (bnv2 != null) {
                bpg3.aka(bnv2.egt());
            } else {
                bpg3.aka("Unknown");
            }
            if (bnv2 != null) {
                this.lzq.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAPTURED_CLAN, bnv2.egq(), bnv2.egw(), new nmc(fmt2.lzo));
            } else {
                nmc nmc3 = new nmc("Unknown");
                this.lzq.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAPTURED_CLAN, nmc3, nmc3, new nmc(fmt2.lzo));
            }
            this.lzr.put(fmt2.lzm, bpg3);
            this.lzq.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAPTURED_GLOBAL, this.lzq.eet(), new nmc(fmt2.lzo));
            if (bnv2 != null) {
                this.aaa(fmt2, bnv2);
            }
        }
    }

    private void aaa(fmv fmv2) {
        if (fmv2.ResourceTypes == null || fmv2.ahtg == null) {
            assert (false);
            return;
        }
        if (fmv2.ahth > 0) {
            this.lzq.aaj(fmv2.ahth, fmv2.ahti);
        }
        if (fmv2.ahth == -1) {
            this.lzq.eft();
        }
        if (fmv2.ResourceTypes.length == 0 || fmv2.ahtg.length == 0) {
            assert (false);
            return;
        }
        if (fmv2.ResourceTypes.length != fmv2.ahtg.length) {
            assert (false);
            return;
        }
        bpg bpg2 = this.ans(fmv2.flu);
        nlg nlg2 = null;
        nmc nmc2 = new nmc(this.lzq.awc());
        if (bpg2 == null) {
            assert (false);
            nlg2 = new nmc("Unknown");
        } else {
            nlg2 = bpg2.eqx();
        }
        cei[] ceiArray = new cei[fmv2.ResourceTypes.length];
        for (int i = 0; i < fmv2.ResourceTypes.length; ++i) {
            nlg nlg3 = SFResourceConstants.bru(fmv2.ResourceTypes[i]);
            nmc nmc3 = new nmc(Integer.toString(fmv2.ahtg[i]));
            this.lzq.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_REWARD, nlg2, nmc2, nmc3, nlg3);
            ceiArray[i] = new cei(fmv2.ResourceTypes[i], fmv2.ahtg[i], true);
        }
    }

    private void aaa(fmu fmu2) {
        assert (fmu2.lzm != null);
        assert (this.lzr.containsKey(fmu2.lzm));
        if (!this.lzr.containsKey(fmu2.lzm)) {
            return;
        }
        bpg bpg2 = (bpg)this.lzr.remove(fmu2.lzm);
        assert (bpg2 != null);
        if (fmu2.ahmb == 1) {
            this.lzq.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_LOST_TIMEOUT_CLAN, new nmc(bpg2.eqw()));
        } else if (fmu2.ahmb == 2) {
            this.lzq.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_LOST_TO_OTHER_CLAN_CLAN, new nmc(bpg2.eqw()), new nmc(fmu2.ahmc));
            this.lzq.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAPTURED_FROM_CLAN_GLOBAL, new nmc(bpg2.eqw()), this.lzq.eet(), new nmc(fmu2.ahmc));
        } else assert (false) : "Unknown reason";
    }

    private void aaa(fmr fmr2) {
        fms fms2 = (fms)this.MessageDelegator.aap(24841, this.getGUID(), fmr2.aej());
        this.MessageDelegator.aab(fmr2, fms2);
        if (!this.lzr.isEmpty()) {
            SFGUID[] sFGUIDArray = new SFGUID[this.lzr.size()];
            SFVector3[] sFVector3Array = new SFVector3[this.lzr.size()];
            String[] stringArray = new String[this.lzr.size()];
            String[] stringArray2 = new String[this.lzr.size()];
            nfv[] nfvArray = new nfv[this.lzr.size()];
            int n = 0;
            for (Map.Entry entry : this.lzr.entrySet()) {
                sFGUIDArray[n] = (SFGUID)entry.getKey();
                sFVector3Array[n] = ((bpg)entry.getValue()).eqv();
                stringArray[n] = ((bpg)entry.getValue()).eqw();
                stringArray2[n] = ((bpg)entry.getValue()).eqy();
                nfv nfv2 = new nfv();
                nfv2.aghs = ((bpg)entry.getValue()).eqz().toArray(new SFVector3[((bpg)entry.getValue()).eqz().size()]);
                nfvArray[n] = nfv2;
            }
            fms2.ahsw = stringArray2;
            fms2.ahsx = nfvArray;
            fms2.ahst = sFGUIDArray;
            fms2.ahsv = stringArray;
            fms2.ahsu = sFVector3Array;
        }
        this.MessageDelegator.abd(fms2);
    }

    private void aaa(fmt fmt2, bnv bnv2) {
        gtn gtn2 = (gtn)this.MessageDelegator.aap(3604, this.getGUID(), net.bpgk);
        gtn2.lzm = fmt2.lzm;
        gtn2.lzo = fmt2.lzo;
        gtn2.lzn = fmt2.lzn;
        gtn2.lzh = bnv2.egt();
        gtn2.ahtc = fmt2.ahtc;
        gtn2.fne = bnv2.egp().ordinal();
        gtn2.dak = bnv2.aqf();
        gtn2.drn = bnv2.axu();
        gtn2.dro = bnv2.axw();
        gtn2.ljp = bnv2.ego();
        gtn2.dqz = bnv2.avw();
        gtn2.dra = bnv2.avy();
        gtn2.esz = this.lzq.getGUID();
        gtn2.fjk = this.lzq.awc();
        gtn2.agoz = fmt2.agoz;
        this.MessageDelegator.abd(gtn2);
    }

    private bpg ans(SFGUID sFGUID) {
        return (bpg)this.lzr.get(sFGUID);
    }

    public void ehj() {
        for (SFGUID sFGUID : this.lzr.keySet()) {
            fmq fmq2 = (fmq)this.MessageDelegator.aap(24848, this.getGUID(), sFGUID);
            fmq2.esz = this.lzq.getGUID();
            this.MessageDelegator.abd(fmq2);
        }
        this.lzr.clear();
    }
}

