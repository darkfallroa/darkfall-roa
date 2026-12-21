// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class ccs
extends esw {
    private static final boolean bX = true;
    private Map dyo = kvs.cgz();
    private Map dyp = kvs.cgz();
    private Map dyq = kvs.cgz();
    private Map dyr = kvs.cgz();
    private Map dys = kvs.cgz();
    private Map dyt = kvs.cgz();
    private Map dyu = kvs.cgz();
    private Map dyv = kvs.cgz();
    private Map dyw = kvs.cgz();
    private Map dyx = kvs.cgz();
    private Set dyy = kvs.cgA();
    private Set dyz = kvs.cgA();
    private Set dyA = kvs.cgA();
    private Set dyB = kvs.cgA();
    private Set dyC = kvs.cgA();
    private Set dyD = kvs.cgA();
    private Set dyE = kvs.cgA();
    private Set dyF = kvs.cgA();
    private Set dyG = kvs.cgA();
    private Set dyH = kvs.cgA();
    private Set dyI = kvs.cgA();
    private int lHO = 0;
    private Map lHP = kvs.cgz();
    private Map dyJ = kvs.cgJ();
    int dyK = 1;

    public boolean ea(SFGUID sFGUID) {
        return this.dyo.containsKey(sFGUID);
    }

    public boolean eb(SFGUID sFGUID) {
        return this.dyp.containsKey(sFGUID);
    }

    public boolean ec(SFGUID sFGUID) {
        return this.dyq.containsKey(sFGUID);
    }

    public boolean ed(SFGUID sFGUID) {
        return this.dyr.containsKey(sFGUID);
    }

    public boolean eY(String string) {
        return this.dys.containsKey(string.toLowerCase());
    }

    private ffj ee(SFGUID sFGUID) {
        return (ffj)this.dyo.get(sFGUID);
    }

    private ffj ef(SFGUID sFGUID) {
        return (ffj)this.dyp.get(sFGUID);
    }

    private ffj eg(SFGUID sFGUID) {
        return (ffj)this.dyq.get(sFGUID);
    }

    private ffj eh(SFGUID sFGUID) {
        return (ffj)this.dyr.get(sFGUID);
    }

    private ffj eZ(String string) {
        return (ffj)this.dys.get(string.toLowerCase());
    }

    int ei(SFGUID sFGUID) {
        int n2 = this.dyK++;
        this.dyJ.put(n2, sFGUID);
        return n2;
    }

    SFGUID kQ(int n2) {
        return (SFGUID)this.dyJ.remove(n2);
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, String string, int n2, int n3, int n4) {
        hbe[] hbeArray;
        if (sFGUID == null) {
            return;
        }
        if (string == null) {
            return;
        }
        if (sFGUID2 == null) {
            return;
        }
        SFGUID sFGUID3 = bvd.f(bvd.cUM, sFGUID.getNodeID(), sFGUID2.getObjectSpaceGUID());
        SFGUID sFGUID4 = bvd.T(sFGUID2.getNodeID(), sFGUID2.getObjectSpaceGUID());
        if (this.ea(sFGUID3)) {
            return;
        }
        if (this.eb(sFGUID)) {
            return;
        }
        if (this.ec(sFGUID2)) {
            return;
        }
        if (this.ed(sFGUID4)) {
            return;
        }
        if (this.eY(string)) {
            return;
        }
        ffj ffj2 = new ffj(this);
        ffj2.cOJ = sFGUID;
        ffj2.mu = sFGUID2;
        ffj2.kT = sFGUID4;
        ffj2.HV = sFGUID3;
        ffj2.gaP = string;
        ffj2.gaQ = n4;
        ffj2.acL = SFPlayerAccessLevelType.Values[n2];
        ffj2.gP = n3;
        if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            this.dyz.add(sFGUID4);
        }
        if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
            this.dyA.add(sFGUID4);
        }
        if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
            this.dyB.add(sFGUID4);
        }
        if (ffj2.gaQ == lft.kYH) {
            this.dyD.add(sFGUID4);
        } else if (ffj2.gaQ == lft.kYK) {
            this.dyE.add(sFGUID4);
        } else if (ffj2.gaQ == lft.kYG) {
            this.dyF.add(sFGUID4);
        } else if (ffj2.gaQ == lft.kYI) {
            this.dyG.add(sFGUID4);
        } else if (ffj2.gaQ == lft.kYJ) {
            this.dyH.add(sFGUID4);
        } else if (ffj2.gaQ == lft.kYF) {
            this.dyI.add(sFGUID4);
        }
        this.dyo.put(sFGUID3, ffj2);
        this.dyq.put(sFGUID2, ffj2);
        this.dyp.put(sFGUID, ffj2);
        this.dys.put(string.toLowerCase(), ffj2);
        this.dyr.put(ffj2.kT, ffj2);
        jdi jdi2 = (jdi)this.MessageDelegator.a(2323, this.getGUID(), sFGUID4);
        jdi2.ia = 0;
        this.MessageDelegator.w(jdi2);
        if (SFChatConstants.RestrictRedsChatAccess) {
            hbeArray = (hbe[])this.MessageDelegator.a(12811, this.GUID, ffj2.kT);
            hbeArray.bu = this.lHO;
            this.lHP.put(this.lHO++, ffj2);
            this.MessageDelegator.w((SFMessageBase)hbeArray);
        }
        if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
                hbeArray = new hbe[]{new lns(string), new lns(ffj2.acL.displayName())};
                heu heu2 = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLIENT_CONNECT, 0, hbeArray, null);
                this.g(heu2);
                this.ej(sFGUID4);
            } else if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
                hbeArray = new hbe[]{new lns(string), new lns(ffj2.acL.displayName())};
                heu heu3 = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLIENT_CONNECT, 0, hbeArray, null);
                this.f(heu3);
                this.ej(sFGUID4);
            } else if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                hbeArray = new hbe[]{new lns(string), new lns(ffj2.acL.displayName())};
                heu heu4 = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLIENT_CONNECT, 0, hbeArray, null);
                this.e(heu4);
                this.ej(sFGUID4);
            }
        }
    }

    private void ej(SFGUID sFGUID) {
        ffj ffj2 = this.eh(sFGUID);
        if (ffj2 == null) {
            dkh.c(5, "SFChatManager", "listOnlineGMs(): Could not find chat client for " + sFGUID);
            return;
        }
        for (SFGUID sFGUID2 : this.dyz) {
            if (sFGUID2.equals(sFGUID)) continue;
            ffj ffj3 = this.eh(sFGUID2);
            if (ffj3 == null) {
                dkh.c(5, "SFChatManager", "listOnlineGMs(): Could not find GM's chat client for " + sFGUID2);
                continue;
            }
            if (ffj3.acL.ordinal() > ffj2.acL.ordinal()) continue;
            hbe[] hbeArray = new hbe[]{new lns(ffj3.gaP), new lns(ffj3.acL.displayName())};
            heu heu2 = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONNECTED_GM, 0, hbeArray, sFGUID);
            this.MessageDelegator.d(heu2);
        }
    }

    private void ek(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        ffj ffj2 = (ffj)this.dyp.remove(sFGUID);
        if (ffj2 == null) {
            return;
        }
        if (this.dyq.remove(ffj2.mu) == null) assert (false);
        if (this.dyo.remove(ffj2.HV) == null) assert (false);
        if (this.dyr.remove(ffj2.kT) == null) assert (false);
        if (this.dys.remove(ffj2.gaP.toLowerCase()) == null) assert (false);
        if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
                hbe[] hbeArray = new hbe[]{new lns(ffj2.gaP), new lns(ffj2.acL.displayName())};
                heu heu2 = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLIENT_DISCONNECT, 0, hbeArray, null);
                this.g(heu2);
            } else if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
                hbe[] hbeArray = new hbe[]{new lns(ffj2.gaP), new lns(ffj2.acL.displayName())};
                heu heu3 = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLIENT_DISCONNECT, 0, hbeArray, null);
                this.f(heu3);
            } else if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                hbe[] hbeArray = new hbe[]{new lns(ffj2.gaP), new lns(ffj2.acL.displayName())};
                heu heu4 = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLIENT_DISCONNECT, 0, hbeArray, null);
                this.e(heu4);
            }
        }
        if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            this.dyz.remove(ffj2.kT);
        }
        if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
            this.dyA.remove(ffj2.kT);
        }
        if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
            this.dyB.remove(ffj2.kT);
        }
        if (ffj2.gaQ == lft.kYH) {
            this.dyD.remove(ffj2.kT);
        } else if (ffj2.gaQ == lft.kYK) {
            this.dyE.remove(ffj2.kT);
        } else if (ffj2.gaQ == lft.kYG) {
            this.dyF.remove(ffj2.kT);
        } else if (ffj2.gaQ == lft.kYI) {
            this.dyG.remove(ffj2.kT);
        } else if (ffj2.gaQ == lft.kYJ) {
            this.dyH.remove(ffj2.kT);
        } else if (ffj2.gaQ == lft.kYF) {
            this.dyI.remove(ffj2.kT);
        }
    }

    public void b(dky dky2) {
        if (this.dyC.contains(dky2.euc)) {
            this.dyC.remove(dky2.euc);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
                this.b((dky)sFMiddlewareMessage);
                return;
            }
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4867: {
                this.a((gtz)sFResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2316: {
                this.a((cmt)sFMessageBase);
                break;
            }
            case 2317: {
                this.a((kvt)sFMessageBase);
                break;
            }
            case 2318: {
                this.a((bmt)sFMessageBase);
                break;
            }
            case 12548: {
                this.a((kpu)sFMessageBase);
                break;
            }
            case 2324: {
                this.a((pr)sFMessageBase);
                break;
            }
            case 2325: {
                this.a((hrf)sFMessageBase);
                break;
            }
            case 5639: {
                this.a((lh)sFMessageBase);
                break;
            }
            case 2330: {
                this.a((kmn)sFMessageBase);
                break;
            }
            case 2331: {
                this.a((dkb)sFMessageBase);
                break;
            }
            case 2332: {
                this.a((anq)sFMessageBase);
                break;
            }
            case 2333: {
                this.a((adt)sFMessageBase);
                break;
            }
            case 2335: {
                this.a((lhw)sFMessageBase);
                break;
            }
            case 2346: {
                this.a((hsg)sFMessageBase);
                break;
            }
            case 2345: {
                this.a((bst)sFMessageBase);
                break;
            }
            case 2347: {
                this.a((fcb)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 2348: {
                this.a((exs)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(fcb fcb2) {
        if (fcb2.SphereRadius > 1000.0f) {
            dkh.c(5, "SFChatManager", "handleChatLogAreaNotificationMessage(): Clamping sphere radius from " + fcb2.SphereRadius + " to 1000");
            fcb2.SphereRadius = 1000.0f;
        }
        czo czo2 = (czo)this.MessageDelegator.ef(2819);
        czo2.ada = this.GUID;
        czo2.awP = false;
        czo2.hdj = 0;
        czo2.eiH = fcb2.eiH;
        czo2.SphereRadius = fcb2.SphereRadius;
        czo2.dzf = false;
        czo2.eiI = 10;
        czo2.eiJ = false;
        czo2.ObjectType = 0;
        this.dyx.put(czo2.getGUID(), fcb2);
        this.MessageDelegator.a(czo2);
    }

    private void a(gtz gtz2) {
        fcb fcb2 = (fcb)this.dyx.remove(gtz2.gJ());
        if (fcb2 == null) {
            dkh.c(5, "SFChatManager", "handleSphereContainmentResponse(): No Message mapped to request " + gtz2.gJ());
            return;
        }
        if (gtz2.ResourceTypes == null || gtz2.ResourceTypes.length == 0) {
            return;
        }
        for (int i2 = 0; i2 < gtz2.ResourceTypes.length; ++i2) {
            if (!lft.Kn(gtz2.ResourceTypes[i2])) continue;
            int n2 = gtz2.cKq[i2].getObjectSpaceGUID();
            ffj ffj2 = this.eh(bvd.jH(n2));
            if (ffj2 == null) {
                dkh.c(5, "SFChatManager", "handleSphereContainmentResponse(): Character " + n2 + " not registered");
                continue;
            }
            heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), ffj2.cOJ);
            heu2.aKO = fcb2.aKO;
            heu2.a(fcb2.Ap());
            heu2.aKN = fcb2.aKN;
            this.MessageDelegator.d(heu2);
        }
    }

    private void a(dkb dkb2) {
        this.ek(dkb2.cOJ);
    }

    private void a(kmn kmn2) {
        this.a(kmn2.cOJ, kmn2.gQ, kmn2.rH, kmn2.O, kmn2.gP, kmn2.kAK);
    }

    private void a(anq anq2) {
        heu heu2 = this.a(anq2.Ap(), anq2.aKN, anq2.aKO, null);
        this.h(heu2);
    }

    private void a(lhw lhw2) {
        if (lhw2.ljJ) {
            if (!this.dyC.contains(lhw2.cC())) {
                this.dyC.add(lhw2.cC());
            }
        } else if (this.dyC.contains(lhw2.cC())) {
            this.dyC.remove(lhw2.cC());
        }
    }

    private void a(bst bst2) {
        String string = bst2.cOH;
        String string2 = bst2.cOI;
        SFGUID sFGUID = bst2.gQ;
        SFGUID sFGUID2 = bst2.cOJ;
        if (sFGUID2 == null) {
            return;
        }
        if (string == null || string2 == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID3 = bvd.f(bvd.cUM, sFGUID2.getNodeID(), sFGUID.getObjectSpaceGUID());
        SFGUID sFGUID4 = bvd.T(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID());
        if (!this.ea(sFGUID3)) {
            return;
        }
        if (!this.eb(sFGUID2)) {
            return;
        }
        if (!this.ec(sFGUID)) {
            return;
        }
        if (!this.ed(sFGUID4)) {
            return;
        }
        if (!this.eY(string)) {
            return;
        }
        ffj ffj2 = (ffj)this.dyq.get(sFGUID);
        if (ffj2 == null) {
            dkh.c(5, "SFChatManager", "handleChatUpdateClientInfoMessage() ChatClient for CharacterGUID " + sFGUID + " not found.");
            assert (false);
            return;
        }
        ffj2.gaP = string2;
        ffj ffj3 = (ffj)this.dys.remove(string.toLowerCase());
        if (ffj3 == null) {
            dkh.c(5, "SFChatManager", "handleChatUpdateClientInfoMessage() There is not ClientInfo for CharacterName " + string.toLowerCase());
            assert (false);
            return;
        }
        this.dys.put(string2.toLowerCase(), ffj2);
    }

    private void a(adt adt2) {
        ffj ffj2 = this.eh(adt2.cC());
        ffj ffj3 = this.eh(adt2.alV);
        if (ffj3 != null || !adt2.aeo) {
            // empty if block
        }
        if (ffj2 == null) {
            if (!adt2.aeo) {
                return;
            }
            return;
        }
        boolean bl2 = ffj2.gaR.contains(adt2.alV);
        if (!bl2 && adt2.aeo) {
            ffj2.gaR.add(adt2.alV);
        } else if (bl2 && !adt2.aeo) {
            ffj2.gaR.remove(adt2.alV);
        }
    }

    private void a(kvt kvt2) {
    }

    private void a(bmt bmt2) {
    }

    private void a(SFGUID sFGUID, iwr iwr2) {
        Set set = (Set)this.dyv.get(sFGUID);
        if (set == null) {
            set = kvs.cgA();
            this.dyv.put(sFGUID, set);
            lh lh2 = (lh)this.MessageDelegator.a(5639, this.getGUID(), bvd.cWf);
            lh2.kT = sFGUID;
            this.MessageDelegator.w(lh2);
        }
        if (iwr2 != null) {
            assert (!set.contains(iwr2));
            set.add(iwr2);
            iwr2.jkF.add(sFGUID);
        }
    }

    private void a(String string, iwr iwr2) {
        Set set = (Set)this.dyw.get(string);
        if (set == null) {
            set = kvs.cgA();
            this.dyw.put(string, set);
            lh lh2 = (lh)this.MessageDelegator.a(5639, this.getGUID(), bvd.i(bvd.cWf, 101));
            lh2.rH = string;
            this.MessageDelegator.w(lh2);
        }
        if (iwr2 != null) {
            assert (!set.contains(iwr2));
            set.add(iwr2);
            iwr2.jkE.add(string);
        }
    }

    private void a(ffj ffj2, String string, jaz jaz2) {
        ffj ffj3 = this.eZ(string);
        if (ffj3 == null) {
            hbe[] hbeArray = new hbe[]{new lns(string)};
            heu heu2 = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_NICK_NOT_FOUND, 0, hbeArray, null);
            this.a(ffj2, heu2, ffj2.mu);
            return;
        }
        String string2 = jaz2.gcy;
        jaz2.gcy = "<self>";
        this.a(ffj2, jaz2, ffj2.mu);
        jaz2.gcy = string2;
        this.a(ffj2, jaz2, ffj3.mu);
    }

    private void a(ffj ffj2, ecm ecm2) {
        for (SFGUID sFGUID : ffj2.gaR) {
            ffj ffj3 = this.eh(sFGUID);
            if (ffj3 == null) continue;
            this.a(ffj2, ecm2, ffj3.mu);
        }
    }

    private void a(lh lh2) {
        iwr iwr2;
        Iterator iterator;
        Object object;
        assert (lh2.rH != null || lh2.kT != null);
        if (lh2.rH == null) {
            this.dyt.put(lh2.kT, "");
        } else if (lh2.kT == null) {
            this.dyy.add(lh2.rH);
        } else {
            this.dyu.put(lh2.rH, lh2.kT);
            this.dyt.put(lh2.kT, lh2.rH);
        }
        Serializable serializable = new StringBuilder();
        if (lh2.rH == null) {
            ((StringBuilder)serializable).append("CharacterName = null, ");
        } else {
            ((StringBuilder)serializable).append("CharacterName = " + lh2.rH + ", ");
        }
        if (lh2.kT == null) {
            ((StringBuilder)serializable).append("PSOGUID = null");
        } else {
            ((StringBuilder)serializable).append("PSOGUID = " + lh2.kT);
        }
        serializable = kvs.cgD();
        if (lh2.rH != null && (object = (Set)this.dyw.get(lh2.rH)) != null) {
            iterator = object.iterator();
            while (iterator.hasNext()) {
                iwr2 = (iwr)iterator.next();
                assert (iwr2.jkE.contains(lh2.rH));
                iwr2.jkE.remove(lh2.rH);
                if (iwr2.jkE.size() != 0 || iwr2.jkF.size() != 0) continue;
                serializable.add(iwr2.iGk);
            }
            this.dyw.remove(lh2.rH);
        }
        if (lh2.kT != null && (object = (Set)this.dyv.get(lh2.kT)) != null) {
            iterator = object.iterator();
            while (iterator.hasNext()) {
                iwr2 = (iwr)iterator.next();
                assert (iwr2.jkF.contains(lh2.kT));
                iwr2.jkF.remove(lh2.kT);
                if (iwr2.jkE.size() != 0 || iwr2.jkF.size() != 0) continue;
                serializable.add(iwr2.iGk);
            }
            this.dyv.remove(lh2.kT);
        }
        object = serializable.iterator();
        while (object.hasNext()) {
            iterator = (ecm)object.next();
            this.receiveMessage((SFMessageBase)((Object)iterator));
        }
        this.dyy.clear();
    }

    private void a(hrf hrf2) {
        SFGUID sFGUID = bvd.i(bvd.cXO, hrf2.cC().getNodeID());
        ffj ffj2 = this.ef(sFGUID);
        if (ffj2 == null) {
            return;
        }
        switch (hrf2.ia) {
            case 0: {
                vg vg2 = (vg)this.MessageDelegator.a(2326, this.getGUID(), hrf2.cC());
                vg2.TQ = 0;
                vg2.KL = ffj2.gaS.values().toArray(new hph[ffj2.gaS.size()]);
                this.MessageDelegator.d(vg2);
                break;
            }
            case 1: {
                if (hrf2.ivv == null) {
                    return;
                }
                SFGUID sFGUID2 = (SFGUID)this.dyu.get(hrf2.ivv.gaP);
                if (sFGUID2 == null) {
                    if (this.dyy.contains(hrf2.ivv.gaP)) {
                        vg vg3 = (vg)this.MessageDelegator.a(2326, this.getGUID(), hrf2.cC());
                        vg3.KL = new hph[]{new hph()};
                        vg3.KL[0].gaP = hrf2.ivv.gaP;
                        vg3.KL[0].iut = hrf2.ivv.iut;
                        vg3.KL[0].elf = hrf2.ivv.elf;
                        vg3.TQ = 6;
                        this.MessageDelegator.w(vg3);
                    } else {
                        iwr iwr2 = new iwr(this);
                        iwr2.iGk = hrf2;
                        this.a(hrf2.ivv.gaP, iwr2);
                    }
                    return;
                }
                vg vg4 = (vg)this.MessageDelegator.a(2326, this.getGUID(), hrf2.cC());
                vg4.KL = new hph[]{new hph()};
                vg4.KL[0].gaP = hrf2.ivv.gaP;
                vg4.KL[0].iut = hrf2.ivv.iut;
                vg4.KL[0].elf = hrf2.ivv.elf;
                if (ffj2.gaS != null && ffj2.gaS.size() >= 3 && !ffj2.gaS.containsKey(sFGUID2)) {
                    vg4.TQ = 4;
                    this.MessageDelegator.w(vg4);
                    return;
                }
                hph hph2 = (hph)ffj2.gaS.get(sFGUID2);
                if (hph2 == null) {
                    hph2 = new hph();
                    hph2.gaP = hrf2.ivv.gaP;
                    hph2.kT = sFGUID2;
                    ffj2.gaS.put(sFGUID2, hph2);
                    vg4.TQ = 2;
                } else {
                    vg4.TQ = 1;
                }
                hph2.elf = hrf2.ivv.elf;
                hph2.iut = hrf2.ivv.iut;
                if (vg4.TQ == 2) {
                    // empty if block
                }
                jdi jdi2 = (jdi)this.MessageDelegator.a(2323, this.getGUID(), ffj2.kT);
                jdi2.ia = 1;
                jdi2.KL = ffj2.gaS.values().toArray(new hph[ffj2.gaS.size()]);
                this.MessageDelegator.w(jdi2);
                this.MessageDelegator.w(vg4);
                break;
            }
            case 2: {
                if (hrf2.ivv == null) {
                    return;
                }
                SFGUID sFGUID3 = (SFGUID)this.dyu.get(hrf2.ivv.gaP);
                if (sFGUID3 == null) {
                    if (this.dyy.contains(hrf2.ivv.gaP)) {
                        vg vg5 = (vg)this.MessageDelegator.a(2326, this.getGUID(), hrf2.cC());
                        vg5.KL = new hph[]{new hph()};
                        vg5.KL[0].gaP = hrf2.ivv.gaP;
                        vg5.KL[0].iut = hrf2.ivv.iut;
                        vg5.KL[0].elf = hrf2.ivv.elf;
                        vg5.TQ = 6;
                        this.MessageDelegator.w(vg5);
                    } else {
                        iwr iwr3 = new iwr(this);
                        iwr3.iGk = hrf2;
                        this.a(hrf2.ivv.gaP, iwr3);
                    }
                    return;
                }
                vg vg6 = (vg)this.MessageDelegator.a(2326, this.getGUID(), hrf2.cC());
                vg6.KL = new hph[]{new hph()};
                vg6.KL[0].gaP = hrf2.ivv.gaP;
                if (ffj2.gaS == null || !ffj2.gaS.containsKey(sFGUID3)) {
                    vg6.TQ = 5;
                    this.MessageDelegator.w(vg6);
                    return;
                }
                vg6.KL[0].elf = ((hph)ffj2.gaS.get((Object)sFGUID3)).elf;
                vg6.KL[0].iut = ((hph)ffj2.gaS.get((Object)sFGUID3)).iut;
                ffj2.gaS.remove(sFGUID3);
                jdi jdi3 = (jdi)this.MessageDelegator.a(2323, this.getGUID(), ffj2.kT);
                jdi3.ia = 1;
                jdi3.KL = ffj2.gaS.values().toArray(new hph[ffj2.gaS.size()]);
                this.MessageDelegator.w(jdi3);
                vg6.TQ = 3;
                this.MessageDelegator.w(vg6);
                break;
            }
        }
    }

    private void a(pr pr2) {
        ffj ffj2 = this.eh(pr2.cC());
        if (ffj2 == null) {
            assert (false);
            return;
        }
        switch (pr2.KK) {
            case 0: {
                ffj2.gaS.clear();
                if (pr2.KL == null || pr2.KL.length <= 0) break;
                int n2 = pr2.KL.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    ffj2.gaS.put(pr2.KL[i2].kT, pr2.KL[i2]);
                    if (this.dyt.containsKey(pr2.KL[i2].kT)) continue;
                    this.a(pr2.KL[i2].kT, null);
                }
                break;
            }
        }
    }

    private void a(ffj ffj2, jaz jaz2) {
        gkt gkt2 = (gkt)this.MessageDelegator.a(2334, jaz2.cC(), ffj2.kT);
        gkt2.hqI = jaz2.dNi;
        this.a(jaz2, gkt2);
        this.MessageDelegator.d(gkt2);
    }

    private void a(jaz jaz2, gkt gkt2) {
        gkt2.dNi = jaz2.dNi;
        gkt2.kT = jaz2.kT;
        gkt2.gcy = jaz2.gcy;
        gkt2.dNj = jaz2.dNj;
        gkt2.dNk = jaz2.dNk;
        gkt2.dNl = jaz2.dNl;
        gkt2.dNm = jaz2.dNm;
        gkt2.dNn = jaz2.dNn;
    }

    private void b(ffj ffj2, jaz jaz2) {
        gkt gkt2 = (gkt)this.MessageDelegator.a(2334, jaz2.cC(), ffj2.kT);
        gkt2.hqI = SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY.ordinal();
        this.a(jaz2, gkt2);
        this.MessageDelegator.d(gkt2);
    }

    private void a(int n2, jaz jaz2) {
        jaz jaz3 = (jaz)jaz2.clone();
        jaz3.dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal();
        jaz3.dNk = "<Race " + this.kR(n2) + "> " + jaz3.dNk;
        this.e(jaz3);
    }

    private void b(int n2, jaz jaz2) {
        jaz jaz3 = (jaz)jaz2.clone();
        jaz3.dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal();
        jaz3.dNk = jaz2.dNi == SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE.ordinal() ? "<Trade " + this.kR(n2) + "> " + jaz3.dNk : "<Alliance " + this.kR(n2) + "> " + jaz3.dNk;
        this.e(jaz3);
    }

    private void c(int n2, jaz jaz2) {
        jaz jaz3 = (jaz)jaz2.clone();
        jaz3.dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal();
        jaz3.dNk = "<Chaos " + this.kR(n2) + "> " + jaz3.dNk;
        this.e(jaz3);
    }

    private boolean ab(SFGUID sFGUID, int n2) {
        if (!SFChatConstants.RestrictRedsChatAccess) {
            return false;
        }
        ffj ffj2 = this.eh(sFGUID);
        if (ffj2 == null) {
            return false;
        }
        if (n2 == SFChatConstants$ChatMessageTarget.CHATTARGET_CHAOS.ordinal()) {
            return SFChatConstants.OnlyRedCanReadChaos && ffj2.kS == 2;
        }
        if (n2 == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE.ordinal() || n2 == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE.ordinal() || n2 == SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE.ordinal()) {
            return ffj2.kS == 1;
        }
        return false;
    }

    private boolean a(ffj ffj2, SFGUID sFGUID) {
        ffj ffj3 = this.eh(sFGUID);
        if (ffj3 == null || ffj3.gaS == null) {
            return false;
        }
        hph hph2 = (hph)ffj3.gaS.get(ffj2.kT);
        if (hph2 == null) {
            return false;
        }
        return (hph2.iut & 2) != 0;
    }

    private void e(ecm ecm2) {
        for (SFGUID sFGUID : this.dyz) {
            ecm ecm3 = (ecm)ecm2.clone();
            ecm3.hD(sFGUID);
            this.MessageDelegator.d(ecm3);
        }
    }

    private void f(ecm ecm2) {
        for (SFGUID sFGUID : this.dyA) {
            ecm ecm3 = (ecm)ecm2.clone();
            ecm3.hD(sFGUID);
            this.MessageDelegator.d(ecm3);
        }
    }

    private void g(ecm ecm2) {
        for (SFGUID sFGUID : this.dyB) {
            ecm ecm3 = (ecm)ecm2.clone();
            ecm3.hD(sFGUID);
            this.MessageDelegator.d(ecm3);
        }
    }

    private void c(ffj ffj2, jaz jaz2) {
        for (SFGUID sFGUID : this.dyD) {
            if (this.a(ffj2, sFGUID) || this.ab(sFGUID, jaz2.dNi)) continue;
            jaz jaz3 = (jaz)jaz2.clone();
            jaz3.hD(sFGUID);
            this.MessageDelegator.d(jaz3);
        }
    }

    private void d(ffj ffj2, jaz jaz2) {
        for (SFGUID sFGUID : this.dyE) {
            if (this.a(ffj2, sFGUID) || this.ab(sFGUID, jaz2.dNi)) continue;
            jaz jaz3 = (jaz)jaz2.clone();
            jaz3.hD(sFGUID);
            this.MessageDelegator.d(jaz3);
        }
    }

    private void e(ffj ffj2, jaz jaz2) {
        for (SFGUID sFGUID : this.dyF) {
            if (this.a(ffj2, sFGUID) || this.ab(sFGUID, jaz2.dNi)) continue;
            jaz jaz3 = (jaz)jaz2.clone();
            jaz3.hD(sFGUID);
            this.MessageDelegator.d(jaz3);
        }
    }

    private void f(ffj ffj2, jaz jaz2) {
        for (SFGUID sFGUID : this.dyG) {
            if (this.a(ffj2, sFGUID) || this.ab(sFGUID, jaz2.dNi)) continue;
            jaz jaz3 = (jaz)jaz2.clone();
            jaz3.hD(sFGUID);
            this.MessageDelegator.d(jaz3);
        }
    }

    private void g(ffj ffj2, jaz jaz2) {
        for (SFGUID sFGUID : this.dyH) {
            if (this.a(ffj2, sFGUID) || this.ab(sFGUID, jaz2.dNi)) continue;
            jaz jaz3 = (jaz)jaz2.clone();
            jaz3.hD(sFGUID);
            this.MessageDelegator.d(jaz3);
        }
    }

    private void h(ffj ffj2, jaz jaz2) {
        for (SFGUID sFGUID : this.dyI) {
            if (this.a(ffj2, sFGUID) || this.ab(sFGUID, jaz2.dNi)) continue;
            jaz jaz3 = (jaz)jaz2.clone();
            jaz3.hD(sFGUID);
            this.MessageDelegator.d(jaz3);
        }
    }

    private void h(ecm ecm2) {
        Iterator iterator = this.dyp.keySet().iterator();
        SFGUID sFGUID = null;
        while (iterator.hasNext()) {
            sFGUID = (SFGUID)iterator.next();
            ecm ecm3 = (ecm)ecm2.clone();
            ecm3.hD(sFGUID);
            this.MessageDelegator.d(ecm3);
        }
    }

    private void a(ecm ecm2, int n2) {
        for (SFGUID sFGUID : this.dyr.keySet()) {
            if (sFGUID.getNodeID() != n2) continue;
            ecm ecm3 = (ecm)ecm2.clone();
            ecm3.hD(sFGUID);
            this.MessageDelegator.d(ecm3);
        }
    }

    private void a(ffj ffj2, ecm ecm2, SFGUID sFGUID) {
        ffj ffj3 = this.eg(sFGUID);
        if (ffj3 != null) {
            Object object;
            if (ffj2 != null && !ffj2.mu.equals(ffj3.mu) && ecm2 instanceof jaz && (object = (hph)ffj3.gaS.get(ffj2.kT)) != null) {
                boolean bl2 = false;
                jaz jaz2 = (jaz)ecm2;
                if (jaz2.dNi == SFChatConstants$ChatMessageTarget.CHATTARGET_AREA.ordinal()) {
                    boolean bl3 = bl2 = (((hph)object).iut & 2) != 0;
                }
                if (jaz2.dNi == SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal()) {
                    boolean bl4 = bl2 = (((hph)object).iut & 1) != 0;
                }
                if (bl2) {
                    return;
                }
            }
            object = (ecm)ecm2.clone();
            ((SFMessageBase)object).hD(ffj3.kT);
            this.MessageDelegator.d((SFMessageBase)object);
        }
    }

    private String kR(int n2) {
        if (n2 == lft.kYH) {
            return "Human";
        }
        if (n2 == lft.kYK) {
            return "Ork";
        }
        if (n2 == lft.kYG) {
            return "Dwarf";
        }
        if (n2 == lft.kYI) {
            return "Mahirim";
        }
        if (n2 == lft.kYJ) {
            return "Mirdain";
        }
        if (n2 == lft.kYF) {
            return "Alfar";
        }
        return "<Unknown Race>";
    }

    private void a(ffj ffj2, cmt cmt2) {
        jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
        jlr2.gP = ffj2.gP;
        jlr2.M = ffj2.mu.getObjectSpaceGUID();
        jlr2.ecX = cmt2.dNl;
        jlr2.a(SFMiddlewareLogMessage$LogEventType.Chat);
        jlr2.bD = cmt2.dNk;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("From '");
        stringBuilder.append(ffj2.gaP);
        stringBuilder.append(" (");
        stringBuilder.append(ffj2.kT);
        stringBuilder.append(") to ");
        switch (cmt2.ahz()) {
            case CHATTARGET_ADMIN: {
                stringBuilder.append(" Admins");
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_Admin);
                break;
            }
            case CHATTARGET_AREA: {
                stringBuilder.append(" Area");
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_Area);
                break;
            }
            case CHATTARGET_CLAN: {
                stringBuilder.append(" Clan");
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_Clan);
                break;
            }
            case CHATTARGET_CLAN_OFFICERS: {
                stringBuilder.append(" Clan Officers");
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_ClanOfficers);
                break;
            }
            case CHATTARGET_GLOBAL: {
                stringBuilder.append(" Global");
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_Global);
                break;
            }
            case CHATTARGET_GM: {
                stringBuilder.append(" GMs");
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_GM);
                break;
            }
            case CHATTARGET_GM_HELP: {
                stringBuilder.append(" GM Help");
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_GM);
                jlr2.jKd = "Help Request";
                break;
            }
            case CHATTARGET_GM_REPORT: {
                stringBuilder.append(" GM Report");
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_GM);
                jlr2.jKd = "Report";
                break;
            }
            case CHATTARGET_MGM: {
                stringBuilder.append(" Master GMs");
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_MGM);
                break;
            }
            case CHATTARGET_NODE: {
                stringBuilder.append(" Node " + cmt2.dNj);
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_Node);
                jlr2.jKd = cmt2.dNj;
                break;
            }
            case CHATTARGET_PARTY: {
                stringBuilder.append(" Party");
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_Party);
                break;
            }
            case CHATTARGET_USER: {
                stringBuilder.append(" User '");
                stringBuilder.append(cmt2.dNj);
                stringBuilder.append("'");
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_User);
                jlr2.jKd = cmt2.dNj;
                break;
            }
            case CHATTARGET_RACE: {
                stringBuilder.append(" Race ");
                stringBuilder.append(this.kR(ffj2.gaQ));
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_Race);
                jlr2.jKd = "Race " + this.kR(ffj2.gaQ);
                break;
            }
            case CHATTARGET_RACE_ALLIANCE: {
                stringBuilder.append(" Race Alliance ");
                stringBuilder.append(this.kR(ffj2.gaQ));
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_Race_Alliance);
                jlr2.jKd = "Race Alliance " + this.kR(ffj2.gaQ);
                break;
            }
            case CHATTARGET_TRADE: {
                stringBuilder.append(" Trade ");
                stringBuilder.append(this.kR(ffj2.gaQ));
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_Race_Alliance);
                jlr2.jKd = "Trade " + this.kR(ffj2.gaQ);
                break;
            }
            case CHATTARGET_CLAN_ALLIANCE: {
                stringBuilder.append(" Clan Alliance");
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Chat_Clan_Alliance);
            }
        }
        stringBuilder.append(" :'");
        stringBuilder.append(cmt2.dNk);
        stringBuilder.append("'");
        this.MessageDelegator.b(jlr2);
        for (SFGUID sFGUID : this.dyC) {
            fhl fhl2 = (fhl)this.MessageDelegator.a(2336, this.getGUID(), sFGUID);
            fhl2.dNk = cmt2.dNk;
            fhl2.gcy = ffj2.gaP;
            fhl2.gcx = ffj2.kT;
            fhl2.gcA = null;
            fhl2.gcz = cmt2.dNi;
            fhl2.gcA = cmt2.dNj;
            this.MessageDelegator.w(fhl2);
        }
    }

    private void a(hsg hsg2) {
        jaz jaz2 = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
        jaz2.gcy = "System";
        jaz2.dNk = hsg2.dNk;
        jaz2.dNi = hsg2.dNi;
        switch (hsg2.ahz()) {
            case CHATTARGET_GM: 
            case CHATTARGET_GM_HELP: 
            case CHATTARGET_GM_REPORT: {
                this.e(jaz2);
                break;
            }
            case CHATTARGET_MGM: {
                this.f(jaz2);
                break;
            }
            case CHATTARGET_ADMIN: {
                this.g(jaz2);
            }
        }
    }

    private void a(cmt cmt2) {
        Cloneable cloneable;
        ffj ffj2 = null;
        if (cmt2.cC().getNodeID() < 1023) {
            ffj2 = this.eg(cmt2.cC());
            if (ffj2 == null) {
                ffj2 = this.eh(cmt2.cC());
            }
        } else {
            cloneable = bvd.i(bvd.cXO, cmt2.cC().getNodeID());
            ffj2 = this.ef((SFGUID)cloneable);
        }
        if (ffj2 == null) {
            return;
        }
        if (!cmt2.ahA()) {
            return;
        }
        this.a(ffj2, cmt2);
        switch (cmt2.ahz()) {
            case CHATTARGET_AREA: {
                cloneable = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
                ((jaz)cloneable).gcy = ffj2.gaP;
                ((jaz)cloneable).dNk = cmt2.dNk;
                ((jaz)cloneable).dNi = cmt2.dNi;
                ((jaz)cloneable).dNm = cmt2.dNm;
                ((jaz)cloneable).dNn = cmt2.dNn;
                ((jaz)cloneable).dNl = cmt2.dNl;
                this.a(ffj2, (ecm)cloneable);
                break;
            }
            case CHATTARGET_GM: {
                if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                    cloneable = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
                    ((jaz)cloneable).gcy = ffj2.gaP;
                    ((jaz)cloneable).dNk = cmt2.dNk;
                    ((jaz)cloneable).dNi = cmt2.dNi;
                    ((jaz)cloneable).dNm = cmt2.dNm;
                    ((jaz)cloneable).dNn = cmt2.dNn;
                    ((jaz)cloneable).dNl = cmt2.dNl;
                    this.e((ecm)cloneable);
                    break;
                }
                cloneable = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, cmt2.dNi, null, ffj2.cOJ);
                this.MessageDelegator.d((SFMessageBase)cloneable);
                break;
            }
            case CHATTARGET_GM_HELP: {
                cloneable = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
                ((jaz)cloneable).gcy = ffj2.gaP;
                ((jaz)cloneable).dNk = cmt2.dNk;
                ((jaz)cloneable).dNi = cmt2.dNi;
                ((jaz)cloneable).dNm = cmt2.dNm;
                ((jaz)cloneable).dNn = cmt2.dNn;
                ((jaz)cloneable).dNl = cmt2.dNl;
                this.e((ecm)cloneable);
                heu heu2 = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_HELP_REQUEST_RECEIVED, 0, null, ffj2.cOJ);
                this.MessageDelegator.d(heu2);
                break;
            }
            case CHATTARGET_GM_REPORT: {
                cloneable = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
                ((jaz)cloneable).gcy = ffj2.gaP;
                ((jaz)cloneable).dNk = cmt2.dNk;
                ((jaz)cloneable).dNi = cmt2.dNi;
                ((jaz)cloneable).dNm = cmt2.dNm;
                ((jaz)cloneable).dNn = cmt2.dNn;
                ((jaz)cloneable).dNl = cmt2.dNl;
                this.e((ecm)cloneable);
                heu heu3 = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_REPORT_RECEIVED, 0, null, ffj2.cOJ);
                this.MessageDelegator.d(heu3);
                break;
            }
            case CHATTARGET_MGM: {
                if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
                    cloneable = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
                    ((jaz)cloneable).gcy = ffj2.gaP;
                    ((jaz)cloneable).dNk = cmt2.dNk;
                    ((jaz)cloneable).dNi = cmt2.dNi;
                    ((jaz)cloneable).dNm = cmt2.dNm;
                    ((jaz)cloneable).dNn = cmt2.dNn;
                    ((jaz)cloneable).dNl = cmt2.dNl;
                    this.f((ecm)cloneable);
                    break;
                }
                cloneable = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, cmt2.dNi, null, ffj2.cOJ);
                this.MessageDelegator.d((SFMessageBase)cloneable);
                break;
            }
            case CHATTARGET_ADMIN: {
                if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
                    cloneable = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
                    ((jaz)cloneable).gcy = ffj2.gaP;
                    ((jaz)cloneable).dNk = cmt2.dNk;
                    ((jaz)cloneable).dNi = cmt2.dNi;
                    ((jaz)cloneable).dNm = cmt2.dNm;
                    ((jaz)cloneable).dNn = cmt2.dNn;
                    ((jaz)cloneable).dNl = cmt2.dNl;
                    this.g((ecm)cloneable);
                    break;
                }
                cloneable = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, cmt2.dNi, null, ffj2.cOJ);
                this.MessageDelegator.d((SFMessageBase)cloneable);
                break;
            }
            case CHATTARGET_CLAN: {
                cloneable = (gkt)this.MessageDelegator.a(2334, this.GUID, ffj2.kT);
                ((gkt)cloneable).kT = ffj2.kT;
                ((gkt)cloneable).gcy = ffj2.gaP;
                ((gkt)cloneable).dNk = cmt2.dNk;
                ((gkt)cloneable).dNi = cmt2.dNi;
                ((gkt)cloneable).dNm = cmt2.dNm;
                ((gkt)cloneable).dNn = cmt2.dNn;
                ((gkt)cloneable).dNl = cmt2.dNl;
                ((gkt)cloneable).hqI = cmt2.dNi;
                this.MessageDelegator.d((SFMessageBase)cloneable);
                break;
            }
            case CHATTARGET_CLAN_OFFICERS: {
                cloneable = (gkt)this.MessageDelegator.a(2334, this.GUID, ffj2.kT);
                ((gkt)cloneable).kT = ffj2.kT;
                ((gkt)cloneable).gcy = ffj2.gaP;
                ((gkt)cloneable).dNk = cmt2.dNk;
                ((gkt)cloneable).dNi = cmt2.dNi;
                ((gkt)cloneable).dNm = cmt2.dNm;
                ((gkt)cloneable).dNn = cmt2.dNn;
                ((gkt)cloneable).dNl = cmt2.dNl;
                ((gkt)cloneable).hqI = cmt2.dNi;
                this.MessageDelegator.d((SFMessageBase)cloneable);
                break;
            }
            case CHATTARGET_CLAN_ALLIANCE: {
                cloneable = (gkt)this.MessageDelegator.a(2334, this.GUID, ffj2.kT);
                ((gkt)cloneable).kT = ffj2.kT;
                ((gkt)cloneable).gcy = ffj2.gaP;
                ((gkt)cloneable).dNk = cmt2.dNk;
                ((gkt)cloneable).dNi = cmt2.dNi;
                ((gkt)cloneable).dNm = cmt2.dNm;
                ((gkt)cloneable).dNn = cmt2.dNn;
                ((gkt)cloneable).dNl = cmt2.dNl;
                ((gkt)cloneable).hqI = cmt2.dNi;
                this.MessageDelegator.d((SFMessageBase)cloneable);
                break;
            }
            case CHATTARGET_PARTY: {
                cloneable = (gkt)this.MessageDelegator.a(2334, this.GUID, ffj2.kT);
                ((gkt)cloneable).gcy = ffj2.gaP;
                ((gkt)cloneable).dNk = cmt2.dNk;
                ((gkt)cloneable).dNi = cmt2.dNi;
                ((gkt)cloneable).dNm = cmt2.dNm;
                ((gkt)cloneable).dNn = cmt2.dNn;
                ((gkt)cloneable).dNl = cmt2.dNl;
                ((gkt)cloneable).hqI = SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY.ordinal();
                this.MessageDelegator.d((SFMessageBase)cloneable);
                break;
            }
            case CHATTARGET_GLOBAL: {
                if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                    cloneable = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
                    ((jaz)cloneable).gcy = ffj2.gaP;
                    ((jaz)cloneable).dNk = cmt2.dNk;
                    ((jaz)cloneable).dNi = cmt2.dNi;
                    ((jaz)cloneable).dNm = cmt2.dNm;
                    ((jaz)cloneable).dNn = cmt2.dNn;
                    ((jaz)cloneable).dNl = cmt2.dNl;
                    this.h((ecm)cloneable);
                    break;
                }
                cloneable = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ffj2.cOJ);
                this.MessageDelegator.d((SFMessageBase)cloneable);
                break;
            }
            case CHATTARGET_RACE: {
                if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.PLAYER.ordinal()) {
                    if (SFChatConstants.RestrictRedsChatAccess && ffj2.kS == 1) {
                        cloneable = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED_FOR_REDS, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ffj2.cOJ);
                        this.MessageDelegator.d((SFMessageBase)cloneable);
                        return;
                    }
                    cloneable = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
                    ((jaz)cloneable).gcy = ffj2.gaP;
                    ((jaz)cloneable).dNk = cmt2.dNk;
                    ((jaz)cloneable).dNi = cmt2.dNi;
                    ((jaz)cloneable).dNm = cmt2.dNm;
                    ((jaz)cloneable).dNn = cmt2.dNn;
                    ((jaz)cloneable).dNl = cmt2.dNl;
                    if (ffj2.gaQ == lft.kYH) {
                        this.c(ffj2, (jaz)cloneable);
                    } else if (ffj2.gaQ == lft.kYK) {
                        this.d(ffj2, (jaz)cloneable);
                    } else if (ffj2.gaQ == lft.kYG) {
                        this.e(ffj2, (jaz)cloneable);
                    } else if (ffj2.gaQ == lft.kYI) {
                        this.f(ffj2, (jaz)cloneable);
                    } else if (ffj2.gaQ == lft.kYJ) {
                        this.g(ffj2, (jaz)cloneable);
                    } else if (ffj2.gaQ == lft.kYF) {
                        this.h(ffj2, (jaz)cloneable);
                    }
                    this.a(ffj2.gaQ, (jaz)cloneable);
                    break;
                }
                cloneable = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ffj2.cOJ);
                this.MessageDelegator.d((SFMessageBase)cloneable);
                break;
            }
            case CHATTARGET_RACE_ALLIANCE: 
            case CHATTARGET_TRADE: {
                if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.PLAYER.ordinal()) {
                    if (SFChatConstants.RestrictRedsChatAccess && ffj2.kS == 1) {
                        cloneable = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED_FOR_REDS, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ffj2.cOJ);
                        this.MessageDelegator.d((SFMessageBase)cloneable);
                        return;
                    }
                    cloneable = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
                    ((jaz)cloneable).gcy = ffj2.gaP;
                    ((jaz)cloneable).dNk = cmt2.dNk;
                    ((jaz)cloneable).dNi = cmt2.dNi;
                    ((jaz)cloneable).dNm = cmt2.dNm;
                    ((jaz)cloneable).dNn = cmt2.dNn;
                    ((jaz)cloneable).dNl = cmt2.dNl;
                    if (ffj2.gaQ == lft.kYH || ffj2.gaQ == lft.kYG || ffj2.gaQ == lft.kYJ) {
                        this.c(ffj2, (jaz)cloneable);
                        this.e(ffj2, (jaz)cloneable);
                        this.g(ffj2, (jaz)cloneable);
                    } else if (ffj2.gaQ == lft.kYK || ffj2.gaQ == lft.kYI) {
                        this.d(ffj2, (jaz)cloneable);
                        this.f(ffj2, (jaz)cloneable);
                    } else if (ffj2.gaQ == lft.kYF) {
                        if (cmt2.dNi == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE.ordinal()) {
                            ((jaz)cloneable).dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_RACE.ordinal();
                        }
                        this.h(ffj2, (jaz)cloneable);
                    }
                    this.b(ffj2.gaQ, (jaz)cloneable);
                    break;
                }
                cloneable = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ffj2.cOJ);
                this.MessageDelegator.d((SFMessageBase)cloneable);
                break;
            }
            case CHATTARGET_NODE: {
                if (ffj2.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
                    cloneable = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
                    ((jaz)cloneable).gcy = ffj2.gaP;
                    int n2 = ffj2.kT.getNodeID();
                    if (cmt2.dNj != null && !cmt2.dNj.isEmpty()) {
                        try {
                            n2 = Integer.decode(cmt2.dNj);
                        }
                        catch (NumberFormatException numberFormatException) {
                            // empty catch block
                        }
                    }
                    ((jaz)cloneable).dNk = cmt2.dNk;
                    ((jaz)cloneable).dNi = cmt2.dNi;
                    ((jaz)cloneable).dNm = cmt2.dNm;
                    ((jaz)cloneable).dNn = cmt2.dNn;
                    ((jaz)cloneable).dNl = cmt2.dNl;
                    this.a((ecm)cloneable, n2);
                    break;
                }
                cloneable = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, SFChatConstants$ChatMessageTarget.CHATTARGET_NODE.ordinal(), null, ffj2.cOJ);
                this.MessageDelegator.d((SFMessageBase)cloneable);
                break;
            }
            case CHATTARGET_USER: {
                cloneable = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
                ((jaz)cloneable).gcy = ffj2.gaP;
                ((jaz)cloneable).dNj = cmt2.dNj;
                ((jaz)cloneable).dNk = cmt2.dNk;
                ((jaz)cloneable).dNi = cmt2.dNi;
                ((jaz)cloneable).dNm = cmt2.dNm;
                ((jaz)cloneable).dNn = cmt2.dNn;
                ((jaz)cloneable).dNl = cmt2.dNl;
                this.a(ffj2, cmt2.dNj, (jaz)cloneable);
                break;
            }
            case CHATTARGET_CHAOS: {
                if (!SFChatConstants.RestrictRedsChatAccess) break;
                if (SFChatConstants.OnlyRedCanWriteChaos && ffj2.kS == 2) {
                    cloneable = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED_FOR_NON_REDS, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ffj2.cOJ);
                    this.MessageDelegator.d((SFMessageBase)cloneable);
                    return;
                }
                cloneable = (jaz)this.MessageDelegator.a(2315, this.GUID, null);
                ((jaz)cloneable).gcy = ffj2.gaP;
                ((jaz)cloneable).dNk = cmt2.dNk;
                ((jaz)cloneable).dNi = cmt2.dNi;
                ((jaz)cloneable).dNm = cmt2.dNm;
                ((jaz)cloneable).dNn = cmt2.dNn;
                ((jaz)cloneable).dNl = cmt2.dNl;
                if (ffj2.gaQ == lft.kYH) {
                    this.c(ffj2, (jaz)cloneable);
                } else if (ffj2.gaQ == lft.kYK) {
                    this.d(ffj2, (jaz)cloneable);
                } else if (ffj2.gaQ == lft.kYG) {
                    this.e(ffj2, (jaz)cloneable);
                } else if (ffj2.gaQ == lft.kYI) {
                    this.f(ffj2, (jaz)cloneable);
                } else if (ffj2.gaQ == lft.kYJ) {
                    this.g(ffj2, (jaz)cloneable);
                } else if (ffj2.gaQ == lft.kYF) {
                    this.h(ffj2, (jaz)cloneable);
                }
                this.c(ffj2.gaQ, (jaz)cloneable);
            }
        }
    }

    private void a(jaz jaz2) {
        assert (false);
    }

    private void a(kpu kpu2) {
        if (kpu2.kGu == null) {
            return;
        }
        ffj ffj2 = this.eg(kpu2.cC());
        if (ffj2 == null) {
            return;
        }
        kcj kcj2 = kpu2.kGu;
    }

    private hbe[] fa(String string) {
        hbe[] hbeArray = new hbe[]{new lns(string)};
        return hbeArray;
    }

    private hbe[] m(String string, String string2) {
        hbe[] hbeArray = new hbe[]{new lns(string), new lns(string2)};
        return hbeArray;
    }

    private heu a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n2, hbe[] hbeArray, SFGUID sFGUID) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKN = n2;
        heu2.aKO = hbeArray;
        return heu2;
    }

    private void a(aem aem2) {
        ffj ffj2 = (ffj)this.lHP.remove(aem2.ac());
        if (ffj2 != null) {
            int n2 = ffj2.kS = aem2.getAlignment() < 0 ? 1 : 2;
            if (ffj2.kS == 1 && SFChatConstants.RestrictRedsChatAccess) {
                heu heu2 = this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RED_RESTRICTIONS_ENABLED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ffj2.cOJ);
                this.MessageDelegator.d(heu2);
            }
        } else {
            dkh.c(5, "SFChatManager", "handleCharacterNamedPropertiesResponseMessage() : No pending character named properties look-up found for received message tag!!! Message Tag: " + aem2.ac());
            assert (false);
        }
    }

    private void a(exs exs2) {
        ffj ffj2 = this.ef(exs2.cD());
        if (ffj2 != null) {
            int n2 = ffj2.kS;
            int n3 = ffj2.kS = exs2.getAlignment() < 0 ? 1 : 2;
            if (ffj2.kS != n2 && SFChatConstants.RestrictRedsChatAccess) {
                heu heu2 = this.a(ffj2.kS == 1 ? SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RED_RESTRICTIONS_ENABLED : SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RED_RESTRICTIONS_DISABLED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ffj2.cOJ);
                this.MessageDelegator.d(heu2);
            }
        }
    }
}

