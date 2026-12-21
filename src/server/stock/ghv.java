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

public class ghv
extends mh {
    private SFGUID hoD = null;
    private hms hoE = null;
    private Map hoF = kvs.cgz();
    private Map hoG = kvs.cgz();
    private boolean hoH = false;
    private Map hoI = kvs.cgz();
    private int qD = 0;

    public ghv(dzx dzx2) {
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
        gqv gqv2 = (gqv)this.MessageDelegator.a(18702, this.getGUID(), this.hoD);
        gqv2.hBr = true;
        gqv2.jse = true;
        gqv2.bu = this.qD;
        this.MessageDelegator.w(gqv2);
        this.hoH = true;
        this.hoI.put(this.qD, this.hoD);
        ++this.qD;
    }

    private void b(hms hms2) {
        Object object;
        Object object2;
        SFGUID sFGUID = (SFGUID)this.hoI.remove(hms2.bu);
        if (sFGUID == null) {
            dkh.c(5, "SFPlayerClanPoliticalMapCitiesRelationsHarvester", "handleCityInfoResponseMessage() There is no entry for this Tag :" + hms2.bu);
            assert (false);
            return;
        }
        SFGUID[] sFGUIDArray = hms2.fGE;
        if (this.hoH) {
            this.hoH = false;
            if (sFGUIDArray == null || sFGUIDArray.length == 0) {
                this.d();
                this.Dt();
                return;
            }
            this.hoE = hms2;
            axs axs2 = (axs)this.MessageDelegator.a(13929, this.getGUID(), this.hoD);
            axs2.bop = new int[]{SFClanPoliticsTypes.ALLIED.ordinal(), SFClanPoliticsTypes.ENEMY.ordinal()};
            axs2.jse = true;
            axs2.bu = this.qD;
            axs2.boq = true;
            this.MessageDelegator.w(axs2);
            this.hoI.put(this.qD, this.hoD);
            ++this.qD;
            return;
        }
        List list = (List)this.hoF.get(sFGUID);
        if (list != null) {
            object2 = hms2.fGE;
            if (object2 != null) {
                for (SFGUID sFGUID2 : object2) {
                    list.add(sFGUID2);
                }
            }
        } else {
            object2 = (List)this.hoG.get(sFGUID);
            if (object2 != null && (object = hms2.fGE) != null) {
                for (SFGUID sFGUID3 : object) {
                    object2.add(sFGUID3);
                }
            }
        }
        if (this.hoI.isEmpty()) {
            object2 = this.hoF.entrySet().iterator();
            while (object2.hasNext()) {
                object = (Map.Entry)object2.next();
                if (!((List)object.getValue()).isEmpty()) continue;
                object2.remove();
            }
            object2 = this.hoG.entrySet().iterator();
            while (object2.hasNext()) {
                object = (Map.Entry)object2.next();
                if (!((List)object.getValue()).isEmpty()) continue;
                object2.remove();
            }
            this.d();
            this.Dt();
        }
    }

    private void a(hby hby2) {
        SFGUID sFGUID = (SFGUID)this.hoI.remove(hby2.bu);
        if (sFGUID == null) {
            dkh.c(5, "SFPlayerClanPoliticalMapCitiesRelationsHarvester", "handleClanPoliticsResponseMessage() There is no entry for this Tag :" + hby2.bu);
            assert (false);
            return;
        }
        SFGUID[] sFGUIDArray = hby2.boo;
        int[] nArray = hby2.bop;
        if (sFGUIDArray == null || sFGUIDArray.length == 0 || nArray == null || nArray.length == 0 || nArray.length != sFGUIDArray.length) {
            this.d();
            this.Dt();
            return;
        }
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            SFGUID sFGUID2 = sFGUIDArray[i2];
            int n2 = nArray[i2];
            gqv gqv2 = (gqv)this.MessageDelegator.a(18702, this.getGUID(), sFGUID2);
            gqv2.hBr = true;
            gqv2.jse = true;
            gqv2.bu = this.qD;
            this.MessageDelegator.w(gqv2);
            ArrayList arrayList = kvs.cgy();
            if (n2 == SFClanPoliticsTypes.ALLIED.ordinal()) {
                this.hoF.put(sFGUID2, arrayList);
            } else {
                this.hoG.put(sFGUID2, arrayList);
            }
            this.hoI.put(this.qD, sFGUID2);
            ++this.qD;
        }
    }

    @Override
    protected void d() {
        this.Dv().bi(this.Dw());
        Node node = this.Dv().oT();
        Element element = this.Dv().b("Clans", false);
        node.appendChild(element);
        if (this.hoE != null) {
            Element element2;
            for (SFGUID sFGUID : this.hoF.keySet()) {
                element2 = this.Dv().b("Clan", false);
                element2.appendChild(this.Dv().b(sFGUID, false));
                element2.appendChild(this.Dv().b(String.valueOf(SFClanPoliticsTypes.ALLIED.ordinal()), "Type", false));
                element.appendChild(element2);
            }
            for (SFGUID sFGUID : this.hoG.keySet()) {
                element2 = this.Dv().b("Clan", false);
                element2.appendChild(this.Dv().b(sFGUID, false));
                element2.appendChild(this.Dv().b(String.valueOf(SFClanPoliticsTypes.ENEMY.ordinal()), "Type", false));
                element.appendChild(element2);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.h((lpv)sFMessageBase);
                break;
            }
            case 18703: {
                this.b((hms)sFMessageBase);
                break;
            }
            case 13930: {
                this.a((hby)sFMessageBase);
            }
        }
    }

    private void h(lpv lpv2) {
        int n2 = lpv2.lqP;
        int n3 = lpv2.lqO;
        SFGUID sFGUID = (SFGUID)this.hoI.remove(n2);
        if (sFGUID == null) {
            dkh.c(5, "SFPlayerClanPoliticalMapCitiesRelationsHarvester", "handleSystemMessageError() There is no entry for this Tag :" + n2);
            assert (false);
            return;
        }
        if (n3 == 18702) {
            if (this.hoH) {
                this.hoH = false;
                this.d();
                this.Dt();
                return;
            }
            if (this.hoI.isEmpty()) {
                this.d();
                this.Dt();
            }
        }
        if (n3 == 13929) {
            this.hoE = null;
            this.d();
            this.Dt();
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

    private void a(dky dky2) {
        Object object = dky2.euf;
        if (object instanceof gqv) {
            gqv gqv2 = (gqv)object;
            int n2 = gqv2.bu;
            SFGUID sFGUID = (SFGUID)this.hoI.remove(n2);
            if (sFGUID == null) {
                dkh.c(5, "SFPlayerClanPoliticalMapCitiesRelationsHarvester", "handleMiddlewareDeliveryErrorMessage() SFClanInfoRequestMessage There is no entry for this Tag :" + n2);
                assert (false);
                return;
            }
            if (this.hoH) {
                this.hoH = false;
                this.d();
                this.Dt();
                return;
            }
            if (this.hoI.isEmpty()) {
                this.d();
                this.Dt();
            }
        }
        if (object instanceof axs) {
            this.hoE = null;
            this.d();
            this.Dt();
        }
    }

    @Override
    protected void e() {
        this.hoD = null;
        this.hoE = null;
        this.hoF.clear();
        this.hoF = null;
        this.hoG.clear();
        this.hoG = null;
        this.hoI.clear();
        this.hoI = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

