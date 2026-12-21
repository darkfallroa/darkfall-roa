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

public class kmg
extends mh {
    private final int kAv = 54;
    private int kAw = 0;
    private Map kAx = kvs.cgz();
    private int bmH = 0;
    private final Map hYA = kvs.cgz();
    private int qD = 0;
    private boolean kAy = false;
    private SFGUID hoD = null;
    private List kAz = kvs.cgy();

    public kmg(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMN().eKK;
        SFGUID sFGUID2 = this.bMO().nu();
        if (sFGUID2 == null) {
            if (sFGUID == null || sFGUID.equals(bvd.cVR)) {
                this.d();
                this.Dt();
                return;
            }
            this.hoD = sFGUID;
        } else {
            this.hoD = sFGUID2;
        }
        axs axs2 = (axs)this.MessageDelegator.a(13929, this.getGUID(), this.hoD);
        axs2.SU = this.tK;
        axs2.SV = 20;
        axs2.bop = new int[]{SFClanPoliticsTypes.ALLIED.ordinal(), SFClanPoliticsTypes.ENEMY.ordinal()};
        axs2.jse = true;
        axs2.bu = this.qD;
        this.MessageDelegator.w(axs2);
        this.hYA.put(this.qD, this.hoD);
        ++this.qD;
        this.kAy = true;
    }

    private void a(hby hby2) {
        SFGUID sFGUID = (SFGUID)this.hYA.remove(hby2.bu);
        if (sFGUID == null) {
            dkh.c(5, "SFPlayerClanPoliticalMapHarvester", "handleClanPoliticsResponseMessage() There is no entry for this Tag :" + hby2.bu);
            assert (false);
            return;
        }
        SFGUID[] sFGUIDArray = hby2.boo;
        int[] nArray = hby2.bop;
        if (this.kAy) {
            this.kAy = false;
            this.a(sFGUIDArray, nArray, hby2.hRQ);
            return;
        }
        this.a(sFGUIDArray, nArray, sFGUID);
    }

    private void a(SFGUID[] sFGUIDArray, int[] nArray, int n2) {
        Object object;
        Object object2;
        int n3;
        if (sFGUIDArray == null || sFGUIDArray.length == 0 || nArray == null || nArray.length == 0 || nArray.length != sFGUIDArray.length) {
            this.d();
            this.Dt();
            return;
        }
        this.tP = sFGUIDArray.length;
        this.tQ = n2;
        this.kAw = nArray.length;
        ArrayList arrayList = kvs.cgy();
        adz adz2 = new adz(this, this.bmH);
        this.kAx.put(this.hoD, adz2);
        ++this.bmH;
        arrayList.add(this.hoD);
        for (n3 = 0; n3 < sFGUIDArray.length; ++n3) {
            object2 = new adz(this, this.bmH);
            this.kAx.put(sFGUIDArray[n3], object2);
            ++this.bmH;
            arrayList.add(sFGUIDArray[n3]);
            object = adz2.amp;
            if (nArray[n3] == SFClanPoliticsTypes.ENEMY.ordinal()) {
                object.put(sFGUIDArray[n3], new gms(nArray[n3], true));
                ((adz)object2).amq = false;
                continue;
            }
            object.put(sFGUIDArray[n3], new gms(nArray[n3], false));
        }
        for (n3 = 0; n3 < arrayList.size(); ++n3) {
            object2 = (SFGUID)arrayList.get(n3);
            if (((SFGUID)object2).equals(this.hoD)) continue;
            object = (adz)this.kAx.get(object2);
            ArrayList arrayList2 = kvs.cgy();
            arrayList2.addAll(arrayList);
            if (!((adz)object).amq) {
                arrayList2.remove(this.hoD);
            }
            arrayList2.remove(object2);
            axs axs2 = (axs)this.MessageDelegator.a(13929, this.getGUID(), (SFGUID)object2);
            axs2.bop = new int[]{SFClanPoliticsTypes.ALLIED.ordinal(), SFClanPoliticsTypes.ENEMY.ordinal()};
            axs2.jse = true;
            axs2.boo = arrayList2.toArray(new SFGUID[arrayList2.size()]);
            axs2.bu = this.qD;
            axs2.boq = false;
            this.MessageDelegator.w(axs2);
            this.hYA.put(this.qD, object2);
            ++this.qD;
        }
    }

    private void a(SFGUID[] sFGUIDArray, int[] nArray, SFGUID sFGUID) {
        if (!this.kAx.containsKey(sFGUID)) {
            dkh.c(5, "SFPlayerClanPoliticalMapHarvester", "handleClanPoliticsResponseMessage() There is no entry for this GUID :" + sFGUID);
            assert (false);
            return;
        }
        if (sFGUIDArray != null && nArray != null && nArray.length == sFGUIDArray.length) {
            int n2 = nArray.length;
            if (this.kAw + n2 <= 54) {
                adz adz2 = (adz)this.kAx.get(sFGUID);
                Map map2 = adz2.amp;
                if (map2 != null) {
                    for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
                        map2.put(sFGUIDArray[i2], new gms(nArray[i2], false));
                        ++this.kAw;
                    }
                }
            } else {
                this.kAx.remove(sFGUID);
                this.kAz.add(sFGUID);
                --this.tP;
            }
        }
        if (!this.hYA.isEmpty()) {
            return;
        }
        this.ccK();
        this.ccL();
    }

    private void ccK() {
        for (Map.Entry entry : this.kAx.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            adz adz2 = (adz)entry.getValue();
            Map map2 = adz2.amp;
            if (map2.isEmpty()) continue;
            for (SFGUID sFGUID2 : this.kAz) {
                if (!map2.containsKey(sFGUID2)) continue;
                map2.remove(sFGUID2);
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                gms gms2;
                SFGUID sFGUID3 = (SFGUID)entry2.getKey();
                gms gms3 = (gms)entry2.getValue();
                adz adz3 = (adz)this.kAx.get(sFGUID3);
                if (adz3 == null) {
                    assert (false);
                    continue;
                }
                Map map3 = adz3.amp;
                if (map3.isEmpty() || (gms2 = (gms)map3.get(sFGUID)) == null) continue;
                if (((Integer)gms3.fGI).intValue() != ((Integer)gms2.fGI).intValue()) {
                    assert (false);
                    continue;
                }
                gms3.fGJ = true;
                map3.remove(sFGUID);
            }
        }
    }

    private void ccL() {
        for (SFGUID sFGUID : this.kAx.keySet()) {
            aul aul2 = (aul)this.MessageDelegator.a(13825, this.getGUID(), sFGUID);
            aul2.mP(true);
            aul2.j(this.qD);
            this.MessageDelegator.w(aul2);
            this.hYA.put(this.qD, sFGUID);
            ++this.qD;
        }
    }

    private void a(iiy iiy2) {
        int n2 = iiy2.ac();
        SFGUID sFGUID = (SFGUID)this.hYA.remove(n2);
        if (sFGUID == null) {
            dkh.c(5, "SFPlayerClanPoliticalMapHarvester", "handleClanInfoResponseMessage() There is no entry for this Tag :" + n2);
            assert (false);
            return;
        }
        adz adz2 = (adz)this.kAx.get(sFGUID);
        if (adz2 == null) {
            dkh.c(5, "SFPlayerClanPoliticalMapHarvester", "handleClanInfoResponseMessage() There is no entry for this ClanGUID :" + sFGUID);
            assert (false);
            return;
        }
        adz2.Name = iiy2.oP();
        adz2.amn = iiy2.bEY();
        adz2.amo = iiy2.bEZ();
        if (this.hYA.isEmpty()) {
            this.d();
            this.Dt();
        }
    }

    @Override
    protected void d() {
        this.Dv().bi(this.Dw());
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Clans", false);
        Element element2 = this.Dv().b("Relations", false);
        if (!this.kAx.isEmpty()) {
            for (Map.Entry entry : this.kAx.entrySet()) {
                Object object;
                SFGUID sFGUID = (SFGUID)entry.getKey();
                adz adz2 = (adz)entry.getValue();
                String string = adz2.Name;
                int n2 = adz2.dG;
                Element element3 = this.Dv().b("Clan", false);
                Element element4 = this.Dv().b(string, "ClanName", false);
                Element element5 = this.Dv().b(sFGUID, false);
                Element element6 = this.Dv().b(String.valueOf(n2), "Index", false);
                element3.appendChild(element4);
                element3.appendChild(element5);
                element3.appendChild(element6);
                if (sFGUID.equals(this.hoD)) {
                    object = this.Dv().b(String.valueOf(1), "Center", false);
                    element3.appendChild((Node)object);
                }
                if (sFGUID.equals(this.bMN().eKK)) {
                    object = this.Dv().b(String.valueOf(1), "MyClan", false);
                    element3.appendChild((Node)object);
                }
                element.appendChild(element3);
                object = adz2.amp;
                if (object.isEmpty()) continue;
                for (Map.Entry entry2 : object.entrySet()) {
                    SFGUID sFGUID2 = (SFGUID)entry2.getKey();
                    int n3 = (Integer)((gms)entry2.getValue()).fGI;
                    boolean bl2 = (Boolean)((gms)entry2.getValue()).fGJ;
                    adz adz3 = (adz)this.kAx.get(sFGUID2);
                    if (adz3 == null) {
                        dkh.c(5, "SFPlayerClanPoliticalMapHarvester", "createXMLStructure() There is no entry for this ClanGUID :" + adz3);
                        assert (false);
                        continue;
                    }
                    int n4 = adz3.dG;
                    Element element7 = this.Dv().b(String.valueOf(n3), "Relation", false);
                    element7.setAttribute("p1", String.valueOf(n2));
                    element7.setAttribute("p2", String.valueOf(n4));
                    if (bl2) {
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
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.h((lpv)sFMessageBase);
                break;
            }
            case 13930: {
                this.a((hby)sFMessageBase);
                break;
            }
            case 13826: {
                this.a((iiy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void h(lpv lpv2) {
        int n2 = lpv2.lqP;
        int n3 = lpv2.lqO;
        SFGUID sFGUID = (SFGUID)this.hYA.remove(n2);
        if (sFGUID == null) {
            dkh.c(5, "SFPlayerClanPoliticalMapHarvester", "handleSystemMessageError() There is no entry for this Tag :" + n2);
            assert (false);
            return;
        }
        if (n3 == 13929) {
            if (this.kAy) {
                this.kAy = false;
                this.tP = 0;
                this.tK = 0;
                this.tQ = 0;
                this.d();
                this.Dt();
                return;
            }
            SFGUID sFGUID2 = lpv2.lqR;
            this.kAx.remove(sFGUID2);
            this.kAz.add(sFGUID2);
            if (this.hYA.isEmpty()) {
                this.ccK();
                this.ccL();
            }
            return;
        }
        if (n3 == 13825) {
            SFGUID sFGUID3 = lpv2.lqR;
            this.kAx.remove(sFGUID3);
            for (adz adz2 : this.kAx.values()) {
                adz2.amp.remove(sFGUID3);
            }
            if (this.hYA.isEmpty()) {
                this.d();
                this.Dt();
            }
        }
    }

    private void a(dky dky2) {
        Object object = dky2.euf;
        if (object instanceof axs) {
            axs axs2 = (axs)object;
            int n2 = axs2.bu;
            SFGUID sFGUID = (SFGUID)this.hYA.remove(n2);
            if (sFGUID == null) {
                dkh.c(5, "SFPlayerClanPoliticalMapHarvester", "handleMiddlewareDeliveryErrorMessage() SFClanPoliticsRelationsRequestMessage There is no entry for this Tag :" + n2);
                assert (false);
                return;
            }
            if (this.kAy) {
                this.kAy = false;
                this.tP = 0;
                this.tK = 0;
                this.tQ = 0;
                this.d();
                this.Dt();
                return;
            }
            SFGUID sFGUID2 = axs2.alC();
            this.kAx.remove(sFGUID2);
            this.kAz.add(sFGUID2);
            if (this.hYA.isEmpty()) {
                this.ccK();
                this.ccL();
            }
            return;
        }
        if (object instanceof aul) {
            aul aul2 = (aul)object;
            int n3 = aul2.bu;
            SFGUID sFGUID = (SFGUID)this.hYA.remove(n3);
            if (sFGUID == null) {
                dkh.c(5, "SFPlayerClanPoliticalMapHarvester", "handleMiddlewareDeliveryErrorMessage() SFClanInfoRequestMessage There is no entry for this Tag :" + n3);
                assert (false);
                return;
            }
            SFGUID sFGUID3 = aul2.alC();
            this.kAx.remove(sFGUID3);
            for (adz adz2 : this.kAx.values()) {
                adz2.amp.remove(sFGUID3);
            }
            if (this.hYA.isEmpty()) {
                this.d();
                this.Dt();
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
                this.a((dky)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.kAx.clear();
        this.hYA.clear();
        this.kAz.clear();
        this.kAx = null;
        this.kAz = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

