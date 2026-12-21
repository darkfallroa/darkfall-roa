// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gun
extends esw
implements lct {
    public static final int lJy = 0;
    public static final int lJz = 1;
    public static final int lJA = 2;
    public static final int lJB = 3;
    public static final int lJC = 4;
    public static final int lJD = 5;
    public static final int lJE = 6;
    private final jis gT;
    private bgp hIp = null;
    private SFVector3 hIq = null;
    private jei hIr = null;
    private int hIs = -1;
    private SFGUID epW = null;
    private SFGUID hIt = null;
    private Map hIu = kvs.cgz();
    private Map hIv = kvs.cgz();
    private brh hIw;
    private static final SFVector3 bnO = new SFVector3(0.0f, -1.0f, 0.0f);
    private static final float eS = 0.75f;
    private static final float bnP = 0.5f;
    private static final SFVector3 hIx = new SFVector3(0.0f, 1.0f, 0.0f);
    private static final float hIy = 3.0f;
    private static final float hIz = 0.25f;
    private int hIA = 1;
    private boolean hIB = true;

    public gun(jis jis2) {
        this.gT = jis2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.hIw = new brh(this);
        this.hIw.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hIw);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.hIw.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 26372: {
                this.a((bgp)sFMessageBase);
                break;
            }
            case 26370: {
                this.a((gmo)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 5636: {
                this.a((apm)sFMessageBase);
                break;
            }
            case 3076: {
                this.a((mcf)sFMessageBase);
                break;
            }
            case 3079: {
                this.a((mbp)sFMessageBase);
                break;
            }
            case 3078: {
                this.a((mbt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private boolean bjT() {
        if (this.gT.bQR() == null) {
            return false;
        }
        if (!this.gT.bQJ() || this.gT.bQE()) {
            return false;
        }
        if (!this.gT.bQR().cdd().LI().isAlive()) {
            return false;
        }
        if (this.gT.bQR().bu() == null) {
            return false;
        }
        return this.gT.bQR().bu().Js() != null;
    }

    private void a(bgp bgp2) {
        if (!this.bjT()) {
            return;
        }
        if (this.hIp != null) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECTS_PLAYER_ALREADY_DEPLOYING_OBJECT);
            return;
        }
        iwp iwp2 = (iwp)hsj.bvW().get(bgp2.ahJ);
        if (iwp2 == null) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECTS_NOT_A_DEPLOYABLE_ITEM);
            return;
        }
        assert (iwp2.bKX() != null);
        if (this.gT.bRw().ordinal() < iwp2.bKX().ordinal()) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECTS_PLAYER_ACCESS_LEVEL_NOT_SATISFIED);
            return;
        }
        lth lth2 = (lth)this.hIu.get(iwp2.br());
        if (lth2 != null && lth2.intValue() >= iwp2.bKU() && this.gT.bRw().ordinal() < SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_TOO_MANY_OBJECTS_PLACED_BY_PLAYER, new fsj(Integer.toString(iwp2.bKU())), lft.Jo(iwp2.br()));
            return;
        }
        this.hIp = bgp2;
        SFVector3 sFVector3 = this.gT.bQR().bu().getPosition();
        sFVector3.y += 0.5f;
        this.hIB = true;
        this.c(sFVector3, bnO, 0.75f);
    }

    private void c(SFVector3 sFVector3, SFVector3 sFVector32, float f2) {
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(2);
        dho2.nS(2);
        dho2.r(sFVector3);
        dho2.Y(sFVector32);
        dho2.setLength(f2);
        this.MessageDelegator.a(dho2);
    }

    private void handleLineContainmentResponse(bpi bpi2) {
        if (bpi2.ResourceTypes == null) {
            this.hIp = null;
            return;
        }
        if (bpi2.ResourceTypes.length <= 0) {
            this.hIp = null;
            return;
        }
        if (!this.bjT()) {
            this.hIp = null;
            return;
        }
        if (lft.MA(this.hIp.ahJ)) {
            this.e(bpi2);
            return;
        }
        if (this.hIB) {
            int n2 = -1;
            float f2 = Float.MAX_VALUE;
            for (int i2 = 0; i2 < bpi2.ResourceTypes.length; ++i2) {
                if (bpi2.ResourceTypes[i2] != lft.laB && bpi2.ResourceTypes[i2] != lft.lbo && bpi2.ResourceTypes[i2] != lft.laC || !(bpi2.cKr[i2] < f2)) continue;
                f2 = bpi2.cKr[i2];
                n2 = i2;
            }
            if (n2 < 0) {
                this.hIp = null;
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_COULD_NOT_FIND_SUITABLE_PLACEMENT);
                return;
            }
            this.hIq = bpi2.cKs[n2];
            this.hIr = this.gT.bQR().bu().getRotation();
            SFVector3 sFVector3 = new SFVector3(this.hIq);
            sFVector3.y += 0.25f;
            this.hIB = false;
            this.c(sFVector3, hIx, 3.0f);
            return;
        }
        int n3 = -1;
        for (int i3 = 0; i3 < bpi2.ResourceTypes.length; ++i3) {
            if (hsj.bvJ().isDescendant(bpi2.ResourceTypes[i3], lft.kXW)) continue;
            n3 = i3;
            break;
        }
        if (n3 >= 0) {
            this.hIp = null;
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        this.bjU();
    }

    private void e(bpi bpi2) {
        int n2;
        if (!lft.MA(this.hIp.ahJ)) {
            dkh.c(5, "SFPersonalDeployableObjectManager", "handleDeployableShipStrongboxRequest() This is not a ship spawnable item : " + hsj.bvJ().getName(this.hIp.ahJ));
            assert (false);
            this.hIp = null;
            return;
        }
        int n3 = lft.MC(this.hIp.ahJ);
        SFGUID sFGUID = null;
        boolean bl2 = false;
        float f2 = Float.MAX_VALUE;
        boolean bl3 = false;
        for (n2 = 0; n2 < bpi2.ResourceTypes.length; ++n2) {
            boolean bl4 = hsj.bvJ().isDescendant(bpi2.ResourceTypes[n2], lft.ldi);
            if (!bl4) continue;
            bl3 = true;
            if (!lft.cB(bpi2.ResourceTypes[n2], n3) || !(f2 > bpi2.cKr[n2])) continue;
            bl2 = true;
            sFGUID = bpi2.cKq[n2];
            f2 = bpi2.cKr[n2];
        }
        if (!bl2 || sFGUID == null) {
            this.hIp = null;
            if (!bl3) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            } else {
                lns lns2 = new lns(lft.Jn(n3));
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_BOAT_CAN_NOT_DEPLOY_OBJECT, lns2);
            }
            return;
        }
        n2 = bvd.jB(sFGUID.getObjectSpaceGUID());
        this.epW = bvd.i(sFGUID, n2);
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.GUID, this.epW);
        ggn2.wb(1);
        ggn2.hkm = true;
        this.MessageDelegator.w(ggn2);
    }

    private void a(apm apm2) {
        this.hIt = apm2.aau;
        this.hIs = this.hIp.ahJ;
        mbr mbr2 = (mbr)this.MessageDelegator.a(3075, this.getGUID(), this.hIt);
        mbr2.jse = true;
        mbr2.lHJ = lft.MC(this.hIp.ahJ);
        mbr2.FO = 0;
        this.MessageDelegator.w(mbr2);
    }

    private void a(mcf mcf2) {
        switch (mcf2.cW) {
            case 1: {
                this.bjU();
                return;
            }
            case 6: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_BOAT_NO_VALID_REQUEST);
                break;
            }
            case 3: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_BOAT_NO_VALID_RESOURCE);
                break;
            }
            case 5: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_ALREADY_DEPLOYING);
                break;
            }
            case 4: {
                int n2 = lft.MC(this.hIp.ahJ);
                boolean bl2 = lft.JX(n2) || lft.JY(n2);
                lns lns2 = n2 != -1 ? new lns(lft.Jn(n2)) : new lns("");
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_BOAT_HAVE_ALREADY_THE_OBJECT, lns2);
                break;
            }
            case 2: {
                int n3 = lft.MC(this.hIp.ahJ);
                lns lns3 = n3 != -1 ? new lns(lft.JB(n3)) : new lns("");
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_BOAT_CAN_NOT_DEPLOY_OBJECT, lns3);
                break;
            }
        }
        this.hIp = null;
        this.hIt = null;
        this.epW = null;
        this.hIs = -1;
    }

    private void a(mbp mbp2) {
        int n2 = mbp2.lHA;
        if (!(lft.JX(n2) || lft.JZ(n2) || lft.JY(n2))) {
            assert (false);
            return;
        }
        int n3 = mbp2.iE;
        SFVector3 sFVector3 = mbp2.lHB;
        hbe hbe2 = lft.Jo(n2);
        switch (n3) {
            case 3: {
                fsj fsj2 = sFVector3 != null ? new fsj(hip.cb(sFVector3)) : new fsj("Unknown");
                fsj fsj3 = new fsj(Integer.toString(mbp2.lHE));
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_STRONGBOX_HEALTH_CHANGED, hbe2, fsj2, fsj3);
                break;
            }
            case 0: {
                fsj fsj4 = new fsj(Integer.toString(mbp2.lHC));
                fsj fsj5 = sFVector3 != null ? new fsj(hip.cb(sFVector3)) : new fsj("Unknown");
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_STRONGBOX_TIMEOUT_WARNING, hbe2, fsj5, fsj4);
                break;
            }
            case 1: {
                fsj fsj6;
                boolean bl2 = mbp2.lHF;
                fsj fsj7 = fsj6 = sFVector3 != null ? new fsj(hip.cb(sFVector3)) : new fsj("Unknown");
                if (lft.JX(n2)) {
                    if (!bl2) {
                        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_STRONGBOX_TIMED_OUT, hbe2, fsj6);
                        break;
                    }
                    this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_TIMED_OUT, hbe2, fsj6);
                    this.f(n2, sFVector3);
                    break;
                }
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_TIMED_OUT, hbe2);
                this.f(n2, sFVector3);
                break;
            }
            case 2: {
                fsj fsj8;
                boolean bl3 = mbp2.lHF;
                kcj kcj2 = mbp2.lHD;
                fsj fsj9 = fsj8 = sFVector3 != null ? new fsj(hip.cb(sFVector3)) : new fsj("Unknown");
                if (kcj2 == null || kcj2.IW == null) {
                    if (bl3) {
                        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER, hbe2, fsj8);
                        this.f(n2, sFVector3);
                        break;
                    }
                    this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER_LOOTABLE, hbe2, fsj8);
                    break;
                }
                if (hsj.bvJ().isDescendant(kcj2.NG, lft.kYd)) {
                    if (bl3) {
                        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_BY_MONSTER, hbe2, lft.Jo(kcj2.NG), fsj8);
                        this.f(n2, sFVector3);
                        break;
                    }
                    this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_BY_MONSTER_LOOTABLE, hbe2, lft.Jo(kcj2.NG), fsj8);
                    break;
                }
                SFGUID sFGUID = bvd.dO(kcj2.IW);
                gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
                gmi2.j(this.hIA);
                this.MessageDelegator.w(gmi2);
                this.hIv.put(this.hIA, n2);
                ++this.hIA;
                if (!bl3) {
                    this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER_LOOTABLE, hbe2, fsj8);
                    break;
                }
                this.f(n2, sFVector3);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER, hbe2, fsj8);
                break;
            }
            case 4: {
                this.f(n2, sFVector3);
            }
        }
    }

    private void a(mbt mbt2) {
        if (mbt2.gcv != 1) {
            this.xB(mbt2.lHA);
        }
    }

    private void bjU() {
        if (this.hIp == null) {
            dkh.c(5, "SFPersonalDeployableObjectManager", "notifyDeployPositionFound() ERROR ERROR!");
            assert (false);
            return;
        }
        iwp iwp2 = (iwp)hsj.bvW().get(this.hIp.ahJ);
        if (iwp2 == null) {
            assert (false);
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECTS_NOT_A_DEPLOYABLE_ITEM);
            if (lft.MA(this.hIp.ahJ)) {
                this.bjV();
                this.epW = null;
                this.hIt = null;
                this.hIs = -1;
            }
            this.hIp = null;
            return;
        }
        if (iwp2.bKV()) {
            if (lft.MA(this.hIp.ahJ)) {
                dkh.c(5, "SFPersonalDeployableObjectManager", "notifyDeployPositionFound() You can not send a message to global manager for a ship strong box!");
                this.bjV();
                this.epW = null;
                this.hIt = null;
                this.hIs = -1;
                assert (false);
                return;
            }
            kwu kwu2 = (kwu)this.MessageDelegator.a(26369, this.getGUID(), bvd.cZu);
            kwu2.ahJ = this.hIp.ahJ;
            kwu2.kOx = this.hIq;
            this.MessageDelegator.w(kwu2);
            return;
        }
        if (!this.b(iwp2)) {
            if (lft.MA(this.hIp.ahJ)) {
                this.bjV();
                this.epW = null;
                this.hIt = null;
                this.hIs = -1;
            }
            this.hIp = null;
            return;
        }
        this.hIp = null;
        this.a(iwp2);
    }

    private void a(iwp iwp2) {
        if (this.hIq == null && !lft.MB(iwp2.br())) {
            assert (false);
            return;
        }
        this.xA(iwp2.br());
        if (!lft.MB(iwp2.br())) {
            this.hIw.a(iwp2, this.hIq, this.hIr, this.gT.getGUID());
        } else {
            this.bjW();
        }
    }

    private void xA(int n2) {
        if (lft.JT(n2) || lft.JZ(n2)) {
            dkh.c(5, "SFPersonalDeployableObjectManager", "increaseDeployableResourceCounter() Lootable object :" + hsj.bvJ().getName(n2));
            assert (false);
            return;
        }
        if (lft.MB(n2)) {
            return;
        }
        lth lth2 = (lth)this.hIu.get(n2);
        if (lth2 == null) {
            lth2 = new lth(0);
            this.hIu.put(n2, lth2);
        }
        lth2.setValue(lth2.intValue() + 1);
    }

    private void xB(int n2) {
        if (lft.JT(n2) || lft.JZ(n2)) {
            dkh.c(5, "SFPersonalDeployableObjectManager", "decreaseDeployableResourceCounter() Lootable object :" + hsj.bvJ().getName(n2));
            assert (false);
            return;
        }
        if (lft.MB(n2)) {
            return;
        }
        lth lth2 = (lth)this.hIu.get(n2);
        if (lth2 == null) {
            assert (false);
            return;
        }
        lth2.setValue(lth2.intValue() - 1);
        if (lth2.intValue() < 0) {
            assert (false);
            lth2.setValue(0);
        }
    }

    private void a(gmo gmo2) {
        assert (gmo2.cW != 0);
        if (this.hIp == null) {
            assert (false);
            assert (this.hIt == null);
            if (this.hIt != null) {
                this.bjV();
                this.epW = null;
                this.hIt = null;
                this.hIs = -1;
            }
            return;
        }
        iwp iwp2 = (iwp)hsj.bvW().get(this.hIp.ahJ);
        if (iwp2 == null) {
            assert (false);
            this.hIp = null;
            return;
        }
        switch (gmo2.cW) {
            case 0: 
            case 1: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECTS_TOO_MANY_OBJECTS_IN_AREA, lft.Jo(iwp2.br()));
                this.hIp = null;
                return;
            }
        }
        assert (gmo2.cW == 3);
        if (!this.bjT()) {
            this.e(this.hIp.ahJ, this.hIq);
            this.hIp = null;
            return;
        }
        if (!this.b(iwp2)) {
            this.e(this.hIp.ahJ, this.hIq);
            this.hIp = null;
            return;
        }
        this.hIp = null;
        this.a(iwp2);
    }

    private void bjV() {
        mbr mbr2 = (mbr)this.MessageDelegator.a(3075, this.getGUID(), this.hIt);
        mbr2.jse = true;
        mbr2.FO = 1;
        this.MessageDelegator.w(mbr2);
    }

    private void bjW() {
        if (this.hIt == null) {
            dkh.c(5, "SFPersonalDeployableObjectManager", "sendShipStrongBoxCreateRequestMessage() BoatOwnerGUID is null.");
            assert (false);
            return;
        }
        if (this.hIs == -1) {
            dkh.c(5, "SFPersonalDeployableObjectManager", "sendShipStrongBoxCreateRequestMessage() Unknown Resource Type.");
            assert (false);
            return;
        }
        mcc mcc2 = (mcc)this.MessageDelegator.a(3077, this.getGUID(), this.hIt);
        mcc2.lHA = this.hIs;
        mcc2.lJG = this.gT.getGUID();
        this.MessageDelegator.w(mcc2);
    }

    private void a(aem aem2) {
        Integer n2 = (Integer)this.hIv.remove(aem2.ac());
        if (n2 == null) {
            assert (false);
            return;
        }
        if (aem2.nu() != null) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_BY_CLAN_PLAYER, lft.Jo(n2), new fsj(aem2.us() + " " + aem2.ut()), SFClanAccessLevelType.getClanAccessLevelTypeFromType(aem2.uB()), new fsj(aem2.oP()));
        } else {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_BY_PLAYER, lft.Jo(n2), new fsj(aem2.us() + " " + aem2.ut()));
        }
    }

    private void e(int n2, SFVector3 sFVector3) {
        assert (n2 > 0);
        assert (sFVector3 != null);
        lwj lwj2 = (lwj)this.MessageDelegator.a(26371, this.getGUID(), bvd.cZu);
        lwj2.ahJ = n2;
        lwj2.kOx = sFVector3;
        this.MessageDelegator.w(lwj2);
    }

    private boolean b(iwp iwp2) {
        return this.gT.bQR().eR().rK().ccY().aU(iwp2.bKT(), 1);
    }

    public void a(gcu gcu2, kcj kcj2, boolean bl2) {
        if (kcj2 == null || kcj2.IW == null) {
            fsj fsj2 = gcu2.bu() != null && gcu2.bu().Js() != null ? new fsj(hip.cb(gcu2.bu().Js())) : new fsj("Unknown");
            if (bl2) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER, lft.Jo(gcu2.br()), fsj2);
            } else if (lft.JS(gcu2.br())) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER_LOOTABLE, lft.Jo(gcu2.br()), fsj2);
            }
            if (!lft.JS(gcu2.br()) || bl2) {
                this.f(gcu2.br(), gcu2.bu().getPosition());
            }
            return;
        }
        if (hsj.bvJ().isDescendant(kcj2.NG, lft.kYd)) {
            if (bl2) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_BY_MONSTER, lft.Jo(gcu2.br()), lft.Jo(kcj2.NG));
            } else if (lft.JS(gcu2.br())) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_BY_MONSTER_LOOTABLE, lft.Jo(gcu2.br()), lft.Jo(kcj2.NG));
            }
            if (!lft.JS(gcu2.br()) || bl2) {
                this.f(gcu2.br(), gcu2.bu().getPosition());
            }
            return;
        }
        SFGUID sFGUID = bvd.dO(kcj2.IW);
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
        gmi2.j(this.hIA);
        this.MessageDelegator.w(gmi2);
        this.hIv.put(this.hIA, gcu2.br());
        ++this.hIA;
        if (!lft.JS(gcu2.br()) || bl2) {
            this.f(gcu2.br(), gcu2.bu().getPosition());
        }
        if (lft.JS(gcu2.br()) && !bl2) {
            fsj fsj3 = gcu2.bu() != null && gcu2.bu().Js() != null ? new fsj(hip.cb(gcu2.bu().Js())) : new fsj("Unknown");
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER_LOOTABLE, lft.Jo(gcu2.br()), fsj3);
        }
    }

    public void c(gcu gcu2, boolean bl2) {
        if (gcu2 == null) {
            dkh.c(5, "SFPersonalDeployableObjectManager", "notifyObjectTimedOut() PO == NULL");
            assert (false);
            return;
        }
        if (bl2) {
            this.f(gcu2.br(), gcu2.bu().getPosition());
        }
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_TIMED_OUT, lft.Jo(gcu2.br()));
    }

    public void f(int n2, SFVector3 sFVector3) {
        if (lft.JT(n2)) {
            n2 = lft.JV(n2);
        } else if (lft.JZ(n2)) {
            n2 = lft.Kb(n2);
        }
        iwp iwp2 = (iwp)hsj.bvX().get(n2);
        if (iwp2 == null) {
            assert (false);
            return;
        }
        if (iwp2.bKV()) {
            if (lft.JX(iwp2.bKT()) || lft.JY(iwp2.bKT())) {
                assert (false);
            } else if (sFVector3 != null) {
                this.e(iwp2.bKT(), sFVector3);
            } else assert (false) : "Position is null for Item " + iwp2.br();
        }
        this.xB(iwp2.br());
    }

    public final jis cE() {
        return this.gT;
    }
}

