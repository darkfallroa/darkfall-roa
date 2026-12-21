// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.market;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants$OrderBy;
import spenefett.gamelogic.framework.clientcontrol.market.SFPlayerMarketManager$OrderType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class SFPlayerMarketManager {
    private final SFListItemTree eys = SFGamelogicInfo.sby();
    private final int eyt = 0;
    private final int eyu = 1;
    private final int eyv = 2;
    private final int eyw = 3;
    private int bgu = 100;
    private int eyx = -1;
    private List eyy = new ArrayList();
    private Set eyz = ner.rzl();
    private Set eza = ner.rzl();
    private Map bgv = ner.rzk();
    private Map ezb = ner.rzk();
    private Map ezc = ner.rzk();
    private Map ezd = ner.rzk();
    private Map eze = ner.rzk();
    private Map ezf = ner.rzk();
    private Map ezg = ner.rzk();
    private Map ezh = ner.rzk();
    private Map clls = ner.rzk();
    private Map ezi = ner.rzk();
    private Map ezj = ner.rzk();
    private Map ezk = ner.rzk();
    private Map ezl = ner.rzk();
    aiq aop;

    public SFPlayerMarketManager(aiq aiq2) {
        this.aop = aiq2;
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 29958: {
                gao gao2 = (gao)sFMessageBase;
                if (gao2.hqo() == 3) {
                    this.bkl();
                    break;
                }
                this.aaa((gao)sFMessageBase);
                break;
            }
            case 29969: {
                this.aaa((gat)sFMessageBase);
                break;
            }
            case 29968: {
                this.aaa((gas)sFMessageBase);
                break;
            }
            case 29955: {
                this.aaa((gah)sFMessageBase);
                break;
            }
            case 29956: {
                this.aaa((gam)sFMessageBase);
                break;
            }
            case 29965: {
                this.aaa((gan)sFMessageBase);
                break;
            }
            case 29957: {
                this.aaa((gau)sFMessageBase);
                break;
            }
            case 29966: {
                this.aaa((gav)sFMessageBase);
                break;
            }
            case 29960: {
                this.bkn();
                break;
            }
            case 29961: {
                this.aaa((gag)sFMessageBase);
                break;
            }
            case 29962: {
                this.aaa((gaf)sFMessageBase);
                break;
            }
            case 7223: {
                this.aaa((gil)sFMessageBase);
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerMarketManager", "receiveMessage() unhandled message received!! " + String.valueOf(sFMessageBase));
            }
        }
    }

    public void aah(man man2) {
        int n = man2.qqw();
        if (n == this.eyx) {
            this.aab(man2.qrc());
            return;
        }
        if (this.eza.remove(n)) {
            this.aae(man2.qrc());
            return;
        }
        if (this.eyz.remove(n)) {
            this.aaf(man2.qrc());
            return;
        }
        gat gat2 = (gat)this.ezk.remove(n);
        if (gat2 != null) {
            this.aac(man2.qrc());
            return;
        }
        gas gas2 = (gas)this.ezj.remove(n);
        if (gas2 != null) {
            this.aad(man2.qrc());
            return;
        }
        nhz nhz2 = (nhz)this.bgv.remove(n);
        if (nhz2 != null) {
            switch ((Integer)nhz2.bszv) {
                case 3: {
                    this.aag(man2.qrc());
                    break;
                }
                default: {
                    this.aaa(man2.qrc(), (gao)nhz2.bszw, (Integer)nhz2.bszv, false);
                }
            }
            return;
        }
        nhz2 = (nhz)this.ezb.remove(n);
        if (nhz2 != null) {
            this.aaa(man2.qrc(), (gao)nhz2.bszw, (Integer)nhz2.bszv, true);
            return;
        }
        gah gah2 = (gah)this.ezc.remove(n);
        if (gah2 != null) {
            if (gah2.aiql) {
                this.aab(man2.qrc(), gah2);
            } else {
                this.aaa(man2.qrc(), gah2);
            }
            return;
        }
        gau gau2 = (gau)this.ezd.remove(n);
        if (gau2 != null) {
            this.aaa(man2.qrc(), gau2);
            return;
        }
        gam gam2 = (gam)this.ezg.remove(n);
        if (gam2 != null) {
            this.aaa(man2.qrc(), gam2);
            return;
        }
        gam2 = (gam)this.ezh.remove(n);
        if (gam2 != null) {
            this.aaa(man2.qrc(), gam2, (SFVector3)this.clls.remove(n));
            return;
        }
        gag gag2 = (gag)this.eze.remove(n);
        if (gag2 != null) {
            this.aaa(man2.qrc(), gag2);
            return;
        }
        gag2 = (gag)this.ezf.remove(n);
        if (gag2 != null) {
            this.aab(man2.qrc(), gag2);
            return;
        }
        gaf gaf2 = (gaf)this.ezi.remove(n);
        if (gaf2 != null) {
            this.aaa(man2.qrc(), gaf2);
            return;
        }
    }

    private void aab(noo noo2) {
        if (noo2.lrj() != 0) {
            return;
        }
        if (((non)noo2.sql()[0].sqn()[0]).sqj() == 1L) {
            this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_UNCLAIMED_ITEMS);
        }
    }

    private void aac(noo noo2) {
        Object object;
        int n;
        if (noo2.lrj() != 0) {
            return;
        }
        if (noo2.sql().length == 0) {
            this.bkm();
            return;
        }
        nop nop2 = noo2.sql()[0];
        int n2 = ((nom)nop2.sqn()[0]).getValue();
        int n3 = ((nom)nop2.sqn()[1]).getValue();
        String string = ((noq)nop2.sqn()[2]).exk();
        String string2 = ((noq)nop2.sqn()[3]).exk();
        int n4 = ((nom)nop2.sqn()[7]).getValue();
        int n5 = ((nom)nop2.sqn()[8]).getValue();
        int n6 = ((nom)nop2.sqn()[10]).getValue();
        float f = ((nol)nop2.sqn()[11]).cod();
        int n7 = ((nom)nop2.sqn()[12]).getValue();
        String string3 = Double.toString(((noi)nop2.sqn()[14]).lak());
        String string4 = ((noq)nop2.sqn()[15]).exk();
        afm[] afmArray = null;
        if (string4 != null && !string4.equals("null")) {
            Element element = and.aef(string4);
            afmArray = and.aag(element);
        }
        if ((n = ((nom)nop2.sqn()[16]).getValue()) == 1) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingRefundRequest() Order seem to be refunded already ?!");
            return;
        }
        BigDecimal bigDecimal = new BigDecimal("0");
        ArrayList arrayList = ner.rzj();
        arrayList.add(new nls(n2));
        BigDecimal bigDecimal2 = new BigDecimal(string3).multiply(new BigDecimal(n7));
        BigDecimal bigDecimal3 = bigDecimal2.multiply(SFMarketConstants.exv);
        bigDecimal3 = bigDecimal3.divide(new BigDecimal("2"), 4);
        arrayList.add(new nly(SFMarketConstants.aab(bigDecimal3)));
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (n4 == 0) {
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_RETURNED_SELL_ORDER;
            object = (fww)this.aop.getMessageDelegator().aap(7955, this.aop.getGUID(), this.aop.getGUID());
            ((fww)object).ResourceTypes = new int[]{n5};
            ((fww)object).ahtg = new int[]{n7};
            ((fww)object).aikp = false;
            ((fww)object).aiko = new afn[]{new afn(afmArray)};
            this.aop.aaa((fww)object);
            arrayList.add(new nls(n7));
            arrayList.add(new nly(SFResourceConstants.brt(n5)));
        } else {
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_RETURNED_BUY_ORDER;
            arrayList.add(new nly(SFMarketConstants.aab(bigDecimal2)));
            bigDecimal = bigDecimal.add(bigDecimal2);
        }
        bigDecimal = bigDecimal.add(bigDecimal3);
        this.aop.aac(sFChatConstants$ChatNotificationType, arrayList.toArray(new nlg[0]));
        this.aop.azy().aaj(bigDecimal);
        object = "UPDATE market_orders SET Refunded = true WHERE ID = " + n2;
        int n8 = this.bkp();
        this.aab((String)object, n8);
    }

    private void aad(noo noo2) {
        Object object;
        Object object2;
        if (noo2.lrj() != 0) {
            return;
        }
        if (noo2.sql() == null || noo2.sql().length == 0) {
            return;
        }
        long l = ((nom)noo2.sql()[0].sqn()[0]).getValue();
        int n = ((nom)noo2.sql()[0].sqn()[1]).getValue();
        int n2 = ((nom)noo2.sql()[0].sqn()[2]).getValue();
        int n3 = ((nom)noo2.sql()[0].sqn()[3]).getValue();
        BigDecimal bigDecimal = new BigDecimal(((noi)noo2.sql()[0].sqn()[4]).lak());
        int n4 = ((nom)noo2.sql()[0].sqn()[5]).getValue();
        float f = ((nol)noo2.sql()[0].sqn()[6]).cod();
        String string = ((noq)noo2.sql()[0].sqn()[7]).exk();
        afm[] afmArray = null;
        if (string != null && !string.equals("null")) {
            object2 = and.aef(string);
            afmArray = and.aag((Element)object2);
        }
        object2 = ((noq)noo2.sql()[0].sqn()[8]).exk();
        BigDecimal bigDecimal2 = bigDecimal.multiply(new BigDecimal(n));
        if (n2 == 0) {
            object = SFMarketConstants.exw;
            var15_14 = bigDecimal2.multiply((BigDecimal)object);
            bigDecimal2 = bigDecimal2.subtract((BigDecimal)var15_14);
            this.aop.azy().aar(bigDecimal2);
        } else {
            object = SFMarketConstants.aaa(this.aop.axi().gdz().gaw(), (String)object2, bigDecimal2);
            if (!this.aop.azy().aan((BigDecimal)object)) {
                this.aop.aaa("You don't have enough gold to deliver this item from this location at this time!", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
                return;
            }
            if (!this.aop.azy().aao((BigDecimal)object)) {
                nhv.aav(5, "SFPlayerMarketManager", "handlePendingReceivingItemQuery() Gold was not removed for item delivery?!?!");
                this.aop.aaa("Delivery fee removal failed, make sure you have enough gold and submit a ticket to support!", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
                return;
            }
            var15_14 = (fww)this.aop.getMessageDelegator().aap(7955, this.aop.getGUID(), this.aop.getGUID());
            ((fww)var15_14).ResourceTypes = new int[]{n3};
            ((fww)var15_14).ahtg = new int[]{n};
            ((fww)var15_14).aikp = false;
            ((fww)var15_14).aiko = new afn[]{new afn(afmArray)};
            this.aop.aaa((fww)var15_14);
        }
        object = "UPDATE market_transactions SET CompletedTimestamp = CURRENT_TIMESTAMP WHERE ID = " + l;
        int n5 = this.bkp();
        this.aab((String)object, n5);
    }

    private void aae(noo noo2) {
        if (this.aop.axi().hgr().aab(SFSessionConstants$SessionTypes.SESSION_MARKET) == null) {
            return;
        }
        this.bkm();
    }

    private void aaf(noo noo2) {
        Object object;
        if (noo2.lrj() != 0) {
            return;
        }
        int n = 0;
        int n2 = 1;
        int n3 = 2;
        int n4 = 3;
        int n5 = 4;
        int n6 = 5;
        int n7 = 6;
        int n8 = 8;
        int n9 = 9;
        int n10 = 10;
        int n11 = 11;
        int n12 = 12;
        int n13 = 13;
        int n14 = 14;
        int n15 = 15;
        int n16 = 16;
        int n17 = 17;
        int n18 = 18;
        int n19 = 19;
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < noo2.sql().length; ++i) {
            object = noo2.sql()[i];
            azv azv2 = new azv();
            azv2.ID = ((nom)((nop)object).sqn()[n]).getValue();
            azv2.amw = ((nom)((nop)object).sqn()[n2]).getValue();
            azv2.hiq = ((nom)((nop)object).sqn()[n3]).getValue();
            azv2.hir = ((nom)((nop)object).sqn()[n4]).getValue();
            azv2.gjm = ((nom)((nop)object).sqn()[n5]).getValue();
            azv2.his = ((noq)((nop)object).sqn()[n6]).exk();
            String string = ((noq)((nop)object).sqn()[n7]).exk();
            azv2.hit = Timestamp.valueOf(string).getTime();
            azv2.hip = ((nom)((nop)object).sqn()[n19]).getValue();
            azu azu2 = new azu();
            azu2.aai = ((noq)((nop)object).sqn()[n9]).exk();
            azu2.ResourceName = ((noq)((nop)object).sqn()[n10]).exk();
            azu2.hii = ((noq)((nop)object).sqn()[n11]).exk();
            azu2.ResourceType = ((nom)((nop)object).sqn()[n12]).getValue();
            azu2.hij = ((nom)((nop)object).sqn()[n13]).getValue();
            azu2.hik = ((nol)((nop)object).sqn()[n14]).cod();
            azu2.gjm = ((nom)((nop)object).sqn()[n15]).getValue();
            azu2.hil = ((noq)((nop)object).sqn()[n16]).exk();
            String string2 = ((noq)((nop)object).sqn()[n17]).exk();
            azu2.him = Timestamp.valueOf(string2).getTime();
            String string3 = ((noq)noo2.sql()[i].sqn()[n18]).exk();
            if (string3 != null && !string3.equals("null")) {
                Element element = and.aef(string3);
                azu2.caq = and.aag(element);
            }
            azv2.hiu = azu2;
            arrayList.add(azv2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        SFGUID sFGUID = net.aal(net.bpct, this.aop.axt(), this.aop.getGUID().getObjectSpaceGUID());
        object = (gaq)this.aop.getMessageDelegator().aap(29967, this.aop.getGUID(), sFGUID);
        ((gaq)object).airi = arrayList.toArray(new azv[0]);
        this.aop.getMessageDelegator().abd((SFMessageBase)object);
    }

    private void aag(noo noo2) {
        if (noo2.lrj() != 0) {
            return;
        }
        String[] stringArray = new String[noo2.sql().length];
        int[] nArray = new int[noo2.sql().length];
        for (int i = 0; i < noo2.sql().length; ++i) {
            stringArray[i] = ((noq)noo2.sql()[i].sqn()[0]).exk();
            nArray[i] = ((nom)noo2.sql()[i].sqn()[1]).getValue();
        }
        SFGUID sFGUID = net.aal(net.bpct, this.aop.axt(), this.aop.getGUID().getObjectSpaceGUID());
        gar gar2 = (gar)this.aop.getMessageDelegator().aap(29960, this.aop.getGUID(), sFGUID);
        gar2.airj = stringArray;
        gar2.aghq = nArray;
        this.aop.getMessageDelegator().abd(gar2);
    }

    private void aag(List list, boolean bl) {
        SFVector3 sFVector3 = this.aop.awu() && this.aop.axi() != null && this.aop.axi().gdz() != null ? this.aop.axi().gdz().gaw() : null;
        Collections.sort(list, reu.aab(bl, sFVector3));
    }

    private BigDecimal aaa(azu azu2, BigDecimal bigDecimal, SFVector3 sFVector3) {
        return reu.aaa(bigDecimal, reu.aaa(azu2.ResourceType, azu2.hii, sFVector3));
    }

    private void aaa(azu azu2, BigDecimal bigDecimal, SFVector3 sFVector3, String string) {
        if (bigDecimal.signum() <= 0) {
            return;
        }
        nhv.aav(4, "SFPlayerMarketManager", string + " cross-region tax " + String.valueOf(bigDecimal.setScale(2, RoundingMode.HALF_UP)) + " charged to character " + this.aop.getGUID().getObjectSpaceGUID() + " on order " + azu2.ID + " (listed in " + qzu.cfz(azu2.hii) + ", player in " + qzu.ame(sFVector3) + ")");
    }

    private static boolean aaa(azu azu2, int n, float f, float f2) {
        if (azu2 == null || n <= 0) {
            return false;
        }
        afm[] afmArray = azu2.caq;
        if (afmArray == null) {
            return false;
        }
        aft aft2 = null;
        aft aft3 = null;
        for (afm afm2 : afmArray) {
            if (!(afm2 instanceof aft)) continue;
            if (afm2.getType() == 1600) {
                aft2 = (aft)afm2;
                continue;
            }
            if (afm2.getType() != 1584) continue;
            aft3 = (aft)afm2;
        }
        Object object = null;
        if (aft2 != null && aft2.aoc() == n) {
            object = aft2;
        } else if (aft3 != null && aft3.aoc() == n) {
            object = aft3;
        }
        if (object == null) {
            return false;
        }
        if (f <= 0.0f && f2 <= 0.0f) {
            return true;
        }
        azm azm2 = (azm)SFGamelogicInfo.scf().get(n);
        if (azm2 == null) {
            return true;
        }
        float f3 = azm2.getEnchantmentMagnitude();
        if (f3 <= 0.0f) {
            return true;
        }
        float f4 = ((aft)object).aog();
        float f5 = f4 * 10.0f / f3;
        float f6 = 0.3f;
        if (f > 0.0f && f5 < f - 0.3f) {
            return false;
        }
        return !(f2 > 0.0f) || !(f5 > f2 + 0.3f);
    }

    private void aaa(noo noo2, gao gao2, int n, boolean bl) {
        Object object;
        boolean bl2;
        if (noo2.lrj() != 0) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        String string = this.aop.awu() && this.aop.axi() != null && this.aop.axi().gdz() != null ? qzu.ame(this.aop.axi().gdz().gaw()) : null;
        int n2 = gao2 != null ? gao2.hqo() : 2;
        boolean bl3 = !bl && gao2 != null && n2 == 6;
        boolean bl4 = bl2 = !bl && gao2 != null && (n2 == 1 || n2 == 4);
        if (noo2.sql().length > 0) {
            int n3;
            for (n3 = 0; n3 < noo2.sql().length; ++n3) {
                object = new azu();
                int n4 = ((nom)noo2.sql()[n3].sqn()[0]).getValue();
                ((azu)object).ID = ((nom)noo2.sql()[n3].sqn()[0]).getValue();
                String string2 = ((noq)noo2.sql()[n3].sqn()[2]).exk();
                long l = Timestamp.valueOf(string2).getTime();
                ((azu)object).him = l < System.currentTimeMillis() ? -1L : l;
                ((azu)object).aai = ((noq)noo2.sql()[n3].sqn()[3]).exk();
                ((azu)object).ResourceName = ((noq)noo2.sql()[n3].sqn()[4]).exk();
                ((azu)object).hii = ((noq)noo2.sql()[n3].sqn()[5]).exk();
                ((azu)object).ResourceType = ((nom)noo2.sql()[n3].sqn()[6]).getValue();
                ((azu)object).hij = ((nom)noo2.sql()[n3].sqn()[7]).getValue();
                ((azu)object).hik = ((nol)noo2.sql()[n3].sqn()[8]).cod();
                ((azu)object).gjm = ((nom)noo2.sql()[n3].sqn()[9]).getValue();
                ((azu)object).hil = ((noq)noo2.sql()[n3].sqn()[10]).exk();
                String string3 = ((noq)noo2.sql()[n3].sqn()[11]).exk();
                int n5 = ((nom)noo2.sql()[n3].sqn()[12]).getValue();
                boolean bl5 = ((azu)object).Active = n5 == 1;
                if (string3 != null && !string3.equals("null")) {
                    Element element = and.aef(string3);
                    afm[] afmArray = and.aag(element);
                    if (afmArray != null) {
                        ArrayList arrayList2 = ner.rzj();
                        for (afm afm2 : afmArray) {
                            if (afm2 instanceof aft) {
                                arrayList2.add((aft)afm2);
                                continue;
                            }
                            ((azu)object).aab(afm2);
                        }
                        for (aft aft2 : arrayList2) {
                            ((azu)object).aaa(aft2);
                        }
                    }
                    if (((azu)object).Active && !this.eyy.contains(((azu)object).ID)) {
                        this.eyy.add(((azu)object).ID);
                    }
                    ((azu)object).cie();
                    ((azu)object).cid();
                }
                if (gao2 != null && gao2.aird > 0 && !SFPlayerMarketManager.aaa((azu)object, gao2.aird, gao2.aire, gao2.airf)) continue;
                if (bl3) {
                    if (!qzu.abc(((azu)object).ResourceType, ((azu)object).hii, string)) continue;
                    if (arrayList.size() >= Math.max(1, gao2.aiqu)) break;
                }
                arrayList.add(object);
            }
            if (bl2 && arrayList.size() > 0) {
                this.aag(arrayList, n == SFPlayerMarketManager$OrderType.SALE.ordinal());
                n3 = Math.max(1, gao2.aiqu);
                while (arrayList.size() > n3) {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
        }
        SFGUID sFGUID = net.aal(net.bpct, this.aop.axt(), this.aop.getGUID().getObjectSpaceGUID());
        object = (gap)this.aop.getMessageDelegator().aap(29959, this.aop.getGUID(), sFGUID);
        ((gap)object).blt(n2);
        ((gap)object).airg = n == SFPlayerMarketManager$OrderType.SALE.ordinal();
        ((gap)object).airc = bl;
        ((gap)object).airh = arrayList.toArray(new azu[0]);
        this.aop.getMessageDelegator().abd((SFMessageBase)object);
    }

    private void aaa(noo noo2, gah gah2) {
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFPlayerMarketManager", "handleSaleOrderResult() Error Code: " + noo2.lrj() + "resource: " + SFResourceConstants.brt(gah2.ResourceType));
            this.aop.aaa("Failed to add sale order. Please contact a GM for help.", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        this.bkm();
    }

    private void aaa(noo noo2, gau gau2) {
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingSellRequests() Error Code: " + noo2.lrj());
            this.agt(gau2.ili);
            return;
        }
        if (noo2.sql().length <= 0) {
            this.aop.aaa("", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            this.agt(gau2.ili);
            return;
        }
        azu azu2 = new azu();
        int n = ((nom)noo2.sql()[0].sqn()[7]).getValue();
        if (SFPlayerMarketManager$OrderType.values()[n].equals((Object)SFPlayerMarketManager$OrderType.SALE)) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingSellRequests() wrong order type?!");
            this.agt(gau2.ili);
            return;
        }
        azu2.ID = ((nom)noo2.sql()[0].sqn()[0]).getValue();
        int n2 = ((nom)noo2.sql()[0].sqn()[1]).getValue();
        String string = ((noq)noo2.sql()[0].sqn()[3]).exk();
        azu2.him = Timestamp.valueOf(string).getTime();
        azu2.aai = ((noq)noo2.sql()[0].sqn()[4]).exk();
        boolean bl = ((nom)noo2.sql()[0].sqn()[5]).getValue() == 1;
        azu2.hii = ((noq)noo2.sql()[0].sqn()[6]).exk();
        azu2.ResourceType = ((nom)noo2.sql()[0].sqn()[8]).getValue();
        azu2.ResourceName = ((noq)noo2.sql()[0].sqn()[9]).exk();
        azu2.hij = ((nom)noo2.sql()[0].sqn()[10]).getValue();
        azu2.hik = ((nol)noo2.sql()[0].sqn()[11]).cod();
        azu2.gjm = ((nom)noo2.sql()[0].sqn()[12]).getValue();
        azu2.hil = Double.toString(((noi)noo2.sql()[0].sqn()[14]).lak());
        int n3 = ((nom)noo2.sql()[0].sqn()[16]).getValue();
        cdi cdi2 = this.aop.axi().haj().ase(gau2.ili);
        if (cdi2 == null) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingSellRequests() We don't seem to have this item " + String.valueOf(gau2.ili));
            return;
        }
        if (cdi2.getResourceType() != azu2.ResourceType) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingSellRequests() resource type mismatch - item is " + cdi2.getResourceType() + " but order " + azu2.ID + " wants " + azu2.ResourceType);
            String string2 = "UPDATE market_orders SET Active = " + (azu2.gjm > 0) + ", Quantity = " + azu2.gjm + " WHERE ID = " + azu2.ID;
            this.aab(string2, this.bkp());
            this.agt(cdi2.getGUID());
            this.aop.aaa("That item does not match what this order is buying.", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        cec cec2 = (cec)this.aop.axi().hag().fgb();
        boolean bl2 = false;
        BigDecimal bigDecimal = new BigDecimal("1");
        if (cdi2.fnz()) {
            if (gau2.gjm > azu2.gjm) {
                bigDecimal = new BigDecimal(azu2.gjm);
                if (cec2.abk(cdi2.getGUID(), azu2.gjm)) {
                    bl2 = true;
                }
            } else {
                bigDecimal = new BigDecimal(gau2.gjm);
                if (cec2.abk(cdi2.getGUID(), gau2.gjm)) {
                    bl2 = true;
                }
            }
        } else if (cec2.abh(cdi2)) {
            bl2 = true;
        }
        if (!bl2) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingSellRequests() Could not remove item " + String.valueOf(cdi2.getGUID()) + " resetting order ID=" + azu2.ID);
            String string3 = "UPDATE market_orders SET Active = " + (azu2.gjm > 0) + ", Quantity = " + azu2.gjm + " WHERE ID = " + azu2.ID;
            int n4 = this.bkp();
            this.aab(string3, n4);
            this.agt(cdi2.getGUID());
            return;
        }
        BigDecimal bigDecimal2 = new BigDecimal(azu2.hil).multiply(bigDecimal);
        BigDecimal bigDecimal3 = bigDecimal2.multiply(SFMarketConstants.exw);
        SFVector3 sFVector3 = this.aop.axi().gdz().gaw();
        BigDecimal bigDecimal4 = this.aaa(azu2, bigDecimal2, sFVector3);
        BigDecimal bigDecimal5 = bigDecimal2.subtract(bigDecimal3).subtract(bigDecimal4);
        azu2.gjm = bigDecimal.intValue();
        gav gav2 = (gav)this.aop.getMessageDelegator().aap(29966, this.aop.getGUID(), net.bozl);
        gav2.hiu = azu2;
        gav2.aiqt = n2;
        this.aop.getMessageDelegator().abd(gav2);
        this.aop.azy().aar(bigDecimal5);
        this.aaa(azu2, bigDecimal4, sFVector3, "handlePendingSellRequests()");
        if (this.aop.axi().hgr().aab(SFSessionConstants$SessionTypes.SESSION_MARKET) != null) {
            this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_REFRESH);
        }
    }

    private void aaa(noo noo2, gam gam2) {
        Object object;
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePurchaseQueryResults() Error Code: " + noo2.lrj());
            return;
        }
        if (noo2.sql().length <= 0) {
            return;
        }
        azu azu2 = new azu();
        int n = ((nom)noo2.sql()[0].sqn()[7]).getValue();
        if (SFPlayerMarketManager$OrderType.values()[n].equals((Object)SFPlayerMarketManager$OrderType.BUY)) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingSellRequests() wrong order type?!");
            return;
        }
        azu2.ID = ((nom)noo2.sql()[0].sqn()[0]).getValue();
        String string = ((noq)noo2.sql()[0].sqn()[3]).exk();
        azu2.him = Timestamp.valueOf(string).getTime();
        azu2.aai = ((noq)noo2.sql()[0].sqn()[4]).exk();
        azu2.Active = ((nom)noo2.sql()[0].sqn()[5]).getValue() == 1;
        azu2.hii = ((noq)noo2.sql()[0].sqn()[6]).exk();
        azu2.ResourceType = ((nom)noo2.sql()[0].sqn()[8]).getValue();
        azu2.ResourceName = ((noq)noo2.sql()[0].sqn()[9]).exk();
        azu2.hij = ((nom)noo2.sql()[0].sqn()[10]).getValue();
        azu2.hik = ((nol)noo2.sql()[0].sqn()[11]).cod();
        azu2.gjm = ((nom)noo2.sql()[0].sqn()[12]).getValue();
        azu2.hil = Double.toString(((noi)noo2.sql()[0].sqn()[14]).lak());
        BigDecimal bigDecimal = new BigDecimal(azu2.hil);
        BigDecimal bigDecimal2 = new BigDecimal(gam2.aiqs);
        if (bigDecimal.compareTo(bigDecimal2) != 0) {
            this.aop.aaa("The unit price for this item has changed, this request has been cancelled.", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        String string2 = ((noq)noo2.sql()[0].sqn()[15]).exk();
        if (string2 != null && !string2.equals("null")) {
            object = and.aef(string2);
            azu2.caq = and.aag((Element)object);
        }
        if (gam2.gjm > azu2.gjm) {
            gam2.gjm = azu2.gjm;
        }
        object = new BigDecimal(azu2.hil);
        BigDecimal bigDecimal3 = ((BigDecimal)object).multiply(new BigDecimal(Integer.toString(gam2.gjm)));
        SFVector3 sFVector3 = new SFVector3(this.aop.axi().gdz().gaw());
        BigDecimal bigDecimal4 = this.aaa(azu2, bigDecimal3, sFVector3);
        bigDecimal3 = SFMarketConstants.aaa(sFVector3, azu2.hii, bigDecimal3).add(bigDecimal3).add(bigDecimal4);
        cff cff2 = this.aop.azy();
        if (!cff2.aan(bigDecimal3)) {
            this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NOT_ENOUGH_GOLD);
            return;
        }
        String string3 = SFDarkfallConfig.ajj(sFVector3);
        String string4 = "CALL purchaseMarketOrder(" + gam2.hir + "," + gam2.gjm + "," + this.aop.getGUID().getObjectSpaceGUID() + ",'" + string3 + "', '" + String.valueOf(object) + "')";
        int n2 = this.bkp();
        this.ezh.put(n2, gam2);
        this.clls.put(n2, sFVector3);
        this.aab(string4, n2);
    }

    private void aaa(noo noo2, gam gam2, SFVector3 sFVector3) {
        if (sFVector3 == null) {
            sFVector3 = this.aop.axi().gdz().gaw();
        }
        cff cff2 = this.aop.azy();
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingPurchases() Error Code: " + noo2.lrj());
            return;
        }
        if (noo2.sql().length <= 0) {
            return;
        }
        azu azu2 = new azu();
        int n = ((nom)noo2.sql()[0].sqn()[7]).getValue();
        if (SFPlayerMarketManager$OrderType.values()[n].equals((Object)SFPlayerMarketManager$OrderType.BUY)) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingPurchases() wrong order type?!");
            return;
        }
        azu2.ID = ((nom)noo2.sql()[0].sqn()[0]).getValue();
        int n2 = ((nom)noo2.sql()[0].sqn()[1]).getValue();
        String string = ((noq)noo2.sql()[0].sqn()[3]).exk();
        azu2.him = Timestamp.valueOf(string).getTime();
        azu2.aai = ((noq)noo2.sql()[0].sqn()[4]).exk();
        azu2.hii = ((noq)noo2.sql()[0].sqn()[6]).exk();
        azu2.ResourceType = ((nom)noo2.sql()[0].sqn()[8]).getValue();
        azu2.ResourceName = ((noq)noo2.sql()[0].sqn()[9]).exk();
        azu2.hij = ((nom)noo2.sql()[0].sqn()[10]).getValue();
        azu2.hik = ((nol)noo2.sql()[0].sqn()[11]).cod();
        azu2.gjm = ((nom)noo2.sql()[0].sqn()[12]).getValue();
        azu2.hil = Double.toString(((noi)noo2.sql()[0].sqn()[14]).lak());
        String string2 = ((noq)noo2.sql()[0].sqn()[15]).exk();
        if (string2 != null && !string2.equals("null")) {
            Element element = and.aef(string2);
            azu2.caq = and.aag(element);
        }
        int n3 = noo2.sql()[0].sqn().length - 1;
        int n4 = ((nom)noo2.sql()[0].sqn()[n3]).getValue();
        BigDecimal bigDecimal = new BigDecimal(azu2.hil);
        bigDecimal = bigDecimal.multiply(new BigDecimal(n4));
        BigDecimal bigDecimal2 = this.aaa(azu2, bigDecimal, sFVector3);
        if (!cff2.aao(bigDecimal = SFMarketConstants.aaa(sFVector3, azu2.hii, bigDecimal).add(bigDecimal).add(bigDecimal2))) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingPurchases() could not take " + String.valueOf(bigDecimal) + " gold from character " + this.aop.getGUID().getObjectSpaceGUID() + ", restoring " + n4 + " to order " + azu2.ID);
            this.aab("UPDATE market_orders SET Active = true, Quantity = Quantity + " + n4 + " WHERE ID = " + azu2.ID, this.bkp());
            this.aab("DELETE FROM market_transactions WHERE OrderID = " + azu2.ID + " AND CustomerID = " + this.aop.getGUID().getObjectSpaceGUID() + " AND Quantity = " + n4 + " AND OwnerCompleted = false ORDER BY ID DESC LIMIT 1", this.bkp());
            this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NOT_ENOUGH_GOLD);
            return;
        }
        this.aaa(azu2, bigDecimal2, sFVector3, "handlePendingPurchases()");
        if (this.aop.axi().hgr().aab(SFSessionConstants$SessionTypes.SESSION_MARKET) != null) {
            this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_REFRESH);
        }
        fww fww2 = (fww)this.aop.getMessageDelegator().aap(7955, this.aop.getGUID(), this.aop.getGUID());
        fww2.ResourceTypes = new int[]{azu2.ResourceType};
        fww2.ahtg = new int[]{n4};
        fww2.aikp = false;
        fww2.aiko = new afn[]{new afn(azu2.caq)};
        azu2.gjm = n4;
        gan gan2 = (gan)this.aop.getMessageDelegator().aap(29965, this.aop.getGUID(), net.bozl);
        gan2.hiu = azu2;
        gan2.aiqt = n2;
        this.aop.getMessageDelegator().abd(gan2);
        this.aop.aaa(fww2);
    }

    private void aab(noo noo2, gah gah2) {
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFPlayerMarketManager", "handleBuyOrderResults() Error Code: " + noo2.lrj());
            this.aop.aaa("Failed to add buy order for " + SFResourceConstants.brt(gah2.ResourceType) + " DB ERROR: " + noo2.lrj(), SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        this.bkm();
    }

    private void bkl() {
        int n = this.bkp();
        String string = "CALL marketReceivingQuery(" + this.aop.getGUID().getObjectSpaceGUID() + ")";
        this.eyz.add(n);
        this.aab(string, n);
    }

    private void bkm() {
        gao gao2 = (gao)this.aop.getMessageDelegator().aap(29958, this.aop.getGUID(), this.aop.getGUID());
        gao2.blt(2);
        gao2.bfa(net.dgh);
        gao2.ResourceName = "";
        gao2.aiqx = null;
        gao2.aiqu = 200;
        gao2.aiqv = SFMarketConstants$OrderBy.ID.ordinal();
        gao2.aiqw = false;
        gao2.aiqy = null;
        gao2.aiqz = null;
        gao2.aira = null;
        gao2.ngo = 1;
        gao2.airb = 0.0f;
        gao2.eyq = this.aop.awb();
        gao2.airc = true;
        Object object = and.aee(gao2.ResourceName);
        object = "\"" + (String)object + "\"";
        Object object2 = this.aac(gao2.aiqx);
        object2 = "\"" + (String)object2 + "\"";
        int n = Math.max(1, Math.min(gao2.aiqu, 600));
        int n2 = gao2.aiqv;
        boolean bl = gao2.aiqw;
        Object object3 = gao2.aiqy;
        object3 = object3 == null || ((String)object3).trim().equals("") ? null : "\"" + and.aee((String)object3) + "\"";
        Object object4 = gao2.eyq;
        object4 = object4 == null || ((String)object4).trim().equals("") ? null : "\"" + and.aee((String)object4) + "\"";
        String string = null;
        if (gao2.airb > 0.0f) {
            string = Float.toString(gao2.airb);
        }
        String string2 = this.cfm(gao2.aiqz);
        String string3 = this.cfm(gao2.aira);
        for (int i = 0; i < SFPlayerMarketManager$OrderType.ezm; ++i) {
            String string4 = ", ";
            Object object5 = "CALL queryMarketPersonal(";
            object5 = (String)object5 + i + string4;
            object5 = (String)object5 + this.aop.getGUID().getObjectSpaceGUID() + string4;
            object5 = (String)object5 + n + string4;
            object5 = (String)object5 + n2 + string4;
            object5 = (String)object5 + bl + string4;
            object5 = (String)object5 + (String)object3 + string4;
            object5 = (String)object5 + string2 + string4;
            object5 = (String)object5 + string3 + string4;
            object5 = (String)object5 + gao2.ngo + string4;
            object5 = (String)object5 + string + string4;
            object5 = (String)object5 + (String)object4 + string4;
            object5 = (String)object5 + (String)object2 + ")";
            int n3 = this.bkp();
            this.ezb.put(n3, new nhz(i, gao2));
            this.aab((String)object5, n3);
        }
    }

    private void aaa(gao gao2) {
        Object object = and.aee(gao2.ResourceName);
        object = "\"" + (String)object + "\"";
        Object object2 = this.aac(gao2.aiqx);
        object2 = "\"" + (String)object2 + "\"";
        int n = Math.max(1, Math.min(gao2.aiqu, 600));
        if (!gao2.airc) {
            if (gao2.hqo() == 1) {
                n = Math.max(n, 25);
            } else if (gao2.hqo() == 4) {
                n = Math.max(n, 500);
            } else if (gao2.hqo() == 6) {
                n = Math.max(n, 600);
            }
        }
        int n2 = gao2.aiqv;
        boolean bl = gao2.aiqw;
        Object object3 = gao2.aiqy;
        object3 = object3 == null || ((String)object3).trim().equals("") ? null : "\"" + and.aee((String)object3) + "\"";
        Object object4 = gao2.eyq;
        object4 = object4 == null || ((String)object4).trim().equals("") ? null : "\"" + and.aee((String)object4) + "\"";
        String string = null;
        if (gao2.airb > 0.0f) {
            string = Float.toString(gao2.airb);
        }
        String string2 = this.cfm(gao2.aiqz);
        String string3 = this.cfm(gao2.aira);
        for (int i = 0; i < SFPlayerMarketManager$OrderType.ezm; ++i) {
            Object object5;
            int n3;
            if (!gao2.airc && gao2.aird > 0) {
                n3 = SFResourceConstants.aql(gao2.ResourceName);
                StringBuilder stringBuilder = new StringBuilder(512);
                stringBuilder.append("SELECT ID, OrderType, Expiration, CharacterName, ResourceName, Location, ").append("ResourceType, ItemGrade, Durability, Quantity, CONCAT(Price, '') AS Price, ").append("Attributes, Active FROM market_orders WHERE OrderType = ").append(i).append(" AND Active = 1 AND Expiration > NOW()");
                if (n3 > 0) {
                    stringBuilder.append(" AND ResourceType = ").append(n3);
                }
                stringBuilder.append(" AND Attributes LIKE '%Data=\"").append(gao2.aird).append(" %'").append(" AND (Attributes LIKE '%Type=\"1600\"%' OR Attributes LIKE '%Type=\"1584\"%')");
                if (object3 != null) {
                    stringBuilder.append(" AND Location = ").append((String)object3);
                }
                if (string2 != null) {
                    stringBuilder.append(" AND Price >= ").append(string2);
                }
                if (string3 != null) {
                    stringBuilder.append(" AND Price <= ").append(string3);
                }
                if (gao2.ngo > 0) {
                    stringBuilder.append(" AND Quantity >= ").append(gao2.ngo);
                }
                if (string != null) {
                    stringBuilder.append(" AND Durability >= ").append(string);
                }
                if (object4 != null) {
                    stringBuilder.append(" AND CharacterName LIKE '%").append(and.aee(gao2.eyq.trim()).replace("%", "\\%").replace("_", "\\_")).append("%'");
                }
                stringBuilder.append(" ORDER BY CAST(Price AS UNSIGNED) ASC LIMIT ").append(n);
                object5 = stringBuilder.toString();
            } else {
                String string4 = ", ";
                object5 = "CALL queryMarket(";
                if (gao2.airc) {
                    object5 = "CALL queryMarketPersonal(";
                }
                object5 = (String)object5 + i + string4;
                if (gao2.airc) {
                    object5 = (String)object5 + this.aop.getGUID().getObjectSpaceGUID() + string4;
                } else {
                    object5 = (String)object5 + (String)object + string4;
                    int n4 = SFResourceConstants.aql(gao2.ResourceName);
                    object5 = (String)object5 + n4 + string4;
                }
                object5 = (String)object5 + n + string4;
                object5 = (String)object5 + n2 + string4;
                object5 = (String)object5 + bl + string4;
                object5 = (String)object5 + (String)object3 + string4;
                object5 = (String)object5 + string2 + string4;
                object5 = (String)object5 + string3 + string4;
                object5 = (String)object5 + gao2.ngo + string4;
                object5 = (String)object5 + string + string4;
                object5 = (String)object5 + (String)object4 + string4;
                object5 = (String)object5 + (String)object2 + ")";
            }
            n3 = this.bkp();
            if (gao2.airc) {
                this.ezb.put(n3, new nhz(i, gao2));
            } else {
                this.bgv.put(n3, new nhz(i, gao2));
            }
            this.aab((String)object5, n3);
        }
    }

    private String aac(String[] stringArray) {
        if (stringArray == null || stringArray.length == 0) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : stringArray) {
            String string2 = and.aee(string);
            stringBuilder.append(string2.replace("'", "\\'")).append(",");
        }
        stringBuilder.deleteCharAt(stringBuilder.length() - 1);
        return stringBuilder.toString();
    }

    private void aaa(gaf gaf2) {
        int n = this.bkp();
        String string = "call cancelMarketOrder(" + gaf2.hir + ", " + this.aop.getGUID().getObjectSpaceGUID() + ")";
        this.ezi.put(n, gaf2);
        this.aab(string, n);
    }

    private void aaa(gag gag2) {
        if (gag2.hir <= 0) {
            return;
        }
        if (gag2.hil == null || gag2.hil.equals("")) {
            return;
        }
        if (!this.cfl(gag2.hil)) {
            nhv.aav(5, "SFPlayerMarketManager", "handleChangeOrderRequest() rejected non-positive price: " + gag2.hil);
            return;
        }
        String string = "SELECT Price, OrderType, Quantity FROM market_orders WHERE ID=" + gag2.hir + " and ACTIVE=true and Expiration > now() and CharacterID=" + this.aop.getGUID().getObjectSpaceGUID() + " LIMIT 1";
        int n = this.bkp();
        this.eze.put(n, gag2);
        this.aab(string, n);
    }

    private void aaa(noo noo2, gag gag2) {
        if (noo2.lrj() != 0) {
            return;
        }
        if (noo2.sql().length > 0) {
            Object object;
            String string = Double.toString(((noi)noo2.sql()[0].sqn()[0]).lak());
            int n = ((nom)noo2.sql()[0].sqn()[1]).getValue();
            int n2 = ((nom)noo2.sql()[0].sqn()[2]).getValue();
            BigDecimal bigDecimal = new BigDecimal(n2);
            BigDecimal bigDecimal2 = new BigDecimal(string);
            BigDecimal bigDecimal3 = new BigDecimal(gag2.hil);
            int n3 = bigDecimal2.compareTo(bigDecimal3);
            if (n3 == 0) {
                return;
            }
            boolean bl = n3 < 0;
            BigDecimal bigDecimal4 = new BigDecimal("100");
            if (bl && n == SFPlayerMarketManager$OrderType.SALE.ordinal()) {
                var12_12 = SFMarketConstants.exw;
                bigDecimal4 = bigDecimal3.subtract(bigDecimal2).multiply(var12_12).multiply(bigDecimal);
                if (bigDecimal4.compareTo(new BigDecimal("10")) < 0) {
                    bigDecimal4 = new BigDecimal("10");
                }
            } else if (bl && n == SFPlayerMarketManager$OrderType.BUY.ordinal()) {
                var12_12 = bigDecimal3.subtract(bigDecimal2);
                object = SFMarketConstants.exw;
                bigDecimal4 = var12_12.add(bigDecimal3.subtract(bigDecimal2).multiply((BigDecimal)object)).multiply(bigDecimal);
            } else if (!bl && n == SFPlayerMarketManager$OrderType.BUY.ordinal()) {
                var12_12 = bigDecimal2.subtract(bigDecimal3);
                bigDecimal4 = var12_12.multiply(bigDecimal).subtract(BigDecimal.valueOf(100L));
            }
            if (bl && !this.aop.azy().aan(bigDecimal4)) {
                this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_PRICE_ADJUST_FAIL, new nls(gag2.hir));
                return;
            }
            int n4 = this.bkp();
            object = "UPDATE market_orders SET Price = " + bigDecimal3.toString() + " WHERE ID=" + gag2.hir + " AND CharacterID=" + this.aop.getGUID().getObjectSpaceGUID();
            gag2.aiqh = bigDecimal4.toString();
            gag2.aiqi = string;
            gag2.aiqj = n;
            gag2.aiqk = bl;
            this.ezf.put(n4, gag2);
            this.aab((String)object, n4);
        }
    }

    private void aab(noo noo2, gag gag2) {
        boolean bl = false;
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingOrderAdjustment() SQL Error: " + noo2.lrj());
            bl = true;
        }
        if (noo2.sqm() <= 0) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingOrderAdjustment() No rows changed?!");
            bl = true;
        }
        BigDecimal bigDecimal = new BigDecimal(gag2.aiqh);
        if (this.aop.azy() == null) {
            nhv.acz("SFPlayerMarketManager", "handlePendingOrderAdjustment() Player " + this.aop.awb() + " has a null wallet manager, might be logged out.");
            bl = true;
        }
        if (!bl) {
            if (!gag2.aiqk && gag2.aiqj == SFPlayerMarketManager$OrderType.BUY.ordinal()) {
                nhv.aav(5, "SFPlayerMarketManager", "handlePendingOrderAdjustment() reimbursing for buy order decrease: " + String.valueOf(bigDecimal));
                int n = bigDecimal.compareTo(BigDecimal.ZERO);
                if (n > 0) {
                    this.aop.azy().aaj(bigDecimal);
                }
            } else if (!this.aop.azy().aao(bigDecimal)) {
                nhv.aav(5, "SFPlayerMarketManager", "handlePendingOrderAdjustment() could not take from wallet: " + String.valueOf(bigDecimal));
                this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_PRICE_ADJUST_FAIL, new nls(gag2.hir));
                bl = true;
            }
        }
        if (bl) {
            String string = "UPDATE market_orders SET Price = " + gag2.aiqi + " WHERE ID=" + gag2.hir + " AND CharacterID=" + this.aop.getGUID().getObjectSpaceGUID();
            this.aab(string, this.bkp());
            this.aop.aaa("Order adjustment failed", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        BigDecimal bigDecimal2 = new BigDecimal(gag2.aiqh);
        this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_PRICE_ADJUST_SUCCESS, new nls(gag2.hir));
        this.aop.aaa("Order adjustment completed. Cost: " + String.valueOf(bigDecimal2), SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
    }

    private void aaa(noo noo2, gaf gaf2) {
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFPlayerMarketManager", "handlePendingCancellationRequest() sql error: " + noo2.lrj());
            this.aop.aaa("Error code: " + noo2.lrj() + " cancellation failed!", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        if (noo2.sql().length > 0) {
            Object object;
            int n = ((nom)noo2.sql()[0].sqn()[0]).getValue();
            int n2 = ((nom)noo2.sql()[0].sqn()[7]).getValue();
            int n3 = ((nom)noo2.sql()[0].sqn()[12]).getValue();
            if (n3 <= 0) {
                this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_CANCEL_ORDER_NO_ITEMS);
                this.bkm();
                return;
            }
            if (n2 == 1) {
                String string = Double.toString(((noi)noo2.sql()[0].sqn()[14]).lak());
                BigDecimal bigDecimal = new BigDecimal(string).multiply(new BigDecimal(n3));
                this.aop.azy().aaj(bigDecimal);
                nlg[] nlgArray = new nlg[]{new nls(n), new nly(bigDecimal.toString())};
                this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_CANCELLED_BUY_ORDER, nlgArray);
                return;
            }
            int n4 = ((nom)noo2.sql()[0].sqn()[8]).getValue();
            String string = ((noq)noo2.sql()[0].sqn()[15]).exk();
            afm[] afmArray = null;
            if (string != null && !string.equals("null")) {
                object = and.aef(string);
                afmArray = and.aag((Element)object);
            }
            object = (fww)this.aop.getMessageDelegator().aap(7955, this.aop.getGUID(), this.aop.getGUID());
            ((fww)object).ResourceTypes = new int[]{n4};
            ((fww)object).ahtg = new int[]{n3};
            ((fww)object).aikp = false;
            ((fww)object).aiko = new afn[]{new afn(afmArray)};
            this.aop.aaa((fww)object);
            nlg[] nlgArray = new nlg[]{new nls(n), new nls(n3), new nly(SFResourceConstants.brt(n4))};
            this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_CANCELLED_SELL_ORDER, nlgArray);
        } else {
            this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_CANCEL_ORDER_FAILED);
            this.bkm();
        }
    }

    private void aaa(gat gat2) {
        String string = "SELECT * FROM market_orders WHERE ID = " + gat2.hir + " AND Expiration < NOW() AND Refunded = 0 AND CharacterID = " + this.aop.getGUID().getObjectSpaceGUID();
        int n = this.bkp();
        this.ezk.put(n, gat2);
        this.aab(string, n);
    }

    private void aaa(gas gas2) {
        Object object = "SELECT t.ID, t.Quantity, o.OrderType, o.ResourceType, t.UnitPrice, o.ItemGrade, o.Durability, o.Attributes, o.Location";
        object = (String)object + " FROM market_transactions AS t";
        object = (String)object + " INNER JOIN market_orders AS o ON o.ID = t.OrderID";
        object = (String)object + " WHERE t.ID = " + gas2.ID + " AND t.OwnerID = " + this.aop.getGUID().getObjectSpaceGUID() + " AND CompletedTimestamp IS NULL";
        int n = this.bkp();
        this.ezj.put(n, gas2);
        this.aab((String)object, n);
    }

    private void aaa(gah gah2) {
        if (gah2.ili == null && !gah2.aiql) {
            nhv.aav(5, "SFPlayerMarketManager", "submitNewMarketOrder() invalid ResourceType");
            return;
        }
        if (!this.cfl(gah2.hil) || gah2.gjm <= 0) {
            nhv.aav(5, "SFPlayerMarketManager", "submitNewMarketOrder() rejected non-positive Price/Quantity: price=" + gah2.hil + " qty=" + gah2.gjm);
            this.aop.aaa("Invalid price or quantity.", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        if (gah2.aiql) {
            this.aab(gah2);
        } else {
            this.aac(gah2);
        }
    }

    private void aab(gah gah2) {
        if (!SFResourceConstants.bun(gah2.ResourceType)) {
            this.aop.aaa(SFResourceConstants.brt(gah2.ResourceType) + " is not a marketable item", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(gah2.hil).multiply(new BigDecimal(gah2.gjm));
        BigDecimal bigDecimal2 = bigDecimal.multiply(SFMarketConstants.exv);
        BigDecimal bigDecimal3 = bigDecimal.add(bigDecimal2);
        if (!this.aop.azy().aao(bigDecimal3)) {
            nhv.aav(5, "SFPlayerMarketManager", "setupNewBuyOrder() We don't have enough money or our money was locked!!");
            this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET, new nly("You do not have enough money!"));
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(11, gah2.aiqm);
        Timestamp timestamp = new Timestamp(calendar.getTimeInMillis());
        String string = this.eys.dww(gah2.ResourceType);
        int n = SFResourceConstants.vir;
        String string2 = this.aad(gah2.aiqn);
        String string3 = SFDarkfallConfig.ajj(this.aop.axi().gdz().gaw());
        String string4 = ", ";
        Object object = "CALL addMarketOrder(";
        object = (String)object + this.aop.getGUID().getObjectSpaceGUID() + string4;
        object = (String)object + ebq.atm(this.aop.awb()) + ", ";
        object = (String)object + "\"" + String.valueOf(timestamp) + "\", ";
        object = (String)object + gah2.ResourceType + string4;
        object = (String)object + "\"" + string + "\", ";
        object = (String)object + SFPlayerMarketManager$OrderType.BUY.ordinal() + string4;
        object = (String)object + n + string4;
        object = (String)object + "1.0" + string4;
        object = (String)object + gah2.gjm + string4;
        object = (String)object + gah2.hil + string4;
        object = (String)object + "null" + string4;
        object = (String)object + "\"" + string3 + "\", ";
        object = (String)object + "\"" + string2 + "\")";
        int n2 = this.bkp();
        this.ezc.put(n2, gah2);
        this.aab((String)object, n2);
    }

    private void aac(gah gah2) {
        gah2.ili = net.abd(this.aop.getGUID().getNodeID(), gah2.ili);
        cdi cdi2 = this.aop.axi().haj().ase(gah2.ili);
        if (cdi2 == null) {
            nhv.aav(5, "SFPlayerMarketManager", "setupNewSellOrder() No Item");
            return;
        }
        if (!cdi2.fnz() && gah2.gjm > 1) {
            this.aop.aaa("This item is not stackable and cannot have a quantity greater than 1!", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        if (!SFResourceConstants.bun(cdi2.getResourceType())) {
            nhv.aav(5, "SFPlayerMarketManger", "setupNewSellOrder() this item is not marketable");
            this.aop.aaa(SFResourceConstants.brt(gah2.ResourceType) + " is not a marketable item", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        if (cdi2.fnx() && cdi2.fqo().frv() != null && cdi2.fqo().frv().size() > 0) {
            nhv.aav(5, "SFPlayerMarketManger", "setupNewSellOrder() This container is not empty");
            this.aop.aaa("Container items cannot be added to the market if they are not empty!", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        if (cdi2.wvw() && (double)cdi2.foh() < 0.2) {
            nhv.aav(5, "SFPlayerMarketManger", "Item is below 20% durability, not selling. ");
            this.aop.aaa(SFResourceConstants.brt(cdi2.getResourceType()) + " is below 20% durability, cannot be sold.", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(gah2.gjm);
        BigDecimal bigDecimal2 = new BigDecimal(gah2.hil).multiply(bigDecimal);
        BigDecimal bigDecimal3 = bigDecimal2.multiply(SFMarketConstants.exv);
        if (!this.aop.azy().aan(bigDecimal3)) {
            this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET, new nly("You cannot afford the broker fee for this item!"));
            return;
        }
        if (cdi2.getGUID().getNodeID() != net.boqm) {
            SFGUID sFGUID = net.acu(net.tzr, cdi2.getGUID().getNodeID());
            gik gik2 = (gik)this.aop.getMessageDelegator().aap(7222, this.aop.getGUID(), sFGUID);
            gik2.ili = cdi2.getGUID();
            this.aop.getMessageDelegator().abd(gik2);
            this.ezl.put(cdi2.getGUID(), gah2);
            return;
        }
        if (gah2.gjm > cdi2.byd()) {
            nhv.aav(5, "SFPlayerMarketManager", "setupNewSellOrder() Item quantity is invalid");
            this.aop.aaa("You cannot sell more items then you actually have!", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        afm[] afmArray = null;
        SFObject sFObject = ((dxg)this.aop.getMessageDelegator()).kbs().aad(cdi2.getGUID());
        if (sFObject != null) {
            afmArray = ntd.aat(sFObject);
        }
        this.aaa(gah2, cdi2, afmArray);
    }

    private void aaa(gil gil2) {
        gah gah2 = (gah)this.ezl.remove(gil2.ili);
        cdi cdi2 = this.aop.axi().haj().ase(gah2.ili);
        if (cdi2 == null) {
            nhv.aav(5, "SFPlayerMarketManager", "handleRemoteItemAttributesResponse() item is null... but how did we get here if so?");
            this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET, new nly("SERVER ERROR #100 - Please contact support!"));
            return;
        }
        this.aaa(gah2, cdi2, gil2.caq);
    }

    private void aaa(gah gah2, cdi cdi2, afm[] afmArray) {
        BigDecimal bigDecimal = new BigDecimal(gah2.gjm).multiply(new BigDecimal(gah2.hil));
        BigDecimal bigDecimal2 = bigDecimal.multiply(SFMarketConstants.exv);
        BigDecimal bigDecimal3 = bigDecimal2.add(bigDecimal).multiply(SFMarketConstants.exw);
        if (!this.aop.azy().aan(bigDecimal2)) {
            this.aop.aaa("Not enough money in your wallet to complete this transaction!", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        if (!this.aop.azy().aao(bigDecimal2)) {
            this.aop.aaa("Unable to access your wallet!", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        String string = null;
        if (afmArray != null) {
            string = and.aab(afmArray);
        }
        if (string != null && string.contains("'")) {
            nhv.acz("SFPlayerMarketManager", String.format("Suspicious market activity. Player: %s accountID: %d Attributes: %s", this.aop.awb(), this.aop.aei(), string));
        }
        float f = 1.0f;
        if (cdi2.wvw()) {
            f = cdi2.foh();
        }
        cec cec2 = (cec)this.aop.axi().hag().fgb();
        boolean bl = false;
        if (cdi2.fnz()) {
            if (cec2.abk(cdi2.getGUID(), gah2.gjm)) {
                bl = true;
            }
        } else if (cec2.abh(cdi2)) {
            bl = true;
        }
        if (!bl) {
            nhv.aav(5, "SFPlayerMarketManager", "finishSellOrderSetup() We don't have enough money or our money was locked!!");
            nhv.aav(5, "SFPlayerMarketManager", "finishSellOrderSetup() item was not removed!");
            this.aop.aaa("Something is preventing us from removing your item, this order is cancelled and currency refunded", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            this.aop.azy().aaj(bigDecimal2);
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(11, gah2.aiqm);
        Date date = calendar.getTime();
        Timestamp timestamp = new Timestamp(date.getTime());
        String string2 = this.aad(gah2.aiqn);
        String string3 = SFDarkfallConfig.ajj(this.aop.axi().gdz().gaw());
        String string4 = ", ";
        Object object = "CALL addMarketOrder(";
        object = (String)object + this.aop.getGUID().getObjectSpaceGUID() + string4;
        object = (String)object + ebq.atm(this.aop.awb()) + ", ";
        object = (String)object + "'" + String.valueOf(timestamp) + "', ";
        object = (String)object + cdi2.getResourceType() + string4;
        object = (String)object + ebq.atm(cdi2.getResourceName()) + ", ";
        object = (String)object + SFPlayerMarketManager$OrderType.SALE.ordinal() + string4;
        object = (String)object + cdi2.fnm() + string4;
        object = (String)object + f + string4;
        object = (String)object + gah2.gjm + string4;
        object = (String)object + gah2.hil + string4;
        object = (String)object + ebq.atm(string) + ", ";
        object = (String)object + ebq.atm(string3) + ", ";
        object = (String)object + ebq.atm(string2) + ")";
        int n = this.bkp();
        this.ezc.put(n, gah2);
        this.aab((String)object, n);
    }

    private boolean cfl(String string) {
        if (string == null) {
            return false;
        }
        try {
            return new BigDecimal(string.trim()).signum() > 0;
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
    }

    private String cfm(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        if (string2.isEmpty()) {
            return null;
        }
        try {
            return new BigDecimal(string2).toPlainString();
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFPlayerMarketManager", "sanitizeNumericFilter() rejected non-numeric price filter: " + string2);
            return null;
        }
    }

    private String aad(String[] stringArray) {
        if (stringArray == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < stringArray.length; ++i) {
            String string = and.aee(stringArray[i]);
            stringBuilder.append(string);
            if (i >= stringArray.length - 1) continue;
            stringBuilder.append(",");
        }
        return stringBuilder.toString();
    }

    private void aaa(gau gau2) {
        Object object2;
        if (gau2.ili == null || gau2.hir <= 0) {
            nhv.aav(5, "SFPlayerMarketManager", "handleMarketSellRequest() ItemGUID or OrderID are invalid");
            return;
        }
        if (gau2.gjm <= 0) {
            nhv.aav(5, "SFPlayerMarketManager", "handleMarketSellRequest() rejected non-positive quantity: " + gau2.gjm);
            return;
        }
        gau2.ili = net.abd(this.aop.getGUID().getNodeID(), gau2.ili);
        cdi cdi2 = this.aop.axi().haj().ase(gau2.ili);
        if (cdi2 == null) {
            nhv.aav(5, "SFPlayerMarketManager", "handleMarketSellRequest() We don't seem to have this item " + String.valueOf(gau2.ili));
            return;
        }
        if (!SFResourceConstants.bun(cdi2.getResourceType())) {
            this.aop.aaa(SFResourceConstants.brt(cdi2.getResourceType()) + " is not a marketable item", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        if (cdi2.fnx() && cdi2.fqo().frv() != null && cdi2.fqo().frv().size() > 0) {
            this.aop.aaa("This container is not empty!", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        if (SFResourceConstants.buo(cdi2.getResourceType()) && cdi2.fnm() < SFResourceConstants.vir) {
            this.aop.aaa("Only crafted grade weapons and armor can be used to fill buy orders!", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        if (cdi2.wvw() && (double)cdi2.foh() < 1.0) {
            this.aop.aaa("Only items with 100% durability can be used to fill buy orders!", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        if (this.eys.adz(cdi2.getResourceType(), SFResourceConstants.umh)) {
            for (Object object2 : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
                if (!cdi2.acw(object2.AttributeType)) continue;
                this.aop.aaa("Items containing enchants cannot be used to fill buy orders!", SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
                return;
            }
        }
        if (cdi2.byd() < gau2.gjm) {
            return;
        }
        String string = SFDarkfallConfig.ajj(this.aop.axi().gdz().gaw());
        object2 = "CALL fillBuyOrder(" + gau2.hir + "," + gau2.gjm + "," + this.aop.getGUID().getObjectSpaceGUID() + ", '" + (String)string + "')";
        int n = this.bkp();
        this.ezd.put(n, gau2);
        mam mam2 = (mam)this.aop.getMessageDelegator().aaq(259, this.aop.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(n);
        mam2.blh((String)object2);
        this.aop.getMessageDelegator().aab(mam2);
    }

    private void aaa(gam gam2) {
        if (gam2.hir <= 0 || gam2.gjm <= 0) {
            nhv.aav(5, "SFPlayerMarketManager", "handleMarketPurchaseRequest() rejected non-positive OrderID/Quantity: order=" + gam2.hir + " qty=" + gam2.gjm);
            return;
        }
        String string = "SELECT * FROM market_orders WHERE ID=" + gam2.hir;
        int n = this.bkp();
        this.ezg.put(n, gam2);
        this.aab(string, n);
    }

    private void aaa(gan gan2) {
        if (!this.aop.awu()) {
            return;
        }
        if (this.aop.axi().hgr().aab(SFSessionConstants$SessionTypes.SESSION_MARKET) == null) {
            return;
        }
        this.bkl();
        this.bkm();
    }

    private void aaa(gav gav2) {
        if (!this.aop.awu()) {
            return;
        }
        if (this.aop.axi().hgr().aab(SFSessionConstants$SessionTypes.SESSION_MARKET) == null) {
            return;
        }
        this.bkl();
        this.bkm();
    }

    private boolean agt(SFGUID sFGUID) {
        ngg ngg2 = this.aop.axi().hag().fgb().fmj().asp(sFGUID);
        if (ngg2 != null) {
            if (this.aop.axi().hag().fgb().fmj().aaa(sFGUID, ngg2)) {
                return true;
            }
            nhv.aav(5, "SFPlayerMarketManager", "unlockItem() Item could not be unlocked");
        } else {
            nhv.aav(5, "SFPlayerMarketManager", "unlockItem() itemLock was null, item not locked.");
        }
        return false;
    }

    private void bkn() {
        String string = "SELECT Title, Type FROM market_categories";
        int n = this.bkp();
        nhz nhz2 = new nhz();
        nhz2.bszv = 3;
        nhz2.bszw = 2;
        this.bgv.put(n, new nhz(3, null));
        this.aab(string, n);
    }

    public void bko() {
        int n = this.bkp();
        String string = "SELECT EXISTS(SELECT * FROM market_transactions WHERE OwnerID = " + this.aop.getGUID().getObjectSpaceGUID() + " AND OwnerCompleted = false) as a";
        this.eyx = n;
        this.aab(string, n);
    }

    private int bkp() {
        return this.bgu++;
    }

    private void aab(String string, int n) {
        mam mam2 = (mam)this.aop.getMessageDelegator().aaq(259, this.aop.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(n);
        mam2.blh(string);
        this.aop.getMessageDelegator().aab(mam2);
    }
}

