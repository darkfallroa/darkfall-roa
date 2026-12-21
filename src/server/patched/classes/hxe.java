// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class hxe
extends esw
implements cuf,
lct,
lug {
    private htk iDZ = null;
    private htk iEa = null;
    private static final double iEb = 7200.0;
    private static final double iEc = 7200.0;
    private static final double iEd = 60.0;
    private static final double iEe = 1.0;
    private static final float iEf = 10.0f;
    private int iEg = 0;
    private double iEh = 0.0;
    private double iEi = 0.0;
    private double iEj = 0.0;
    private double Kp = 0.0;
    private boolean iEk = false;
    private boolean iEl = false;
    private boolean iEm = false;
    private boolean iEn = false;
    private static final int iEo = 1;
    private static final int iEp = 2;
    private static final int iEq = 3;
    private final jis gT;
    private static final SFVector3 bnO = new SFVector3(0.0, -1.0, 0.0);
    private static final float bnP = 0.5f;
    private static final float bnQ = 1.0f;
    private static final float eS = 0.75f;
    private boolean iEr = false;
    private SFVector3 iEs = null;
    private int iEt = -1;
    private static final int iEu = 1;
    private static final int iEv = 2;
    private static final int iEw = 3;

    public hxe(jis jis2) {
        this.gT = jis2;
    }

    public void doTick(SFGameTime sFGameTime) {
        DfNexusSafety.tick(this);
        this.Y(sFGameTime);
        this.byQ();
    }

    private void Y(SFGameTime sFGameTime) {
        if (this.iEk || this.iEl || this.iEm) {
            return;
        }
        if (this.iDZ != null && this.iEa == null) {
            if (this.iEh + 7200.0 > sFGameTime.TotalTime) {
                return;
            }
            this.c(this.iDZ);
            this.iDZ = null;
            this.iEg = 0;
            this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_ENTRANCE_TIMEOUT, new hbe[]{null});
            return;
        }
        if (this.iDZ != null && this.iEa != null) {
            if (this.iEi + 7200.0 > sFGameTime.TotalTime) {
                return;
            }
            this.c(this.iDZ);
            this.iDZ = null;
            this.c(this.iEa);
            this.iEa = null;
            this.iEg = 0;
            this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_GENERAL_TIMEOUT, new hbe[]{null});
            return;
        }
    }

    private void byQ() {
        if (this.iDZ == null || this.iEa == null) {
            return;
        }
        if (this.Kp + 1.0 > this.MessageDelegator.yx().TotalTime) {
            return;
        }
        double d = this.iEj + 60.0 - this.MessageDelegator.yx().TotalTime;
        if (d < 0.0) {
            d = 0.0;
        } else {
            this.iEr = false;
        }
        if (this.iEr) {
            return;
        }
        String string = null;
        if (d > 0.0) {
            string = "Nexus Entrance[" + (int)Math.ceil(d) + "] (" + this.gT.us() + " " + this.gT.ut() + ")";
        } else {
            string = "Nexus Entrance[ACTIVE] (" + this.gT.us() + " " + this.gT.ut() + ")";
            this.iEr = true;
        }
        this.iDZ.kg(string);
    }

    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        switch (sFMessageBase.caC()) {
            case 24580: {
                return this.a((hws)sFMessageBase, esw2);
            }
        }
        return false;
    }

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

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24578: {
                this.a((hvc)sFMessageBase);
                break;
            }
            case 7982: {
                this.b((dmz)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public boolean byR() {
        if (this.iEk) {
            return false;
        }
        if (this.iDZ != null) {
            return false;
        }
        if (this.iEm) {
            return false;
        }
        if (this.iEn) {
            return false;
        }
        assert (this.iEa == null);
        return this.iEa == null;
    }

    public boolean byS() {
        if (this.iDZ == null) {
            return false;
        }
        if (this.iEl) {
            return false;
        }
        if (this.iEa != null) {
            return false;
        }
        return !this.iEn;
    }

    public void Bn(int n) {
        SFVector3 sFVector3;
        if (!DfNexusSafety.ready(this)) {
            return;
        }
        if (!this.gT.bQJ()) {
            return;
        }
        if (this.gT.bQR() == null) {
            return;
        }
        if (this.gT.bQR().bu() == null) {
            return;
        }
        if (this.gT.bQR().bu().Js() == null) {
            return;
        }
        if (this.gT.bQR().cdd() == null) {
            return;
        }
        if (this.gT.bQR().cdd().LI() == null) {
            return;
        }
        if (this.gT.bQR().cdd().LI().aYH() != 6) {
            return;
        }
        if (this.gT.bQR().cdd().LI().aYG() != 1) {
            return;
        }
        if (this.gT.bQR().cdd().LI().bXJ() != 1) {
            return;
        }
        if (this.gT.bQR().cdd().LI().bXH() != 3) {
            return;
        }
        if (hsj.bvJ().isDescendant(n, lft.lgw)) {
            if (!this.byR()) {
                this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_ALREADY_HAVE_AN_ENTRANCE, new hbe[]{null});
                return;
            }
        } else if (hsj.bvJ().isDescendant(n, lft.lgx)) {
            if (!this.byS()) {
                if (this.iDZ == null) {
                    this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_NEED_ENTRANCE_BEFORE_EXIT, new hbe[]{null});
                } else {
                    this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_ALREADY_HAVE_AN_EXIT, new hbe[]{null});
                }
                return;
            }
            assert (this.iDZ != null);
            sFVector3 = this.iDZ.bu().getPosition();
            sFVector3.subtract(this.gT.bQR().bu().getPosition());
            float f = sFVector3.length();
            if (f < 10.0f) {
                this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_EXIT_TOO_CLOSE, new hbe[]{null});
                return;
            }
        } else {
            assert (false);
            return;
        }
        this.iEt = n;
        sFVector3 = this.gT.bQR().bu().getPosition();
        sFVector3.y += 0.5f;
        this.O(sFVector3);
    }

    private void a(hvc hvc2) {
        if (!DfNexusSafety.created(this, hvc2)) {
            return;
        }
        if (hvc2.ac() == 1) {
            assert (this.iEk);
            this.iEk = false;
            assert (hvc2.iBx != null);
            assert (hvc2.bxP != null);
            this.iDZ = hvc2.iBx;
            assert (this.iEa == null);
            this.b(this.iDZ);
            this.iDZ.vx(lut.lyh);
            this.d(this.iDZ);
            this.iEh = this.MessageDelegator.yx().TotalTime;
        } else if (hvc2.ac() == 3) {
            assert (this.iEm);
            this.iEm = false;
            assert (hvc2.iBx != null);
            assert (this.iDZ == null);
            if (this.iEa == null) {
                this.c(hvc2.iBx);
                return;
            }
            this.iDZ = hvc2.iBx;
            this.iDZ.vx(lut.lyh);
            this.iEj = this.MessageDelegator.yx().TotalTime;
            this.byQ();
            this.b(this.iDZ);
        } else if (hvc2.ac() == 2) {
            assert (this.iEl);
            this.iEl = false;
            assert (hvc2.iBx != null);
            assert (hvc2.bxP != null);
            assert (this.iEa == null);
            if (this.iDZ == null) {
                this.c(hvc2.iBx);
                return;
            }
            this.iEa = hvc2.iBx;
            this.b(this.iEa);
            this.e(this.iEa);
            this.iEa.vx(lut.lyh);
            this.c(this.iDZ);
            this.iEm = true;
            this.b(lft.lgt, 3, this.iDZ.bu().getPosition());
            this.iDZ = null;
            this.iEi = this.MessageDelegator.yx().TotalTime;
        } else assert (false);
    }

    private void b(htk htk2) {
        htk2.c((cuf)this);
        htk2.c((lug)this);
    }

    public void cj(SFVector3 sFVector3) {
        assert (this.byS());
        if (!this.byS()) {
            return;
        }
        this.iEl = true;
        this.b(lft.lgv, 2, sFVector3);
    }

    public void ck(SFVector3 sFVector3) {
        assert (this.byR());
        if (!this.byR()) {
            return;
        }
        this.iEk = true;
        this.b(lft.lgu, 1, sFVector3);
    }

    private void b(int n, int n2, SFVector3 sFVector3) {
        hoa hoa2 = (hoa)this.MessageDelegator.a(24577, this.getGUID(), bvd.cWM);
        hoa2.j(DfNexusSafety.tag(this, n2));
        hoa2.S(n);
        hoa2.setPosition(sFVector3);
        float f = (float)(Math.PI * Math.random());
        hoa2.setRotation(new jei(new SFVector3(0.0f, f, 0.0f)));
        hoa2.ep(true);
        hoa2.eu(null);
        this.MessageDelegator.w((SFMessageBase)hoa2);
    }

    private void c(htk htk2) {
        assert (htk2 != null);
        htk2.vx(lut.lyi);
        bcl bcl2 = (bcl)this.MessageDelegator.a(24579, this.getGUID(), bvd.cWM);
        bcl2.bxO = false;
        bcl2.bxP = htk2.getGUID();
        this.MessageDelegator.w((SFMessageBase)bcl2);
    }

    public boolean b(gcu gcu2, efr efr2) {
        return true;
    }

    public void b(gcu gcu2) {
        if (!(gcu2 instanceof htk)) {
            // empty if block
        }
        htk htk2 = (htk)gcu2;
        fsm fsm2 = (fsm)htk2.iC().bjm();
        SFGUID sFGUID = null;
        if (fsm2.IW != null && !hsj.bvJ().isDescendant(fsm2.NG, lft.kYd)) {
            sFGUID = bvd.dO((SFGUID)fsm2.IW);
        }
        if (htk2 == this.iEa) {
            if (sFGUID != null) {
                gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
                gmi2.j(2);
                this.MessageDelegator.w((SFMessageBase)gmi2);
            } else {
                this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_DESTROYED_EXIT, new hbe[]{null});
            }
            this.c(this.iEa);
            this.iEa = null;
            if (this.iDZ != null) {
                this.c(this.iDZ);
                this.iDZ = null;
            }
        } else if (htk2 == this.iDZ) {
            if (sFGUID != null) {
                gmi gmi3 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
                gmi3.j(3);
                this.MessageDelegator.w((SFMessageBase)gmi3);
            } else {
                this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_DESTROYED_ENTRANCE, new hbe[]{null});
            }
            this.c(this.iDZ);
            this.iDZ = null;
            if (this.iEa != null) {
                this.c(this.iEa);
                this.iEa = null;
            }
        }
        this.iEg = 0;
    }

    public void a(gcu gcu2, efr efr2) {
        if (!(gcu2 instanceof htk)) {
            return;
        }
        if (efr2.getType() != 352) {
            return;
        }
        htk htk2 = (htk)gcu2;
        if (htk2 == this.iDZ) {
            this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_ENTRANCE_ATTACKED, new hbe[]{null});
        } else if (htk2 == this.iEa) {
            this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_EXIT_ATTACKED, new hbe[]{null});
        } else assert (false);
    }

    private boolean a(hws hws2, esw esw2) {
        if (!(esw2 instanceof htk)) {
            assert (false);
            return false;
        }
        htk htk2 = (htk)esw2;
        fbt fbt2 = (fbt)this.MessageDelegator.a(24581, htk2.getGUID(), hws2.cC());
        this.MessageDelegator.a((SFMessageBase)hws2, (SFMessageBase)fbt2);
        if (htk2 != this.iDZ) {
            fbt2.cW = 5;
            fbt fbt3 = fbt2;
            DfNexusSafety.useResult((SFMessageBase)fbt3);
            this.MessageDelegator.w((SFMessageBase)fbt3);
            return true;
        }
        if (this.iDZ == null || this.iEa == null) {
            fbt2.cW = 5;
            fbt fbt4 = fbt2;
            DfNexusSafety.useResult((SFMessageBase)fbt4);
            this.MessageDelegator.w((SFMessageBase)fbt4);
            return true;
        }
        assert (htk2 == this.iDZ);
        if (!this.iDZ.atE()) {
            fbt2.cW = 3;
            fbt fbt5 = fbt2;
            DfNexusSafety.useResult((SFMessageBase)fbt5);
            this.MessageDelegator.w((SFMessageBase)fbt5);
            return true;
        }
        if (this.iEg >= htk2.bxf()) {
            fbt2.cW = 3;
            fbt fbt6 = fbt2;
            DfNexusSafety.useResult((SFMessageBase)fbt6);
            this.MessageDelegator.w((SFMessageBase)fbt6);
            return true;
        }
        if (this.iEj + 60.0 > this.MessageDelegator.yx().TotalTime) {
            fbt2.cW = 1;
            fbt fbt7 = fbt2;
            DfNexusSafety.useResult((SFMessageBase)fbt7);
            this.MessageDelegator.w((SFMessageBase)fbt7);
            return true;
        }
        fbt2.fUx = this.iEa.bu().getPosition();
        fbt2.fUx.y += 1.0f;
        fbt2.cW = 4;
        fbt fbt8 = fbt2;
        DfNexusSafety.useResult((SFMessageBase)fbt8);
        this.MessageDelegator.w((SFMessageBase)fbt8);
        this.b(hws2);
        return true;
    }

    private void b(hws hws2) {
        ++this.iEg;
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), hws2.mD);
        gmi2.j(1);
        this.MessageDelegator.w((SFMessageBase)gmi2);
        this.iEj = this.MessageDelegator.yx().TotalTime;
        if (this.iEg >= this.iDZ.bxf()) {
            this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_REMOVED_MAXIMUM_TELEPORTS_REACHED, new hbe[]{null});
            if (this.iDZ != null) {
                this.c(this.iDZ);
                this.iDZ = null;
            }
            if (this.iEa != null) {
                this.c(this.iEa);
                this.iEa = null;
            }
            this.iEg = 0;
        }
    }

    private void d(htk htk2) {
        String string = "Nexus Entrance (" + this.gT.us() + " " + this.gT.ut() + ")";
        htk2.kg(string);
    }

    private void e(htk htk2) {
        String string = "Nexus Exit (" + this.gT.us() + " " + this.gT.ut() + ")";
        htk2.kg(string);
    }

    private void O(SFVector3 sFVector3) {
        this.iEn = true;
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(2);
        dho2.nS(2);
        dho2.r(sFVector3);
        dho2.Y(bnO);
        dho2.setLength(0.75f);
        this.MessageDelegator.a((jad)dho2);
    }

    private void handleLineContainmentResponse(bpi bpi2) {
        if (bpi2.ResourceTypes == null) {
            this.iEn = false;
            this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        if (bpi2.ResourceTypes.length <= 0) {
            this.iEn = false;
            this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        int n = -1;
        float f = Float.MAX_VALUE;
        for (int i = 0; i < bpi2.ResourceTypes.length; ++i) {
            if (bpi2.ResourceTypes[i] != lft.laB && bpi2.ResourceTypes[i] != lft.lbo && bpi2.ResourceTypes[i] != lft.laC || !(bpi2.cKr[i] < f)) continue;
            f = bpi2.cKr[i];
            n = i;
        }
        if (n < 0) {
            this.iEn = false;
            this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        this.iEs = bpi2.cKs[n];
        kja kja2 = (kja)this.MessageDelegator.a(7981, this.getGUID(), this.gT.getGUID());
        kja2.jse = true;
        kja2.bu = this.iEt;
        kja2.ResourceType = this.iEt;
        kja2.jW = 1;
        DfNexusSafety.reserve(this.gT, kja2, this);
    }

    private void b(dmz dmz2) {
        this.iEn = false;
        if (!dmz2.ewz) {
            this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_COULD_NOT_REMOVE_TELEPORTER_ITEM_FROM_BACKPACK, new hbe[]{null});
            return;
        }
        assert (this.iEt > 0);
        assert (this.iEs != null);
        if (this.iEt == lft.lgq) {
            this.ck(this.iEs);
        } else if (this.iEt == lft.lgr) {
            this.cj(this.iEs);
        } else assert (false);
    }

    private void a(aem aem2) {
        if (aem2.ac() == 1) {
            if (aem2.oP() != null && SFClanAccessLevelType.isValidOrdinal((int)aem2.uB())) {
                this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_PLAYER_CLAN_ACCESS, new hbe[]{SFClanAccessLevelType.getValueByOrdinal((int)aem2.uB()).getAccessLevelNameUtterance(), new fsj(aem2.oP()), new fsj(aem2.us()), new fsj(aem2.ut())});
            } else {
                this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_PLAYER_NONCLAN_ACCESS, new hbe[]{new fsj(aem2.us()), new fsj(aem2.ut())});
            }
        } else if (aem2.ac() == 3) {
            if (aem2.oP() != null && SFClanAccessLevelType.isValidOrdinal((int)aem2.uB())) {
                this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_PLAYER_CLAN_DESTROYED_ENTRANCE, new hbe[]{SFClanAccessLevelType.getValueByOrdinal((int)aem2.uB()).getAccessLevelNameUtterance(), new fsj(aem2.oP()), new fsj(aem2.us()), new fsj(aem2.ut())});
            } else {
                this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_PLAYER_NONCLAN_DESTROYED_ENTRANCE, new hbe[]{new fsj(aem2.us()), new fsj(aem2.ut())});
            }
        } else if (aem2.ac() == 2) {
            if (aem2.oP() != null && SFClanAccessLevelType.isValidOrdinal((int)aem2.uB())) {
                this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_PLAYER_CLAN_DESTROYED_EXIT, new hbe[]{SFClanAccessLevelType.getValueByOrdinal((int)aem2.uB()).getAccessLevelNameUtterance(), new fsj(aem2.oP()), new fsj(aem2.us()), new fsj(aem2.ut())});
            } else {
                this.gT.g(SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_PLAYER_NONCLAN_DESTROYED_EXIT, new hbe[]{new fsj(aem2.us()), new fsj(aem2.ut())});
            }
        } else assert (false);
    }
}

