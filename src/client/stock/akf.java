// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.gamelogic.framework.clientcontrol.SFSubscriptionConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class akf
extends cgf {
    private final ako eim;
    private HashMap ein = (HashMap)ner.rzk();
    private akh[] eio = new akh[65500];
    private akg[] eip = new akg[65500];
    private ArrayList eiq = ner.rzj();
    private HashMap eir = (HashMap)ner.rzk();
    private HashMap eis = (HashMap)ner.rzk();
    private IdentityHashMap[] eit = new IdentityHashMap[10];
    private int dah = 1;
    private int eiu = 0;

    akf(ako ako2) {
        this.eim = ako2;
    }

    public final void ahq(int n) {
        int n2;
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < n; ++i) {
            stringBuilder.append("  ");
        }
        String string = stringBuilder.toString();
        nhv.aav(3, "SUBS", string + "BEGIN ObjectSpaceMappings");
        for (SFGUID sFGUID : this.ein.keySet()) {
            nhv.aav(3, "SUBS", string + "  ObjectSpaceGUID " + String.valueOf(sFGUID) + " mapped to " + String.valueOf(this.ein.get(sFGUID)));
        }
        nhv.aav(3, "SUBS", string + "BEGIN SubscriberArray (" + this.eiu + " subscribers)");
        for (n2 = 0; n2 < 65500; ++n2) {
            if (this.eio[n2] == null) continue;
            nhv.aav(3, "SUBS", string + "  Subscriber " + n2 + ": " + String.valueOf(this.eio[n2]));
            this.eio[n2].ahs(n + 2);
        }
        nhv.aav(3, "SUBS", string + "BEGIN SubscriberInfoArray");
        for (n2 = 0; n2 < 65500; ++n2) {
            if (this.eip[n2] == null) continue;
            nhv.aav(3, "SUBS", string + "  Subscriber " + n2 + ": " + String.valueOf(this.eip[n2]));
        }
    }

    public akj aae(SFGUID sFGUID, SFGUID sFGUID2) {
        akj akj2 = new akj(this.eim, sFGUID, sFGUID.getNodeID() < 1024);
        this.eio[sFGUID.getNodeID()] = akj2;
        akj2.act(sFGUID2);
        ++this.eiu;
        return akj2;
    }

    public akh afb(SFGUID sFGUID) {
        return this.eio[sFGUID.getNodeID()];
    }

    public akh ejw(int n) {
        if (n < 1024 || n >= this.eio.length) {
            return null;
        }
        return this.eio[n];
    }

    public akh ejx(int n) {
        akh akh2 = null;
        for (int i = 1024; i < this.eio.length; ++i) {
            SFGUID sFGUID;
            akh akh3 = this.eio[i];
            if (akh3 == null || (sFGUID = akh3.bdz()) == null || sFGUID.getObjectSpaceGUID() != n) continue;
            if (akh2 != null) {
                nhv.aav(5, "SFSubscriberManagerNew", "findSubscriberByCharacterID(): AMBIGUOUS - character " + n + " has subscribers at both " + String.valueOf(akh2.eja) + " and " + String.valueOf(akh3.eja) + "; refusing to guess (no resync on this node)");
                return null;
            }
            akh2 = akh3;
        }
        return akh2;
    }

    public akg afc(SFGUID sFGUID) {
        return this.eip[sFGUID.getNodeID()];
    }

    public void afd(SFGUID sFGUID) {
        akg akg2 = this.afc(sFGUID);
        if (akg2 == null) {
            nhv.aav(5, "SFSubscriberManagerNew", "removeSubscriber(): Could not find subscriberinfo for " + String.valueOf(sFGUID));
        } else {
            this.eip[sFGUID.getNodeID()] = null;
        }
        akh akh2 = this.afb(sFGUID);
        if (akh2 == null) {
            return;
        }
        akh2.cleanUp();
        this.eio[sFGUID.getNodeID()] = null;
        --this.eiu;
        if (!akh2.ejd) {
            SFGUID sFGUID2 = net.acu(net.bozn, 65534);
            gzb gzb2 = (gzb)this.MessageDelegator.aap(11067, this.GUID, sFGUID2);
            gzb2.eeq = sFGUID;
            this.MessageDelegator.abd(gzb2);
            if (!akh2.ejc) {
                this.eim.eku.aeq(akh2.eja);
            }
        }
    }

    public void bgf() {
        if (!this.eiq.isEmpty()) {
            int n = this.eiq.size();
            for (int i = 0; i < n; ++i) {
                gxf gxf2 = (gxf)this.eiq.get(i);
                this.aaa(gxf2);
            }
            this.eiq.clear();
        }
    }

    private void aaa(gxf gxf2) {
        if (gxf2.eeq == null) {
            nhv.aav(5, "SFSubscriberManager", "handleCreateSubscriberRequest() SubscriberGUID is null.");
            return;
        }
        if (this.afb(gxf2.eeq) != null) {
            if (gxf2.eeu) {
                nhv.aav(3, "SFSubscriberManager", "handleCreateSubscriberRequest() Reusing existing node subscriber for spawn-point requester " + String.valueOf(gxf2.eeq));
                this.aah(gxf2.eeq, true);
                return;
            }
            nhv.aav(5, "SFSubscriberManager", "handleCreateSubscriberRequest() Subscriber " + String.valueOf(gxf2.eeq) + " already exists.");
            return;
        }
        if (gxf2.eeu) {
            if (this.afc(gxf2.eeq) != null) {
                nhv.aav(5, "SFSubscriberManager", "handleCreateSubscriberRequest() SubscriberInfo for subscriber " + String.valueOf(gxf2.eeq) + " already exists.");
                return;
            }
            this.eip[gxf2.eeq.getNodeID()] = new akg(this, gxf2.eeq, null, null);
            akg akg2 = this.afc(gxf2.eeq);
            this.afe(akg2.eiw);
            akd akd2 = new akd(this.eim, akg2.eiw);
            this.eio[akg2.eiw.getNodeID()] = akd2;
            ++this.eiu;
            int n = this.dah++;
            this.eir.put(n, akd2);
            this.aav(n, 4);
            if (SFDarkfallConfig.sah() && SFDarkfallConfig.bplb) {
                this.eim.ekw.aaa(akd2, new SFGUID(1024, 5000, 0), SFObjectSpaceInfoManager$SFObjectSpaceConfigType.IGNORE).afn(null);
            }
        } else {
            akg akg3 = this.afc(gxf2.eeq);
            boolean bl = akg3 != null && lcj.aaa(gxf2.eeq, gxf2.aej(), akg3.eiw, akg3.dgh, akg3.eiy);
            ake ake2 = new ake(this.eim, gxf2.eeq, bl ? akg3.dgh : null);
            if (bl) {
                ake2.afj(akg3.eiy);
                nhv.aav(4, "SFSubscriberManager", "[#808] handleCreateSubscriberRequest() SubscriberInfoUpdate was handled first - seeded " + String.valueOf(gxf2.eeq) + " with PSO " + String.valueOf(akg3.dgh) + " and creature " + String.valueOf(akg3.eiy));
            }
            this.eio[gxf2.eeq.getNodeID()] = ake2;
            this.eim.eku.aep(ake2.eja);
            gzd gzd2 = (gzd)this.eis.remove(ake2.eja);
            if (gzd2 == null) {
                return;
            }
            ahv[] ahvArray = gzd2.akdq;
            assert (ahvArray != null);
            int n = ahvArray.length;
            for (int i = 0; i < n; ++i) {
                ake2.aad(ahvArray[i]);
            }
            ake2.bgg();
            SFGUID sFGUID = gzd2.aej().getOSGUID();
            ake2.afk(sFGUID);
        }
    }

    private void aav(int n, int n2) {
        assert (n > 0);
        assert (n2 > 0);
        fyk fyk2 = (fyk)this.MessageDelegator.aap(18945, this.GUID, net.bozp);
        fyk2.nhn = n;
        fyk2.ehv = n2;
        this.MessageDelegator.abd(fyk2);
    }

    private void afe(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = net.acu(net.bozn, 65534);
        gza gza2 = (gza)this.MessageDelegator.aap(11066, this.GUID, sFGUID2);
        gza2.eeq = sFGUID;
        gza2.eeu = true;
        this.MessageDelegator.abd(gza2);
    }

    private void aaa(gza gza2) {
        if (this.afb(gza2.eeq) != null) {
            nhv.aav(5, "SFSubscriberManagerNew", "handleSystemSubscriberInfoCreateMessage(): SubscriberInfo already exists. SI=" + String.valueOf(this.eip[gza2.eeq.getNodeID()]));
            assert (false);
            return;
        }
        this.eip[gza2.eeq.getNodeID()] = new akg(this, gza2.eeq, gza2.dgh, gza2.dmr);
    }

    private void aaa(gzb gzb2) {
        if (this.afc(gzb2.eeq) == null) {
            nhv.aav(5, "SFSubscriberManagerNew", "handleSystemSubscriberInfoRemoveMessage(): SubscriberInfo doesn't exist for " + String.valueOf(gzb2.eeq));
            return;
        }
        this.afd(gzb2.eeq);
    }

    private void aaa(gzc gzc2) {
        akh akh2;
        if (gzc2.eeq == null) {
            nhv.aav(5, "SFSubscriberManager", "handleSubscriberInfoUpdateMessage() SubscriberGUID is null.");
            return;
        }
        if (gzc2.eiy == null) {
            nhv.aav(5, "SFSubscriberManager", "handleSubscriberInfoUpdateMessage() PlayerObjectGUID is null.");
            return;
        }
        akg akg2 = this.afc(gzc2.eeq);
        if (akg2 == null) {
            nhv.aav(5, "SFSubscriberManager", "handleSubscriberInfoUpdateMessage() Could not find subscriberinfo for subscriber " + String.valueOf(gzc2.eeq));
            return;
        }
        assert (akg2.eiy == null);
        akg2.eiy = gzc2.eiy;
        if (akg2.dgh == null) {
            akg2.dgh = gzc2.aej();
        }
        if ((akh2 = this.afb(gzc2.eeq)) != null) {
            akh2.afj(gzc2.eiy);
            akh2.act(gzc2.aej());
        }
    }

    private void aaa(fui fui2) {
        if (fui2.eeq == null) {
            nhv.aav(5, "SFSubscriberManagerNew", "handlePersonalizedQuestListResponse(): SubscriberGUID is null.");
            return;
        }
        akh akh2 = this.afb(fui2.eeq);
        if (akh2 == null) {
            nhv.aav(5, "SFSubscriberManagerNew", "handlePersonalizedQuestListResponse(): Subscriber " + String.valueOf(fui2.eeq) + " was not found.");
            return;
        }
        if (fui2.aige == null) {
            return;
        }
        assert (akh2.bdz() != null);
        akq akq2 = akh2.afh(fui2.aej());
        if (akq2 == null) {
            nhv.aav(5, "SFSubscriberManagerNew", "handlePersonalizedQuestListResponse(): Subscriber " + String.valueOf(akh2) + " doesn't subscribe to InteractionQuestLogic " + String.valueOf(fui2.aej()));
            return;
        }
        fui2.aal(this.GUID);
        fui2.eeq = akh2.eja;
        fui2.den = akh2.bdz();
        SFGUID sFGUID = net.acu(akq2.ema.cci(), akh2.eja.getNodeID());
        fui2.bfa(sFGUID);
        this.MessageDelegator.abd(fui2);
    }

    private void aaa(gxe gxe2) {
        if (gxe2.eeq == null) {
            nhv.aav(5, "SFSubscriberManagerNew", "handleSystemCreateSubscriberHintMessage() SubscriberGUID is null.");
            return;
        }
        akh akh2 = this.afb(gxe2.eeq);
        if (akh2 != null) {
            return;
        }
        akg akg2 = this.afc(gxe2.eeq);
        if (akg2 == null) {
            return;
        }
        akh2 = this.aae(akg2.eiw, akg2.dgh);
        if (akg2.eiy != null) {
            akh2.afj(akg2.eiy);
        }
    }

    private void aaa(gzd gzd2) {
        Object object;
        if (gzd2.eeq == null) {
            return;
        }
        if (gzd2.afnn != 4 && (object = this.afc(gzd2.eeq)) == null) {
            if (SFDarkfallConfig.sah() && gzd2.eeq.getNodeID() == 7000) {
                this.eip[gzd2.eeq.getNodeID()] = object = new akg(this, gzd2.eeq, null, new ahv[0]);
            } else {
                nhv.aav(5, "SFSubscriberManager", "handleSubscriberUpdateMessage() Could not find subscriberinfo for subscriber " + String.valueOf(gzd2.eeq));
                return;
            }
        }
        switch (gzd2.afnn) {
            case 1: {
                if (gzd2.eic == null) {
                    nhv.aav(5, "SFSubscriberManager", "handleSubscriberUpdateMessage(ADD_KEY) Key is null.");
                    return;
                }
                object = this.afb(gzd2.eeq);
                if (object == null) {
                    return;
                }
                if (((akh)object).aaf(gzd2.eic)) {
                    nhv.aav(5, "SFSubscriberManager", "handleSubscriberUpdateMessage(ADD_KEY) Subscriber " + String.valueOf(object) + " already contains key " + String.valueOf(gzd2.eic));
                    return;
                }
                if (!((akh)object).aad(gzd2.eic)) break;
                ((akh)object).bgg();
                this.eim.ekx.aaa((akh)object, gzd2.eic);
                break;
            }
            case 2: {
                object = this.afb(gzd2.eeq);
                if (object == null) {
                    return;
                }
                if (gzd2.eic == null) {
                    return;
                }
                if (!((akh)object).aaf(gzd2.eic)) {
                    return;
                }
                if (!((akh)object).aae(gzd2.eic)) break;
                ((akh)object).bgg();
                this.eim.ekx.aab((akh)object, gzd2.eic);
                break;
            }
            case 3: {
                if (gzd2.akdq == null || gzd2.akdq.length == 0) {
                    return;
                }
                object = this.afb(gzd2.eeq);
                if (object != null) {
                    return;
                }
                this.eis.put(gzd2.eeq, gzd2);
                break;
            }
            case 4: {
                if (gzd2.pdx == null) {
                    return;
                }
                object = this.afb(gzd2.eeq);
                if (object == null) {
                    return;
                }
                ((akh)object).afk(gzd2.pdx);
                break;
            }
            case 5: {
                if (gzd2.pdx == null) {
                    return;
                }
                object = this.afb(gzd2.eeq);
                if (object == null) {
                    return;
                }
                ((akh)object).afl(gzd2.pdx);
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11018: {
                this.eiq.add((gxf)sFMessageBase);
                break;
            }
            case 11049: {
                this.aaa((gzd)sFMessageBase);
                break;
            }
            case 11066: {
                this.aaa((gza)sFMessageBase);
                break;
            }
            case 11067: {
                this.aaa((gzb)sFMessageBase);
                break;
            }
            case 11068: {
                this.aaa((gzc)sFMessageBase);
                break;
            }
            case 11069: {
                this.aaa((gxe)sFMessageBase);
                break;
            }
            case 11788: {
                this.aaa((fui)sFMessageBase);
                break;
            }
            case 13322: {
                break;
            }
            case 13326: {
                break;
            }
            case 18946: {
                this.aaa((fyl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    IdentityHashMap ahr(int n) {
        if (n <= 0) {
            return null;
        }
        return this.eit[n % 10];
    }

    void aaa(akh akh2, int n) {
        if (n <= 0) {
            return;
        }
        IdentityHashMap<akh, Object> identityHashMap = this.eit[n % 10];
        if (identityHashMap == null) {
            this.eit[n % 10] = identityHashMap = new IdentityHashMap<akh, Object>();
        }
        identityHashMap.put(akh2, null);
    }

    private void aah(SFGUID sFGUID, boolean bl) {
        gxg gxg2 = (gxg)this.MessageDelegator.aap(11019, this.GUID, sFGUID);
        gxg2.akau = bl;
        this.MessageDelegator.abc(gxg2);
    }

    private void aaa(fyl fyl2) {
        if (fyl2.hqo() == -1) {
            return;
        }
        if (fyl2.eic == null) {
            return;
        }
        akh akh2 = (akh)this.eir.remove(fyl2.hqo());
        if (akh2 == null) {
            return;
        }
        if (akh2.aad(fyl2.eic)) {
            akh2.bgg();
            this.eim.ekx.aaa(akh2, fyl2.eic);
        }
        this.aah(akh2.eja, true);
    }

    void aaa(SFGUID sFGUID, akh akh2) {
        this.ein.put(sFGUID, akh2);
    }

    void aab(SFGUID sFGUID, akh akh2) {
        this.ein.remove(sFGUID);
    }

    public akh aff(SFGUID sFGUID) {
        assert (sFGUID.getObjectGUID() == 0);
        return (akh)this.ein.get(sFGUID);
    }

    void aaa(akr akr2, gvf gvf2) {
        gvf2.ajxz = agz.dfp.aty();
        gvf2.ajxw = SFSubscriptionConstants.ejy;
        gvf2.ajxx = (int)agz.dfp.aty() * 3;
        gvf2.ajxy = (int)(this.MessageDelegator.fcs().TotalTime * 10.0);
        double d = 0.0;
        double d2 = SFSubscriptionConstants.ejy;
        double d3 = 0.0;
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        long l = 0L;
        int n4 = 10000;
        int n5 = 0;
        for (int i = 1024; i < 65500; ++i) {
            if (this.eio[i] == null) continue;
            ++n;
            if (this.eio[i] instanceof akj) {
                ++n3;
                continue;
            }
            ake ake2 = (ake)this.eio[i];
            ++n2;
            int n6 = ake2.eil.arm();
            if (n6 > n5) {
                n5 = n6;
            }
            if (n6 < n4) {
                n4 = n6;
            }
            l += (long)n6;
            float f = ake2.eil.arj();
            if (f < 1.0f) {
                f = agz.dfp.aty();
            }
            if ((double)f < d2) {
                d2 = f;
            }
            if ((double)f > d3) {
                d3 = f;
            }
            d += (double)f;
        }
        if (n2 == 0) {
            gvf2.ajyb = SFSubscriptionConstants.ejy;
            gvf2.ajyc = SFSubscriptionConstants.ejy;
            gvf2.ajya = SFSubscriptionConstants.ejy;
            gvf2.emo = 0;
            gvf2.emp = 0;
            gvf2.emn = 0;
        } else {
            gvf2.ajyb = (float)(d / (double)n2);
            gvf2.ajya = (float)d2;
            gvf2.ajyc = (float)d3;
            gvf2.emo = (int)(l / (long)n2);
            gvf2.emn = n4;
            gvf2.emp = n5;
        }
        gvf2.emr = n2;
        gvf2.ems = n3;
        gvf2.eiu = n;
    }
}

