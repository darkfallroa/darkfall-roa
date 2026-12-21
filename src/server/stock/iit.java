// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class iit
extends esw {
    private final asd jM;
    private jgg iTg = null;
    private aez iTh = null;
    protected boolean iTi = false;
    private int jV = 1;
    private static final int iTj = 1;
    private static final int iTk = 2;
    private static final int iTl = 3;
    protected static final int iTm = 1;
    protected static final int iTn = 2;
    public static double iTo = 14400.0;
    public static double iTp = 7200.0;
    public static double iTq = 86400.0;
    public static final double iTr = 1.0;
    public static final double iTs = 3600.0;
    public static final double iTt = 7200.0;
    public static final double iTu = 3600.0;
    public static final double iTv = 79200.0;
    public static final double iTw = 0.5;
    public static final boolean iTx = false;
    public static int iTy = 3;
    public static float iTz = 100.0f;
    public static float iTA = 750.0f;
    private double iTB = -3.14496E7;
    public static final int iTC = 20000;
    private boolean iTD = false;
    private double iTE = 0.0;

    public iit(asd asd2) {
        this.jM = asd2;
        this.iTg = new jgg(this.jM, this);
        this.iTh = new aez(this.jM, this);
    }

    @Override
    public void initialize() {
        this.iTg.setGUID(this.MessageDelegator.DT());
        this.iTh.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.iTg);
        this.MessageDelegator.a(this.iTh);
        super.initialize();
    }

    public void doTick(SFGameTime sFGameTime) {
        this.iTg.doTick(sFGameTime);
        this.iTh.doTick(sFGameTime);
        if (!this.iTD && ezt.aLm().aLn()) {
            this.bEU();
            this.iTD = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19969: {
                this.iTg.receiveMessage(sFMessageBase);
                break;
            }
            case 19976: {
                this.iTg.receiveMessage(sFMessageBase);
                break;
            }
            case 19971: {
                this.iTh.receiveMessage(sFMessageBase);
                break;
            }
            case 19973: {
                this.iTg.receiveMessage(sFMessageBase);
                this.iTh.receiveMessage(sFMessageBase);
                break;
            }
            case 19974: {
                this.iTg.receiveMessage(sFMessageBase);
                this.iTh.receiveMessage(sFMessageBase);
                break;
            }
            case 19977: {
                this.iTh.receiveMessage(sFMessageBase);
                break;
            }
            case 19981: 
            case 19983: {
                this.iTg.receiveMessage(sFMessageBase);
                break;
            }
            case 19980: {
                this.iTg.receiveMessage(sFMessageBase);
                break;
            }
            case 19985: {
                this.iTh.receiveMessage(sFMessageBase);
                break;
            }
            case 19986: 
            case 19987: 
            case 19988: {
                this.iTh.receiveMessage(sFMessageBase);
                break;
            }
            case 19989: {
                this.iTg.receiveMessage(sFMessageBase);
                break;
            }
            case 19993: {
                this.iTh.receiveMessage(sFMessageBase);
                break;
            }
            case 17417: 
            case 17428: 
            case 17430: {
                this.iTg.receiveMessage(sFMessageBase);
                break;
            }
            case 19991: {
                this.iTh.receiveMessage(sFMessageBase);
                break;
            }
            case 19992: {
                this.iTg.receiveMessage(sFMessageBase);
                break;
            }
            case 7179: {
                this.iTg.receiveMessage(sFMessageBase);
                break;
            }
            case 19994: {
                if (!this.uI()) {
                    aju aju2 = (aju)this.MessageDelegator.a(19995, this.GUID, sFMessageBase.cC());
                    aju2.aM(1);
                    this.MessageDelegator.w(aju2);
                    break;
                }
                if (this.iTg.uI()) {
                    this.iTg.receiveMessage(sFMessageBase);
                }
                if (!this.iTh.uI()) break;
                this.iTh.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected void w(SFGUID sFGUID, boolean bl2) {
        assert (sFGUID != null);
        iki iki2 = (iki)this.MessageDelegator.a(18698, this.getGUID(), sFGUID);
        iki2.ai(this.jM.getGUID());
        iki2.cb(bl2);
        this.MessageDelegator.w(iki2);
    }

    protected void x(SFGUID sFGUID, boolean bl2) {
        assert (sFGUID != null);
        cab cab2 = (cab)this.MessageDelegator.a(18732, this.getGUID(), sFGUID);
        cab2.L = this.jM.getGUID();
        cab2.dsm = bl2;
        this.MessageDelegator.w(cab2);
    }

    protected void a(SFGUID sFGUID, bxt bxt2, boolean bl2) {
        assert (sFGUID != null);
        assert (bxt2 != null);
        hho hho2 = (hho)this.MessageDelegator.a(19978, this.jM.getGUID(), sFGUID);
        hho2.hYq = bl2;
        SFGUID sFGUID2 = bvd.f(bvd.cXg, bxt2.uD(), bxt2.YO().getObjectSpaceGUID());
        SFGUID[] sFGUIDArray = new SFGUID[]{sFGUID2};
        hho2.hYr = sFGUIDArray;
        this.MessageDelegator.w(hho2);
    }

    protected void y(SFGUID sFGUID, boolean bl2) {
        Object object2;
        if (sFGUID == null) {
            return;
        }
        ArrayList arrayList = kvs.Il(this.jM.CS());
        for (Object object2 : this.jM.Dc().values()) {
            if (!((bxt)object2).uC()) continue;
            SFGUID sFGUID2 = bvd.f(bvd.cXg, ((bxt)object2).uD(), ((bxt)object2).YO().getObjectSpaceGUID());
            arrayList.add(sFGUID2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[arrayList.size()];
        arrayList.toArray(sFGUIDArray);
        object2 = (hho)this.MessageDelegator.a(19978, this.jM.getGUID(), sFGUID);
        ((hho)object2).hYq = bl2;
        ((hho)object2).hYr = sFGUIDArray;
        this.MessageDelegator.w((SFMessageBase)object2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.j((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void j(ekn ekn2) {
        switch (ekn2.getContext()) {
            case 1: {
                if (ekn2.aDP() == null) {
                    dkh.c(5, "SFClanConquestManager", this.getGUID() + " handleMiddlewareSQLResultMessage(): Store wager SQLResult is null");
                    this.CO(-1);
                    assert (false);
                    return;
                }
                hsy hsy2 = ekn2.aDP();
                if (hsy2.getErrorCode() != 0) {
                    this.CO(hsy2.getErrorCode());
                    return;
                }
                if (hsy2.bxc() != 1) {
                    dkh.c(5, "SFClanConquestManager", this.getGUID() + " handleMiddlewareSQLResultMessage(): Store wager rows affected: " + hsy2.bxc());
                    this.CO(-1);
                    return;
                }
                this.CO(0);
                break;
            }
            case 2: {
                if (ekn2.aDP() == null) {
                    dkh.c(5, "SFClanConquestManager", this.getGUID() + " handleMiddlewareSQLResultMessage(): Remove wager SQLResult is null");
                    this.c(false, -1);
                    assert (false);
                    return;
                }
                hsy hsy3 = ekn2.aDP();
                if (hsy3.getErrorCode() != 0) {
                    this.c(false, hsy3.getErrorCode());
                    return;
                }
                if (hsy3.bxc() == 0) {
                    this.c(false, 0);
                    break;
                }
                if (hsy3.bxc() == 1) {
                    this.c(true, 0);
                    break;
                }
                dkh.c(5, "SFClanConquestManager", this.getGUID() + " handleMiddlewareSQLResultMessage(): Remove wager rows affected: " + hsy3.bxc());
                this.c(true, -1);
                break;
            }
            case 3: {
                if (ekn2.aDP() == null) {
                    dkh.c(5, "SFClanConquestManager", this.getGUID() + " handleMiddlewareSQLResultMessage(): Fetch wager SQLResult is null");
                    this.bE(0, -1);
                    assert (false);
                    return;
                }
                hsy hsy4 = ekn2.aDP();
                if (hsy4.getErrorCode() != 0) {
                    this.bE(0, hsy4.getErrorCode());
                    return;
                }
                if (hsy4.bxb() == null) {
                    dkh.c(5, "SFClanConquestManager", this.getGUID() + " handleMiddlewareSQLResultMessage(): Fetch wager SQLResult has no rows");
                    this.bE(0, -1);
                    return;
                }
                if (hsy4.bxa() == null) {
                    dkh.c(5, "SFClanConquestManager", this.getGUID() + " handleMiddlewareSQLResultMessage(): Fetch wager SQLResult has no columns");
                    this.bE(0, -1);
                    return;
                }
                if (hsy4.bxb().length == 0) {
                    this.bE(0, 0);
                    return;
                }
                if (hsy4.bxb().length > 1) {
                    dkh.c(5, "SFClanConquestManager", this.getGUID() + " handleMiddlewareSQLResultMessage(): Fetch wager SQLResult has multiple rows: " + hsy4.bxb().length);
                    this.bE(0, -1);
                    return;
                }
                if (hsy4.bxa()[0].getType() != 0) {
                    dkh.c(5, "SFClanConquestManager", "handleMiddlewareSQLResultMessage(): Fetch wager SQLResult has incorrect column types: " + hsy4.bxa()[0].getType());
                    this.bE(0, -1);
                    return;
                }
                cwa cwa2 = (cwa)hsy4.bxb()[0].bqM()[0];
                this.bE(cwa2.getValue(), 0);
            }
        }
    }

    protected final void CN(int n2) {
        String string = "REPLACE INTO clan_wager(GameID, WorldID, ClanID, Amount, TS) VALUES(" + hip.bba + ", " + hip.bbb + ", " + this.jM.getGUID().getGUID() + ", " + n2 + ", NOW())";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), bvd.cUx);
        bck2.dw("Darkfall");
        bck2.setContext(1);
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    protected final void bET() {
        String string = "DELETE FROM clan_wager WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND ClanID = " + this.jM.getGUID().getGUID();
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), bvd.cUx);
        bck2.dw("Darkfall");
        bck2.setContext(2);
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    protected final void bEU() {
        String string = "SELECT Amount, TS from clan_wager WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND ClanID=" + this.jM.getGUID().getGUID();
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), bvd.cUx);
        bck2.dw("Darkfall_Read");
        bck2.setContext(3);
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    private final void CO(int n2) {
        if (n2 != 0) {
            dkh.c(5, "SFClanConquestManager", "wagerStored() ClanGUID: " + this.jM.getGUID() + "ErrorCode: " + n2);
        }
    }

    private final void c(boolean bl2, int n2) {
        if (n2 != 0) {
            dkh.c(5, "SFClanConquestManager", "wagerRemoved() ClanGUID: " + this.jM.getGUID() + "ErrorCode: " + n2);
        }
    }

    private final void bE(int n2, int n3) {
        if (n3 == 0 && n2 > 0) {
            this.bET();
            this.jM.y(lft.las, n2);
            jot[] jotArray = new jot[]{new jot(lft.las, n2, true)};
            aaa aaa2 = (aaa)this.MessageDelegator.a(3585, this.getGUID(), bvd.cZm);
            aaa2.L = this.jM.getGUID();
            aaa2.ObjectType = 4;
            aaa2.abF = jotArray;
            aaa2.L = this.jM.getGUID();
            this.MessageDelegator.w(aaa2);
        }
        if (n3 != 0) {
            dkh.c(5, "SFClanConquestManager", "wagerFetched() ClanGUID: " + this.jM.getGUID() + "ErrorCode: " + n3);
        }
    }

    public void bU(SFGUID sFGUID) {
        this.iTg.bU(sFGUID);
    }

    public void bd(SFGUID sFGUID) {
        this.iTh.bd(sFGUID);
    }

    public static void bo(double d2) {
        iTo = d2;
    }

    public static double bEV() {
        return iTp;
    }

    public static void bp(double d2) {
        iTp = d2;
    }

    public void c(bxt bxt2) {
        this.iTg.c(bxt2);
        this.iTh.c(bxt2);
    }

    public void d(bxt bxt2) {
        this.iTg.d(bxt2);
        this.iTh.d(bxt2);
    }

    public void a(bxt bxt2) {
        this.iTg.a(bxt2);
        this.iTh.a(bxt2);
    }

    public void be(SFGUID sFGUID) {
        this.iTg.be(sFGUID);
        this.iTh.be(sFGUID);
    }

    public void ee() {
        this.iTg.ee();
        this.iTh.ee();
    }

    protected boolean uI() {
        return this.iTg.uI() || this.iTh.uI();
    }

    public boolean jX(SFGUID sFGUID) {
        boolean bl2 = false;
        for (SFGUID sFGUID2 : this.jM.Da().Qp()) {
            if (!sFGUID2.equals(sFGUID)) continue;
            bl2 = true;
            break;
        }
        return bl2 && (this.iTg.bPQ() || this.iTh.bf(sFGUID));
    }

    public final double bEW() {
        return this.iTB;
    }

    public final void bq(double d2) {
        this.iTB = d2;
    }

    public final double bEX() {
        return this.iTE;
    }

    public final void br(double d2) {
        this.iTE = d2;
    }

    public void a(lwd lwd2) {
        if (hip.bqA()) {
            return;
        }
        this.iTg.a(lwd2);
    }

    public boolean kl(SFGUID sFGUID) {
        return this.iTg.kl(sFGUID) || this.iTh.kl(sFGUID);
    }
}

