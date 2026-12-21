// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bpf
extends cgf {
    private final bnl lzj;
    private Map lzk = ner.rzk();

    public bpf(bnl bnl2) {
        this.lzj = bnl2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24068: {
                this.aaa((fin)sFMessageBase);
                break;
            }
            case 24070: {
                this.aaa((fio)sFMessageBase);
                break;
            }
            case 24069: {
                this.aaa((fip)sFMessageBase);
                break;
            }
            case 24071: {
                this.aaa((fil)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fin fin2) {
        assert (fin2.lzc != null);
        bnv bnv2 = this.lzj.aks(fin2.ahlx);
        if (fin2.agoz == 1) {
            bpe bpe2 = (bpe)this.lzk.get(fin2.lzc);
            assert (bpe2 != null);
            if (bnv2 != null) {
                this.lzj.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_RE_CAPTURED_CLAN, bnv2.egq(), bnv2.egw(), new nmc(fin2.lzg));
                if (bpe2 != null) {
                    bpe2.ajy(bnv2.egt());
                    bpe2.anq(bnv2.ego());
                }
            } else {
                nmc nmc2 = new nmc("Unknown");
                this.lzj.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_RE_CAPTURED_CLAN, nmc2, nmc2, new nmc(fin2.lzg));
                if (bpe2 != null) {
                    bpe2.ajy("Unknown");
                    bpe2.anq(null);
                }
            }
            this.aaa(fin2, bnv2);
        } else if (fin2.agoz == 3) {
            assert (!this.lzk.containsKey(fin2.lzc));
            bpe bpe3 = new bpe();
            bpe3.anp(fin2.lzc);
            bpe3.acu(fin2.lzd);
            bpe3.awu(fin2.lze);
            bpe3.awv(fin2.lzf);
            bpe3.ajx(fin2.lzg);
            if (bnv2 == null) {
                bpe3.ajy("Unknown");
                bpe3.anq(fin2.ahlx);
            } else {
                bpe3.ajy(bnv2.egt());
                bpe3.anq(bnv2.ego());
            }
            this.lzk.put(fin2.lzc, bpe3);
        } else {
            nmc nmc3;
            assert (!this.lzk.containsKey(fin2.lzc));
            bpe bpe4 = new bpe();
            bpe4.anp(fin2.lzc);
            bpe4.acu(fin2.lzd);
            bpe4.awu(fin2.lze);
            bpe4.awv(fin2.lzf);
            bpe4.ajx(fin2.lzg);
            if (bnv2 != null) {
                bpe4.ajy(bnv2.egt());
                bpe4.anq(bnv2.ego());
            } else {
                bpe4.ajy("Unknown");
                bpe4.anq(null);
            }
            if (bnv2 != null) {
                this.lzj.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_CAPTURED_CLAN, bnv2.egq(), bnv2.egw(), new nmc(fin2.lzg));
            } else {
                nmc3 = new nmc("Unknown");
                this.lzj.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_CAPTURED_CLAN, nmc3, nmc3, new nmc(fin2.lzg));
            }
            this.lzk.put(fin2.lzc, bpe4);
            nmc3 = bnv2 != null ? bnv2.egw() : new nmc("Unknown");
            this.lzj.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_CAPTURED_GLOBAL, this.lzj.eet(), new nmc(fin2.lzg), nmc3);
            this.aaa(bpe4);
            this.aaa(fin2, bnv2);
        }
    }

    private void aaa(fin fin2, bnv bnv2) {
        int n = SFDarkfallConfig.abkw;
        int n2 = SFDarkfallConfig.abkx;
        String string = "'" + dzm.atb(fin2.lzg) + "'";
        long l = this.lzj.getGUID().getGUID();
        String string2 = "'" + this.lzj.awc() + "'";
        String string3 = "'" + String.valueOf(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis())) + "'";
        float f = fin2.lzd.x;
        float f2 = fin2.lzd.y;
        float f3 = fin2.lzd.z;
        String string4 = SFDarkfallConfig.ajj(fin2.lzd);
        Object object = string4 == null ? "'Invalid Position'" : "'" + string4 + "'";
        int n3 = bnv2 != null ? bnv2.ego().getObjectSpaceGUID() : -1;
        String string5 = "call updateClanControlPointsTables(" + n + "," + n2 + "," + l + "," + string2 + "," + string + "," + n3 + "," + f + "," + f2 + "," + f3 + "," + (String)object + "," + string3 + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string5);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(fio fio2) {
        assert (fio2.lzc != null);
        assert (this.lzk.containsKey(fio2.lzc));
        if (!this.lzk.containsKey(fio2.lzc)) {
            return;
        }
        bpe bpe2 = (bpe)this.lzk.remove(fio2.lzc);
        assert (bpe2 != null);
        this.aab(bpe2);
        if (fio2.ahmb == 1) {
            this.lzj.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_LOST_TIMEOUT_CLAN, new nmc(bpe2.eqq()));
        } else if (fio2.ahmb == 2) {
            this.lzj.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_LOST_TO_OTHER_CLAN_CLAN, new nmc(bpe2.eqq()), new nmc(fio2.ahmc));
        } else assert (false) : "Unknown reason";
    }

    private void aaa(fip fip2) {
        assert (this.lzk.containsKey(fip2.lzc));
        bpe bpe2 = (bpe)this.lzk.get(fip2.lzc);
        if (bpe2 == null) {
            return;
        }
        switch (fip2.afnn) {
            case 2: {
                bpe2.awu(fip2.ahml);
                this.lzj.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_HOUSE_NUMBER_UPDATE_CLAN, new nmc(Integer.toString(fip2.ahml)), new nmc(bpe2.eqq()));
                break;
            }
            case 4: {
                bpe2.awv(fip2.lzf);
                break;
            }
            case 1: {
                Object object;
                Object object2;
                bnv bnv2 = this.lzj.aks(bpe2.eqs());
                int n = fip2.ahmk;
                int n2 = 0;
                if (bnv2 != null && (n2 = fip2.ahmk - (n = fip2.ahmk / 2)) < 0) {
                    n2 = 0;
                }
                this.lzj.acc(SFResourceConstants.ukv, n);
                this.lzj.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_TAXES_CLAN, new nmc(Integer.toString(n)), new nmc(bpe2.eqq()));
                if (n2 > 0) {
                    object2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), bnv2.ego());
                    object = new int[]{SFResourceConstants.ukv};
                    int[] nArray = new int[]{n2};
                    object2.ResourceTypes = object;
                    object2.ahtg = nArray;
                    object2.aiko = null;
                    this.MessageDelegator.abd((SFMessageBase)object2);
                    this.lzj.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_TAXES_FOR_CAPTURER_CLAN, new nmc(Integer.toString(n2)), new nmc(bpe2.eqq()), bnv2.egw());
                    euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), bnv2.ego());
                    nlg[] nlgArray = new nlg[]{new nmc(Integer.toString(n2)), new nmc(bpe2.eqq())};
                    euj2.agbe = nlgArray;
                    euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_TAXES_PERSONAL);
                    this.MessageDelegator.abd(euj2);
                }
                object2 = new cei[]{new cei(SFResourceConstants.ukv, n, true)};
                object = (gta)this.MessageDelegator.aap(3585, this.getGUID(), net.bpgk);
                object.esz = this.lzj.getGUID();
                object.ahx = bpe2.eqq();
                object.ObjectType = 2;
                object.zdi = object2;
                this.MessageDelegator.abd((SFMessageBase)object);
                break;
            }
            case 3: {
                break;
            }
            case 5: {
                break;
            }
            default: {
                assert (false) : "Unknown type: " + fip2.afnn;
                break;
            }
        }
    }

    public void eqt() {
        for (bpe bpe2 : this.lzk.values()) {
            SFGUID sFGUID = bpe2.eqs();
            if (sFGUID == null || !bpe2.eqr().equals("Unknown")) continue;
            bnv bnv2 = this.lzj.aks(sFGUID);
            if (bnv2 == null) {
                bpe2.anq(null);
                continue;
            }
            bpe2.ajy(bnv2.egt());
        }
    }

    private void aaa(fil fil2) {
        fim fim2 = (fim)this.MessageDelegator.aap(24072, this.getGUID(), fil2.aej());
        this.MessageDelegator.aab(fil2, fim2);
        if (this.lzk.isEmpty()) {
            this.MessageDelegator.abd(fim2);
            return;
        }
        fim2.ahls = new String[this.lzk.size()];
        fim2.ahlo = new SFGUID[this.lzk.size()];
        fim2.ahlr = new String[this.lzk.size()];
        fim2.ahlp = new SFVector3[this.lzk.size()];
        fim2.ahlq = new int[this.lzk.size()];
        int n = 0;
        for (bpe bpe2 : this.lzk.values()) {
            fim2.ahls[n] = bpe2.eqr();
            fim2.ahlo[n] = bpe2.eqm();
            fim2.ahlr[n] = bpe2.eqq();
            fim2.ahlp[n] = bpe2.eqn();
            fim2.ahlq[n] = bpe2.eqo();
            ++n;
        }
        this.MessageDelegator.abd(fim2);
    }

    private void aaa(bpe bpe2) {
        assert (bpe2 != null);
        fiq fiq2 = (fiq)this.MessageDelegator.aap(24073, this.lzj.getGUID(), net.bpet);
        fiq2.ahms = new String[1];
        fiq2.ahms[0] = bpe2.eqq();
        fiq2.ahmr = new SFVector3[1];
        fiq2.ahmr[0] = bpe2.eqn();
        fiq2.ahmq = 1;
        this.lzj.aam(fiq2);
    }

    private void aab(bpe bpe2) {
        fiq fiq2 = (fiq)this.MessageDelegator.aap(24073, this.lzj.getGUID(), net.bpet);
        fiq2.ahms = new String[1];
        fiq2.ahms[0] = bpe2.eqq();
        fiq2.ahmr = new SFVector3[1];
        fiq2.ahmr[0] = bpe2.eqn();
        fiq2.ahmq = 2;
        this.lzj.aam(fiq2);
    }

    private void aaj(bnv bnv2) {
        Object object2;
        if (this.lzk.isEmpty()) {
            return;
        }
        SFVector3[] sFVector3Array = new SFVector3[this.lzk.size()];
        String[] stringArray = new String[this.lzk.size()];
        int n = 0;
        for (Object object2 : this.lzk.values()) {
            sFVector3Array[n] = ((bpe)object2).eqn();
            stringArray[n] = ((bpe)object2).eqq();
            ++n;
        }
        fiq fiq2 = (fiq)this.MessageDelegator.aap(24073, this.lzj.getGUID(), net.bpet);
        object2 = new SFGUID(bnv2.axt(), fiq2.ess().getObjectSpaceGUID(), fiq2.ess().getObjectGUID());
        fiq2.bfa((SFGUID)object2);
        fiq2.ahms = stringArray;
        fiq2.ahmr = sFVector3Array;
        fiq2.ahmq = 1;
        this.MessageDelegator.abd(fiq2);
    }

    private void aak(bnv bnv2) {
        fiq fiq2 = (fiq)this.MessageDelegator.aap(24073, this.lzj.getGUID(), net.bpet);
        SFGUID sFGUID = new SFGUID(bnv2.axt(), fiq2.ess().getObjectSpaceGUID(), fiq2.ess().getObjectGUID());
        fiq2.bfa(sFGUID);
        fiq2.ahmq = 3;
        this.MessageDelegator.abd(fiq2);
    }

    public void aaa(bnv bnv2) {
        if (bnv2.bla()) {
            this.aaj(bnv2);
        }
    }

    public void aab(bnv bnv2) {
        if (!bnv2.bla()) {
            return;
        }
        this.aak(bnv2);
    }

    public void aae(bnv bnv2) {
        if (!bnv2.bla()) {
            return;
        }
        this.aaj(bnv2);
    }

    public void ehj() {
        for (SFGUID sFGUID : this.lzk.keySet()) {
            fik fik2 = (fik)this.MessageDelegator.aap(24074, this.getGUID(), sFGUID);
            fik2.esz = this.lzj.getGUID();
            this.MessageDelegator.abd(fik2);
        }
        this.lzk.clear();
    }
}

