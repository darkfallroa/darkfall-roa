// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bov
extends cgf {
    private final bnl lwd;
    private bok lwe = null;
    private bot lwf = null;
    protected boolean lwg = false;
    private int dah = 1;
    private static final int lwh = 1;
    private static final int lwi = 2;
    private static final int lwj = 3;
    protected static final int lwk = 1;
    protected static final int lwl = 2;
    public static double lwm = 14400.0;
    public static double lwn = 7200.0;
    public static double lwo = 86400.0;
    public static final double lwp = 1.0;
    public static final double lwq = 3600.0;
    public static final double lwr = 7200.0;
    public static final double lws = 3600.0;
    public static final double lwt = 79200.0;
    public static final double lwu = 0.5;
    public static final boolean lwv = false;
    public static int lww = 3;
    public static float lwx = 100.0f;
    public static float lwy = 750.0f;
    private double lwz = -3.14496E7;
    public static final int lxa = 20000;
    private boolean lxb = false;
    private double lxc = 0.0;

    public bov(bnl bnl2) {
        this.lwd = bnl2;
        this.lwe = new bok(this.lwd, this);
        this.lwf = new bot(this.lwd, this);
    }

    @Override
    public void initialize() {
        this.lwe.setGUID(this.MessageDelegator.kbu());
        this.lwf.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lwe);
        this.MessageDelegator.aaa(this.lwf);
        super.initialize();
    }

    public void doTick(SFGameTime sFGameTime) {
        this.lwe.doTick(sFGameTime);
        this.lwf.doTick(sFGameTime);
        if (!this.lxb && SFGamelogicServerStatus.atr().ats()) {
            this.eps();
            this.lxb = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19969: {
                this.lwe.receiveMessage(sFMessageBase);
                break;
            }
            case 19976: {
                this.lwe.receiveMessage(sFMessageBase);
                break;
            }
            case 19971: {
                this.lwf.receiveMessage(sFMessageBase);
                break;
            }
            case 19973: {
                this.lwe.receiveMessage(sFMessageBase);
                this.lwf.receiveMessage(sFMessageBase);
                break;
            }
            case 19974: {
                this.lwe.receiveMessage(sFMessageBase);
                this.lwf.receiveMessage(sFMessageBase);
                break;
            }
            case 19977: {
                this.lwf.receiveMessage(sFMessageBase);
                break;
            }
            case 19981: 
            case 19983: {
                this.lwe.receiveMessage(sFMessageBase);
                break;
            }
            case 19980: {
                this.lwe.receiveMessage(sFMessageBase);
                break;
            }
            case 19985: {
                this.lwf.receiveMessage(sFMessageBase);
                break;
            }
            case 19986: 
            case 19987: 
            case 19988: {
                this.lwf.receiveMessage(sFMessageBase);
                break;
            }
            case 19989: {
                this.lwe.receiveMessage(sFMessageBase);
                break;
            }
            case 19993: {
                this.lwf.receiveMessage(sFMessageBase);
                break;
            }
            case 17417: 
            case 17428: 
            case 17430: {
                this.lwe.receiveMessage(sFMessageBase);
                break;
            }
            case 19991: {
                this.lwf.receiveMessage(sFMessageBase);
                break;
            }
            case 19992: {
                this.lwe.receiveMessage(sFMessageBase);
                break;
            }
            case 7179: {
                this.lwe.receiveMessage(sFMessageBase);
                break;
            }
            case 19994: {
                if (!this.ejz()) {
                    ffn ffn2 = (ffn)this.MessageDelegator.aap(19995, this.GUID, sFMessageBase.aej());
                    ffn2.cib(1);
                    this.MessageDelegator.abd(ffn2);
                    break;
                }
                if (this.lwe.ejz()) {
                    this.lwe.receiveMessage(sFMessageBase);
                }
                if (!this.lwf.ejz()) break;
                this.lwf.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected void aap(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        exw exw2 = (exw)this.MessageDelegator.aap(18698, this.getGUID(), sFGUID);
        exw2.ahp(this.lwd.getGUID());
        exw2.aig(bl);
        this.MessageDelegator.abd(exw2);
    }

    protected void aaq(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        evk evk2 = (evk)this.MessageDelegator.aap(18732, this.getGUID(), sFGUID);
        evk2.esz = this.lwd.getGUID();
        evk2.ageg = bl;
        this.MessageDelegator.abd(evk2);
    }

    protected void aaa(SFGUID sFGUID, bnv bnv2, boolean bl) {
        assert (sFGUID != null);
        assert (bnv2 != null);
        fgu fgu2 = (fgu)this.MessageDelegator.aap(19978, this.lwd.getGUID(), sFGUID);
        fgu2.ahiv = bl;
        SFGUID sFGUID2 = net.aal(net.bpbp, bnv2.axt(), bnv2.ego().getObjectSpaceGUID());
        SFGUID[] sFGUIDArray = new SFGUID[]{sFGUID2};
        fgu2.ahiw = sFGUIDArray;
        this.MessageDelegator.abd(fgu2);
    }

    protected void aar(SFGUID sFGUID, boolean bl) {
        Object object2;
        if (sFGUID == null) {
            return;
        }
        ArrayList arrayList = ner.dwb(this.lwd.een());
        for (Object object2 : this.lwd.efb().values()) {
            if (!((bnv)object2).bla()) continue;
            SFGUID sFGUID2 = net.aal(net.bpbp, ((bnv)object2).axt(), ((bnv)object2).ego().getObjectSpaceGUID());
            arrayList.add(sFGUID2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[arrayList.size()];
        arrayList.toArray(sFGUIDArray);
        object2 = (fgu)this.MessageDelegator.aap(19978, this.lwd.getGUID(), sFGUID);
        ((fgu)object2).ahiv = bl;
        ((fgu)object2).ahiw = sFGUIDArray;
        this.MessageDelegator.abd((SFMessageBase)object2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aah((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aah(man man2) {
        switch (man2.qqw()) {
            case 1: {
                if (man2.qrc() == null) {
                    nhv.aav(5, "SFClanConquestManager", String.valueOf(this.getGUID()) + " handleMiddlewareSQLResultMessage(): Store wager SQLResult is null");
                    this.awn(-1);
                    assert (false);
                    return;
                }
                noo noo2 = man2.qrc();
                if (noo2.lrj() != 0) {
                    this.awn(noo2.lrj());
                    return;
                }
                if (noo2.sqm() != 1) {
                    nhv.aav(5, "SFClanConquestManager", String.valueOf(this.getGUID()) + " handleMiddlewareSQLResultMessage(): Store wager rows affected: " + noo2.sqm());
                    this.awn(-1);
                    return;
                }
                this.awn(0);
                break;
            }
            case 2: {
                if (man2.qrc() == null) {
                    nhv.aav(5, "SFClanConquestManager", String.valueOf(this.getGUID()) + " handleMiddlewareSQLResultMessage(): Remove wager SQLResult is null");
                    this.aae(false, -1);
                    assert (false);
                    return;
                }
                noo noo3 = man2.qrc();
                if (noo3.lrj() != 0) {
                    this.aae(false, noo3.lrj());
                    return;
                }
                if (noo3.sqm() == 0) {
                    this.aae(false, 0);
                    break;
                }
                if (noo3.sqm() == 1) {
                    this.aae(true, 0);
                    break;
                }
                nhv.aav(5, "SFClanConquestManager", String.valueOf(this.getGUID()) + " handleMiddlewareSQLResultMessage(): Remove wager rows affected: " + noo3.sqm());
                this.aae(true, -1);
                break;
            }
            case 3: {
                if (man2.qrc() == null) {
                    nhv.aav(5, "SFClanConquestManager", String.valueOf(this.getGUID()) + " handleMiddlewareSQLResultMessage(): Fetch wager SQLResult is null");
                    this.acj(0, -1);
                    assert (false);
                    return;
                }
                noo noo4 = man2.qrc();
                if (noo4.lrj() != 0) {
                    this.acj(0, noo4.lrj());
                    return;
                }
                if (noo4.sql() == null) {
                    nhv.aav(5, "SFClanConquestManager", String.valueOf(this.getGUID()) + " handleMiddlewareSQLResultMessage(): Fetch wager SQLResult has no rows");
                    this.acj(0, -1);
                    return;
                }
                if (noo4.sqk() == null) {
                    nhv.aav(5, "SFClanConquestManager", String.valueOf(this.getGUID()) + " handleMiddlewareSQLResultMessage(): Fetch wager SQLResult has no columns");
                    this.acj(0, -1);
                    return;
                }
                if (noo4.sql().length == 0) {
                    this.acj(0, 0);
                    return;
                }
                if (noo4.sql().length > 1) {
                    nhv.aav(5, "SFClanConquestManager", String.valueOf(this.getGUID()) + " handleMiddlewareSQLResultMessage(): Fetch wager SQLResult has multiple rows: " + noo4.sql().length);
                    this.acj(0, -1);
                    return;
                }
                if (noo4.sqk()[0].getType() != 0) {
                    nhv.aav(5, "SFClanConquestManager", "handleMiddlewareSQLResultMessage(): Fetch wager SQLResult has incorrect column types: " + noo4.sqk()[0].getType());
                    this.acj(0, -1);
                    return;
                }
                nom nom2 = (nom)noo4.sql()[0].sqn()[0];
                this.acj(nom2.getValue(), 0);
            }
        }
    }

    protected final void awm(int n) {
        String string = "REPLACE INTO clan_wager(GameID, WorldID, ClanID, Amount, TS) VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + this.lwd.getGUID().getGUID() + ", " + n + ", NOW())";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), net.bovo);
        mam2.blg("Darkfall");
        mam2.dmf(1);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    protected final void epr() {
        String string = "DELETE FROM clan_wager WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND ClanID = " + this.lwd.getGUID().getGUID();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), net.bovo);
        mam2.blg("Darkfall");
        mam2.dmf(2);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    protected final void eps() {
        String string = "SELECT Amount, TS from clan_wager WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND ClanID=" + this.lwd.getGUID().getGUID();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), net.bovo);
        mam2.blg("Darkfall_Read");
        mam2.dmf(3);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private final void awn(int n) {
        if (n != 0) {
            nhv.aav(5, "SFClanConquestManager", "wagerStored() ClanGUID: " + String.valueOf(this.lwd.getGUID()) + "ErrorCode: " + n);
        }
    }

    private final void aae(boolean bl, int n) {
        if (n != 0) {
            nhv.aav(5, "SFClanConquestManager", "wagerRemoved() ClanGUID: " + String.valueOf(this.lwd.getGUID()) + "ErrorCode: " + n);
        }
    }

    private final void acj(int n, int n2) {
        if (n2 == 0 && n > 0) {
            this.epr();
            this.lwd.acc(SFResourceConstants.ukv, n);
            cei[] ceiArray = new cei[]{new cei(SFResourceConstants.ukv, n, true)};
            gta gta2 = (gta)this.MessageDelegator.aap(3585, this.getGUID(), net.bpgk);
            gta2.esz = this.lwd.getGUID();
            gta2.ObjectType = 4;
            gta2.zdi = ceiArray;
            gta2.esz = this.lwd.getGUID();
            this.MessageDelegator.abd(gta2);
        }
        if (n2 != 0) {
            nhv.aav(5, "SFClanConquestManager", "wagerFetched() ClanGUID: " + String.valueOf(this.lwd.getGUID()) + "ErrorCode: " + n2);
        }
    }

    public void aky(SFGUID sFGUID) {
        this.lwe.aky(sFGUID);
    }

    public void akx(SFGUID sFGUID) {
        this.lwf.akx(sFGUID);
    }

    public static void adh(double d) {
        lwm = d;
    }

    public static double ept() {
        return lwn;
    }

    public static void adi(double d) {
        lwn = d;
    }

    public void aaa(bnv bnv2) {
        this.lwe.aaa(bnv2);
        this.lwf.aaa(bnv2);
    }

    public void aab(bnv bnv2) {
        this.lwe.aab(bnv2);
        this.lwf.aab(bnv2);
    }

    public void aae(bnv bnv2) {
        this.lwe.aae(bnv2);
        this.lwf.aae(bnv2);
    }

    public void amn(SFGUID sFGUID) {
        this.lwe.amn(sFGUID);
        this.lwf.amn(sFGUID);
    }

    public void ehj() {
        this.lwe.ehj();
        this.lwf.ehj();
    }

    protected boolean ejz() {
        return this.lwe.ejz() || this.lwf.ejz();
    }

    public boolean ang(SFGUID sFGUID) {
        boolean bl = false;
        for (SFGUID sFGUID2 : this.lwd.eey().eie()) {
            if (!sFGUID2.equals(sFGUID)) continue;
            bl = true;
            break;
        }
        return bl && (this.lwe.eiw() || this.lwf.amr(sFGUID));
    }

    public final double epu() {
        return this.lwz;
    }

    public final void adj(double d) {
        this.lwz = d;
    }

    public final double epv() {
        return this.lxc;
    }

    public final void adk(double d) {
        this.lxc = d;
    }

    public void aab(mbb mbb2) {
        if (SFDarkfallConfig.sah()) {
            return;
        }
        if (!(mbb2 instanceof mbs)) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lwd, "fillInPersistenceData", "New system persistence storage object detected!");
            assert (false);
            return;
        }
        this.lwe.aab((mbs)mbb2);
    }

    public boolean amp(SFGUID sFGUID) {
        return this.lwe.amp(sFGUID) || this.lwf.amp(sFGUID);
    }
}

