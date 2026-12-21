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

public class efb
extends ecb {
    private SFGUID abxr = null;
    private ewm abxs = null;
    private Map abxt = ner.rzk();
    private Map abxu = ner.rzk();
    private boolean abxv = false;
    private Map aauk = ner.rzk();
    private int dpu = 0;

    public efb(ecf ecf2) {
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
        ewl ewl2 = (ewl)this.MessageDelegator.aap(18702, this.getGUID(), this.abxr);
        ewl2.agha = true;
        ewl2.acom = true;
        ewl2.nhn = this.dpu;
        this.MessageDelegator.abd(ewl2);
        this.abxv = true;
        this.aauk.put(this.dpu, this.abxr);
        ++this.dpu;
    }

    private void aac(ewm ewm2) {
        Object object;
        Object object2;
        SFGUID sFGUID = (SFGUID)this.aauk.remove(ewm2.nhn);
        if (sFGUID == null) {
            nhv.aav(5, "SFPlayerClanPoliticalMapCitiesRelationsHarvester", "handleCityInfoResponseMessage() There is no entry for this Tag :" + ewm2.nhn);
            assert (false);
            return;
        }
        SFGUID[] sFGUIDArray = ewm2.aghe;
        if (this.abxv) {
            this.abxv = false;
            if (sFGUIDArray == null || sFGUIDArray.length == 0) {
                this.kls();
                this.kjz();
                return;
            }
            this.abxs = ewm2;
            fce fce2 = (fce)this.MessageDelegator.aap(13929, this.getGUID(), this.abxr);
            fce2.agqs = new int[]{SFClanPoliticsTypes.ALLIED.ordinal(), SFClanPoliticsTypes.ENEMY.ordinal()};
            fce2.acom = true;
            fce2.nhn = this.dpu;
            fce2.agqt = true;
            this.MessageDelegator.abd(fce2);
            this.aauk.put(this.dpu, this.abxr);
            ++this.dpu;
            return;
        }
        List list = (List)this.abxt.get(sFGUID);
        if (list != null) {
            object2 = ewm2.aghe;
            if (object2 != null) {
                for (SFGUID sFGUID2 : object2) {
                    list.add(sFGUID2);
                }
            }
        } else {
            object2 = (List)this.abxu.get(sFGUID);
            if (object2 != null && (object = ewm2.aghe) != null) {
                for (SFGUID sFGUID3 : object) {
                    object2.add(sFGUID3);
                }
            }
        }
        if (this.aauk.isEmpty()) {
            object2 = this.abxt.entrySet().iterator();
            while (object2.hasNext()) {
                object = (Map.Entry)object2.next();
                if (!((List)object.getValue()).isEmpty()) continue;
                object2.remove();
            }
            object2 = this.abxu.entrySet().iterator();
            while (object2.hasNext()) {
                object = (Map.Entry)object2.next();
                if (!((List)object.getValue()).isEmpty()) continue;
                object2.remove();
            }
            this.kls();
            this.kjz();
        }
    }

    private void aaa(fcf fcf2) {
        SFGUID sFGUID = (SFGUID)this.aauk.remove(fcf2.nhn);
        if (sFGUID == null) {
            nhv.aav(5, "SFPlayerClanPoliticalMapCitiesRelationsHarvester", "handleClanPoliticsResponseMessage() There is no entry for this Tag :" + fcf2.nhn);
            assert (false);
            return;
        }
        SFGUID[] sFGUIDArray = fcf2.aghw;
        int[] nArray = fcf2.agqs;
        if (sFGUIDArray == null || sFGUIDArray.length == 0 || nArray == null || nArray.length == 0 || nArray.length != sFGUIDArray.length) {
            this.kls();
            this.kjz();
            return;
        }
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            SFGUID sFGUID2 = sFGUIDArray[i];
            int n = nArray[i];
            ewl ewl2 = (ewl)this.MessageDelegator.aap(18702, this.getGUID(), sFGUID2);
            ewl2.agha = true;
            ewl2.acom = true;
            ewl2.nhn = this.dpu;
            this.MessageDelegator.abd(ewl2);
            ArrayList arrayList = ner.rzj();
            if (n == SFClanPoliticsTypes.ALLIED.ordinal()) {
                this.abxt.put(sFGUID2, arrayList);
            } else {
                this.abxu.put(sFGUID2, arrayList);
            }
            this.aauk.put(this.dpu, sFGUID2);
            ++this.dpu;
        }
    }

    @Override
    protected void kls() {
        this.kka().aub(this.kkb());
        Node node = this.kka().klo();
        Element element = this.kka().aal("Clans", false);
        node.appendChild(element);
        if (this.abxs != null) {
            Element element2;
            for (SFGUID sFGUID : this.abxt.keySet()) {
                element2 = this.kka().aal("Clan", false);
                element2.appendChild(this.kka().abj(sFGUID, false));
                element2.appendChild(this.kka().aac(String.valueOf(SFClanPoliticsTypes.ALLIED.ordinal()), "Type", false));
                element.appendChild(element2);
            }
            for (SFGUID sFGUID : this.abxu.keySet()) {
                element2 = this.kka().aal("Clan", false);
                element2.appendChild(this.kka().abj(sFGUID, false));
                element2.appendChild(this.kka().aac(String.valueOf(SFClanPoliticsTypes.ENEMY.ordinal()), "Type", false));
                element.appendChild(element2);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.aal((gxy)sFMessageBase);
                break;
            }
            case 18703: {
                this.aac((ewm)sFMessageBase);
                break;
            }
            case 13930: {
                this.aaa((fcf)sFMessageBase);
            }
        }
    }

    private void aal(gxy gxy2) {
        int n = gxy2.akcj;
        int n2 = gxy2.akci;
        SFGUID sFGUID = (SFGUID)this.aauk.remove(n);
        if (sFGUID == null) {
            nhv.aav(5, "SFPlayerClanPoliticalMapCitiesRelationsHarvester", "handleSystemMessageError() There is no entry for this Tag :" + n);
            assert (false);
            return;
        }
        if (n2 == 18702) {
            if (this.abxv) {
                this.abxv = false;
                this.kls();
                this.kjz();
                return;
            }
            if (this.aauk.isEmpty()) {
                this.kls();
                this.kjz();
            }
        }
        if (n2 == 13929) {
            this.abxs = null;
            this.kls();
            this.kjz();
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

    private void aab(lzy lzy2) {
        Object object = lzy2.bium;
        if (object instanceof ewl) {
            ewl ewl2 = (ewl)object;
            int n = ewl2.nhn;
            SFGUID sFGUID = (SFGUID)this.aauk.remove(n);
            if (sFGUID == null) {
                nhv.aav(5, "SFPlayerClanPoliticalMapCitiesRelationsHarvester", "handleMiddlewareDeliveryErrorMessage() SFClanInfoRequestMessage There is no entry for this Tag :" + n);
                assert (false);
                return;
            }
            if (this.abxv) {
                this.abxv = false;
                this.kls();
                this.kjz();
                return;
            }
            if (this.aauk.isEmpty()) {
                this.kls();
                this.kjz();
            }
        }
        if (object instanceof fce) {
            this.abxs = null;
            this.kls();
            this.kjz();
        }
    }

    @Override
    protected void kiy() {
        this.abxr = null;
        this.abxs = null;
        this.abxt.clear();
        this.abxt = null;
        this.abxu.clear();
        this.abxu = null;
        this.aauk.clear();
        this.aauk = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

