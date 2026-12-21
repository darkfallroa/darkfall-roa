// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class efc
extends ecb {
    private final int abxx = 54;
    private int abxy = 0;
    private Map mui = ner.rzk();
    private int abxz = 0;
    private final Map abya = ner.rzk();
    private int dpu = 0;
    private boolean abyb = false;
    private SFGUID abxr = null;
    private List abyc = ner.rzj();

    public efc(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.klx().abny;
        SFGUID sFGUID2 = this.kly().auz();
        if (sFGUID2 == null) {
            if (sFGUID == null || sFGUID.equals(net.boys)) {
                this.kls();
                this.kjz();
                return;
            }
            this.abxr = sFGUID;
        } else {
            this.abxr = sFGUID2;
        }
        fce fce2 = (fce)this.MessageDelegator.aap(13929, this.getGUID(), this.abxr);
        fce2.afxe = this.lfq;
        fce2.afxf = 20;
        fce2.agqs = new int[]{SFClanPoliticsTypes.ALLIED.ordinal(), SFClanPoliticsTypes.ENEMY.ordinal()};
        fce2.acom = true;
        fce2.nhn = this.dpu;
        this.MessageDelegator.abd(fce2);
        this.abya.put(this.dpu, this.abxr);
        ++this.dpu;
        this.abyb = true;
    }

    private void aaa(fcf fcf2) {
        SFGUID sFGUID = (SFGUID)this.abya.remove(fcf2.nhn);
        if (sFGUID == null) {
            nhv.aav(5, "SFPlayerClanPoliticalMapHarvester", "handleClanPoliticsResponseMessage() There is no entry for this Tag :" + fcf2.nhn);
            assert (false);
            return;
        }
        SFGUID[] sFGUIDArray = fcf2.aghw;
        int[] nArray = fcf2.agqs;
        if (this.abyb) {
            this.abyb = false;
            this.aaa(sFGUIDArray, nArray, fcf2.agqv);
            return;
        }
        this.aaa(sFGUIDArray, nArray, sFGUID);
    }

    private void aaa(SFGUID[] sFGUIDArray, int[] nArray, int n) {
        Object object;
        Object object2;
        int n2;
        if (sFGUIDArray == null || sFGUIDArray.length == 0 || nArray == null || nArray.length == 0 || nArray.length != sFGUIDArray.length) {
            this.kls();
            this.kjz();
            return;
        }
        this.lfu = sFGUIDArray.length;
        this.lfv = n;
        this.abxy = nArray.length;
        ArrayList arrayList = ner.rzj();
        efd efd2 = new efd(this, this.abxz);
        this.mui.put(this.abxr, efd2);
        ++this.abxz;
        arrayList.add(this.abxr);
        for (n2 = 0; n2 < sFGUIDArray.length; ++n2) {
            object2 = new efd(this, this.abxz);
            this.mui.put(sFGUIDArray[n2], object2);
            ++this.abxz;
            arrayList.add(sFGUIDArray[n2]);
            object = efd2.abye;
            if (nArray[n2] == SFClanPoliticsTypes.ENEMY.ordinal()) {
                object.put(sFGUIDArray[n2], new nhz(nArray[n2], true));
                ((efd)object2).abyf = false;
                continue;
            }
            object.put(sFGUIDArray[n2], new nhz(nArray[n2], false));
        }
        for (n2 = 0; n2 < arrayList.size(); ++n2) {
            object2 = (SFGUID)arrayList.get(n2);
            if (((SFGUID)object2).equals(this.abxr)) continue;
            object = (efd)this.mui.get(object2);
            ArrayList arrayList2 = ner.rzj();
            arrayList2.addAll(arrayList);
            if (!((efd)object).abyf) {
                arrayList2.remove(this.abxr);
            }
            arrayList2.remove(object2);
            fce fce2 = (fce)this.MessageDelegator.aap(13929, this.getGUID(), (SFGUID)object2);
            fce2.agqs = new int[]{SFClanPoliticsTypes.ALLIED.ordinal(), SFClanPoliticsTypes.ENEMY.ordinal()};
            fce2.acom = true;
            fce2.aghw = arrayList2.toArray(new SFGUID[arrayList2.size()]);
            fce2.nhn = this.dpu;
            fce2.agqt = false;
            this.MessageDelegator.abd(fce2);
            this.abya.put(this.dpu, object2);
            ++this.dpu;
        }
    }

    private void aaa(SFGUID[] sFGUIDArray, int[] nArray, SFGUID sFGUID) {
        if (!this.mui.containsKey(sFGUID)) {
            nhv.aav(5, "SFPlayerClanPoliticalMapHarvester", "handleClanPoliticsResponseMessage() There is no entry for this GUID :" + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        if (sFGUIDArray != null && nArray != null && nArray.length == sFGUIDArray.length) {
            int n = nArray.length;
            if (this.abxy + n <= 54) {
                efd efd2 = (efd)this.mui.get(sFGUID);
                Map map2 = efd2.abye;
                if (map2 != null) {
                    for (int i = 0; i < sFGUIDArray.length; ++i) {
                        map2.put(sFGUIDArray[i], new nhz(nArray[i], false));
                        ++this.abxy;
                    }
                }
            } else {
                this.mui.remove(sFGUID);
                this.abyc.add(sFGUID);
                --this.lfu;
            }
        }
        if (!this.abya.isEmpty()) {
            return;
        }
        this.knk();
        this.knl();
    }

    private void knk() {
        for (Map.Entry entry : this.mui.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            efd efd2 = (efd)entry.getValue();
            Map map2 = efd2.abye;
            if (map2.isEmpty()) continue;
            for (SFGUID sFGUID2 : this.abyc) {
                if (!map2.containsKey(sFGUID2)) continue;
                map2.remove(sFGUID2);
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                nhz nhz2;
                SFGUID sFGUID3 = (SFGUID)entry2.getKey();
                nhz nhz3 = (nhz)entry2.getValue();
                efd efd3 = (efd)this.mui.get(sFGUID3);
                if (efd3 == null) {
                    assert (false);
                    continue;
                }
                Map map3 = efd3.abye;
                if (map3.isEmpty() || (nhz2 = (nhz)map3.get(sFGUID)) == null) continue;
                if (((Integer)nhz3.bszv).intValue() != ((Integer)nhz2.bszv).intValue()) {
                    assert (false);
                    continue;
                }
                nhz3.bszw = true;
                map3.remove(sFGUID);
            }
        }
    }

    private void knl() {
        for (SFGUID sFGUID : this.mui.keySet()) {
            fag fag2 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), sFGUID);
            fag2.avf(true);
            fag2.blt(this.dpu);
            this.MessageDelegator.abd(fag2);
            this.abya.put(this.dpu, sFGUID);
            ++this.dpu;
        }
    }

    private void aab(fah fah2) {
        int n = fah2.hqo();
        SFGUID sFGUID = (SFGUID)this.abya.remove(n);
        if (sFGUID == null) {
            nhv.aav(5, "SFPlayerClanPoliticalMapHarvester", "handleClanInfoResponseMessage() There is no entry for this Tag :" + n);
            assert (false);
            return;
        }
        efd efd2 = (efd)this.mui.get(sFGUID);
        if (efd2 == null) {
            nhv.aav(5, "SFPlayerClanPoliticalMapHarvester", "handleClanInfoResponseMessage() There is no entry for this ClanGUID :" + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        efd2.Name = fah2.awc();
        efd2.rip = fah2.kus();
        efd2.rir = fah2.kut();
        if (this.abya.isEmpty()) {
            this.kls();
            this.kjz();
        }
    }

    @Override
    protected void kls() {
        this.kka().aub(this.kkb());
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Clans", false);
        Element element2 = this.kka().aal("Relations", false);
        if (!this.mui.isEmpty()) {
            for (Map.Entry entry : this.mui.entrySet()) {
                Object object;
                SFGUID sFGUID = (SFGUID)entry.getKey();
                efd efd2 = (efd)entry.getValue();
                String string = efd2.Name;
                int n = efd2.edw;
                Element element3 = this.kka().aal("Clan", false);
                Element element4 = this.kka().aac(string, "ClanName", false);
                Element element5 = this.kka().abj(sFGUID, false);
                Element element6 = this.kka().aac(String.valueOf(n), "Index", false);
                element3.appendChild(element4);
                element3.appendChild(element5);
                element3.appendChild(element6);
                if (sFGUID.equals(this.abxr)) {
                    object = this.kka().aac(String.valueOf(1), "Center", false);
                    element3.appendChild((Node)object);
                }
                if (sFGUID.equals(this.klx().abny)) {
                    object = this.kka().aac(String.valueOf(1), "MyClan", false);
                    element3.appendChild((Node)object);
                }
                element.appendChild(element3);
                object = efd2.abye;
                if (object.isEmpty()) continue;
                for (Map.Entry entry2 : object.entrySet()) {
                    SFGUID sFGUID2 = (SFGUID)entry2.getKey();
                    int n2 = (Integer)((nhz)entry2.getValue()).bszv;
                    boolean bl = (Boolean)((nhz)entry2.getValue()).bszw;
                    efd efd3 = (efd)this.mui.get(sFGUID2);
                    if (efd3 == null) {
                        nhv.aav(5, "SFPlayerClanPoliticalMapHarvester", "createXMLStructure() There is no entry for this ClanGUID :" + String.valueOf(efd3));
                        assert (false);
                        continue;
                    }
                    int n3 = efd3.edw;
                    Element element7 = this.kka().aac(String.valueOf(n2), "Relation", false);
                    element7.setAttribute("p1", String.valueOf(n));
                    element7.setAttribute("p2", String.valueOf(n3));
                    if (bl) {
                        element7.setAttribute("Both", String.valueOf(true));
                    }
                    element2.appendChild(element7);
                }
            }
        }
        node.appendChild(element);
        node.appendChild(element2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.aal((gxy)sFMessageBase);
                break;
            }
            case 13930: {
                this.aaa((fcf)sFMessageBase);
                break;
            }
            case 13826: {
                this.aab((fah)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aal(gxy gxy2) {
        int n = gxy2.akcj;
        int n2 = gxy2.akci;
        SFGUID sFGUID = (SFGUID)this.abya.remove(n);
        if (sFGUID == null) {
            nhv.aav(5, "SFPlayerClanPoliticalMapHarvester", "handleSystemMessageError() There is no entry for this Tag :" + n);
            assert (false);
            return;
        }
        if (n2 == 13929) {
            if (this.abyb) {
                this.abyb = false;
                this.lfu = 0;
                this.lfq = 0;
                this.lfv = 0;
                this.kls();
                this.kjz();
                return;
            }
            SFGUID sFGUID2 = gxy2.akcl;
            this.mui.remove(sFGUID2);
            this.abyc.add(sFGUID2);
            if (this.abya.isEmpty()) {
                this.knk();
                this.knl();
            }
            return;
        }
        if (n2 == 13825) {
            SFGUID sFGUID3 = gxy2.akcl;
            this.mui.remove(sFGUID3);
            for (efd efd2 : this.mui.values()) {
                efd2.abye.remove(sFGUID3);
            }
            if (this.abya.isEmpty()) {
                this.kls();
                this.kjz();
            }
        }
    }

    private void aab(lzy lzy2) {
        Object object = lzy2.bium;
        if (object instanceof fce) {
            fce fce2 = (fce)object;
            int n = fce2.nhn;
            SFGUID sFGUID = (SFGUID)this.abya.remove(n);
            if (sFGUID == null) {
                nhv.aav(5, "SFPlayerClanPoliticalMapHarvester", "handleMiddlewareDeliveryErrorMessage() SFClanPoliticsRelationsRequestMessage There is no entry for this Tag :" + n);
                assert (false);
                return;
            }
            if (this.abyb) {
                this.abyb = false;
                this.lfu = 0;
                this.lfq = 0;
                this.lfv = 0;
                this.kls();
                this.kjz();
                return;
            }
            SFGUID sFGUID2 = fce2.ess();
            this.mui.remove(sFGUID2);
            this.abyc.add(sFGUID2);
            if (this.abya.isEmpty()) {
                this.knk();
                this.knl();
            }
            return;
        }
        if (object instanceof fag) {
            fag fag2 = (fag)object;
            int n = fag2.nhn;
            SFGUID sFGUID = (SFGUID)this.abya.remove(n);
            if (sFGUID == null) {
                nhv.aav(5, "SFPlayerClanPoliticalMapHarvester", "handleMiddlewareDeliveryErrorMessage() SFClanInfoRequestMessage There is no entry for this Tag :" + n);
                assert (false);
                return;
            }
            SFGUID sFGUID3 = fag2.ess();
            this.mui.remove(sFGUID3);
            for (efd efd2 : this.mui.values()) {
                efd2.abye.remove(sFGUID3);
            }
            if (this.abya.isEmpty()) {
                this.kls();
                this.kjz();
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 270: {
                this.aab((lzy)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.mui.clear();
        this.abya.clear();
        this.abyc.clear();
        this.mui = null;
        this.abyc = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

