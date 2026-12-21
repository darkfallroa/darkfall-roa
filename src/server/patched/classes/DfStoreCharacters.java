// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.proxy.Roa64Store;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public final class DfStoreCharacters
extends esw {
    private static final Map<Integer, DfStoreCharacters> services = new HashMap<Integer, DfStoreCharacters>();
    private jis player;
    private Pending pending;
    private int serial;

    static boolean grant(beo beo2, int n) {
        if (n != 30002 && n != 30003) {
            return false;
        }
        gxu gxu2 = DfLootBoxes.inventory(beo2);
        fcv fcv2 = hsj.bvJ().pi(n);
        if (gxu2 == null || !(fcv2 instanceof cex)) {
            return false;
        }
        buk buk2 = new buk();
        buk2.setGUID(beo2.getMessageDelegator().DT());
        buk2.S(n);
        buk2.aa(1);
        buk2.a(((cex)fcv2).zr());
        efr efr2 = new efr();
        efr2.setType(1104);
        efr2.cL(DfTalismans.unitWeight(n));
        buk2.c((dsy)efr2);
        gxu2.x(buk2);
        return gxu2.e(buk2.getGUID()) != null;
    }

    public static void handle(long l, long l2, byte[] byArray) throws Exception {
        SFGUID sFGUID = new SFGUID(l);
        SFGUID sFGUID2 = new SFGUID(l2);
        kof kof2 = jej.gcl.br(new SFGUID(sFGUID2.getNodeID(), sFGUID2.getObjectSpaceGUID(), 50));
        if (!(kof2 instanceof jis) || ((jis)kof2).uD() != sFGUID.getNodeID()) {
            return;
        }
        jis jis2 = (jis)kof2;
        Roa64Store.Envelope envelope = Roa64Store.unwrap(byArray);
        DfStoreCharacters dfStoreCharacters = services.get(sFGUID2.getObjectSpaceGUID());
        if (dfStoreCharacters == null || dfStoreCharacters.player != jis2) {
            dfStoreCharacters = new DfStoreCharacters();
            dfStoreCharacters.player = jis2;
            dfStoreCharacters.setGUID(jis2.getMessageDelegator().DT());
            jis2.getMessageDelegator().a((kof)dfStoreCharacters);
            services.put(sFGUID2.getObjectSpaceGUID(), dfStoreCharacters);
        }
        dfStoreCharacters.begin(l, l2, envelope);
    }

    private static void reply(long l, long l2, int n, boolean bl, String string) {
        HostBridge.routerIfAny().sendFrame(n == 1977 ? 1978 : 1975, l2, l, Roa64Store.reply(bl, string));
    }

    private void begin(long l, long l2, Roa64Store.Envelope envelope) {
        SFCharacterCreatorUtility.SFNameCheckResult sFNameCheckResult;
        keb keb2;
        Roa64Store.Request request = envelope.request;
        if (this.pending != null) {
            DfStoreCharacters.reply(l, l2, request.type, false, "A character change is already being processed. Your token was kept.");
            return;
        }
        beo beo2 = this.player.bQR();
        gxu gxu2 = beo2 == null ? null : DfLootBoxes.inventory(beo2);
        buk buk2 = gxu2 == null ? null : DfLootBoxes.owned(gxu2, new SFGUID(request.token));
        int n = request.type == 1977 ? 30003 : 30002;
        keb keb3 = keb2 = beo2 == null || beo2.iH() == null ? null : beo2.iH().LI();
        if (buk2 == null || buk2.br() != n || buk2.eo() != 1 || keb2 == null || !keb2.isAlive() || keb2.bXY() || beo2.KB() || !gxu2.ccX().ix(buk2.getGUID())) {
            DfStoreCharacters.reply(l, l2, request.type, false, "Keep the matching token in your backpack and use it while alive and out of combat.");
            return;
        }
        if (request.type == 1977) {
            sFNameCheckResult = ehz.a(request.first, request.last, SFPlayerAccessLevelType.PLAYER, new HashSet());
            if (sFNameCheckResult != SFCharacterCreatorUtility.SFNameCheckResult.NameOK) {
                DfStoreCharacters.reply(l, l2, request.type, false, sFNameCheckResult.name() + ". Your token was kept.");
                return;
            }
        } else if (igs.bD(request.race, request.gender) <= 0) {
            DfStoreCharacters.reply(l, l2, request.type, false, "That race is not available. Your token was kept.");
            return;
        }
        if ((sFNameCheckResult = gxu2.ccX().iA(buk2.getGUID())) == null) {
            DfStoreCharacters.reply(l, l2, request.type, false, "The token is busy. Please try again.");
            return;
        }
        Pending pending = new Pending();
        pending.source = l;
        pending.target = l2;
        pending.account = envelope.account;
        pending.request = request;
        pending.item = buk2;
        pending.inventory = gxu2;
        pending.lease = sFNameCheckResult;
        this.pending = pending;
        this.query();
    }

    private void query() {
        Pending pending = this.pending;
        if (pending == null) {
            return;
        }
        pending.context = ++this.serial;
        pending.nextQuery = System.currentTimeMillis() + 5000L;
        Roa64Store.Request request = pending.request;
        SFGUID sFGUID = pending.item.getGUID();
        String string = "CALL roaCharacterService(" + hip.bba + "," + hip.bbb + "," + pending.account + "," + this.player.getGUID().getObjectSpaceGUID() + "," + sFGUID.getObjectSpaceGUID() + "," + sFGUID.getObjectGUID() + "," + (request.type == 1977 ? 1 : 2) + ",'" + request.first + "','" + request.last + "'," + request.race + "," + request.gender + ")";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string);
        bck2.setContext(pending.context);
        this.MessageDelegator.b((SFMiddlewareMessage)bck2);
    }

    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (!(sFMiddlewareMessage instanceof ekn)) {
            super.receiveMiddlewareMessage(sFMiddlewareMessage);
            return;
        }
        ekn ekn2 = (ekn)sFMiddlewareMessage;
        Pending pending = this.pending;
        if (pending == null || ekn2.getContext() != pending.context) {
            return;
        }
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null || hsy2.getErrorCode() != 0 || hsy2.bxb() == null || hsy2.bxb().length != 1) {
            this.release();
            DfStoreCharacters.reply(pending.source, pending.target, pending.request.type, false, "The character change was rejected or could not be saved. Your token was kept.");
            return;
        }
        try {
            czn[] cznArray = hsy2.bxb()[0].bqM();
            if (cznArray == null || cznArray.length != 5) {
                throw new IllegalStateException("Invalid service receipt");
            }
            String string = cznArray[1].toString();
            String string2 = cznArray[2].toString();
            int n = Integer.parseInt(cznArray[3].toString());
            int n2 = Integer.parseInt(cznArray[4].toString());
            beo beo2 = this.player.bQR();
            if (beo2 == null || DfLootBoxes.inventory(beo2) != pending.inventory || !pending.inventory.ccX().b(pending.item.getGUID(), pending.lease)) {
                throw new IllegalStateException("Backpack changed while the service was saving");
            }
            String string3 = this.player.us() + " " + this.player.ut();
            if (pending.request.type == 1977) {
                this.player.bK(string);
                this.player.bL(string2);
                if (beo2.Kx() != null) {
                    beo2.Kx().lY(string + " " + string2);
                }
                if (!string3.equals(string + " " + string2)) {
                    gnw gnw2 = (gnw)this.MessageDelegator.a(16645, new SFGUID(pending.source), new SFGUID(Integer.getInteger("dfhost.gldNode", 101).intValue(), 8, 8));
                    gnw2.FO = 27;
                    gnw2.cV = string3;
                    gnw2.hwi = string + " " + string2;
                    this.MessageDelegator.w((SFMessageBase)gnw2);
                }
            } else {
                this.player.Fm(igs.bD(n, n2));
                this.player.dp(n);
                this.player.dr(n2);
                DfExperience.raceChanged(beo2);
            }
            if (!pending.inventory.ccX().a(pending.item.getGUID(), pending.lease) || !pending.inventory.it(pending.item.getGUID())) {
                throw new IllegalStateException("Token removal will be retried on its next use");
            }
            this.pending = null;
            DfStoreCharacters.reply(pending.source, pending.target, pending.request.type, true, "");
            HostBridge.hostLog("store: character service committed character=" + this.player.getGUID().getObjectSpaceGUID() + " token=" + DfTesterToken.key(pending.item.getGUID()) + " kind=" + pending.request.type);
        }
        catch (Exception exception) {
            this.release();
            DfStoreCharacters.reply(pending.source, pending.target, pending.request.type, false, "The change was saved. Reconnect and use this token once more to finish safely; it cannot apply twice.");
            HostBridge.hostLog("store: committed service needs reconciliation: " + exception);
        }
    }

    private void release() {
        Pending pending = this.pending;
        this.pending = null;
        if (pending != null && pending.inventory.ccX().b(pending.item.getGUID(), pending.lease)) {
            pending.inventory.ccX().a(pending.item.getGUID(), pending.lease);
        }
    }

    public static void tick() {
        Iterator<Map.Entry<Integer, DfStoreCharacters>> iterator = services.entrySet().iterator();
        while (iterator.hasNext()) {
            DfStoreCharacters dfStoreCharacters = iterator.next().getValue();
            if (jej.gcl.br(dfStoreCharacters.player.getGUID()) != dfStoreCharacters.player) {
                dfStoreCharacters.release();
                dfStoreCharacters.selfDestruct();
                iterator.remove();
                continue;
            }
            if (dfStoreCharacters.pending == null || System.currentTimeMillis() < dfStoreCharacters.pending.nextQuery) continue;
            dfStoreCharacters.query();
        }
    }

    public void cleanUp() {
        this.release();
        this.player = null;
        super.cleanUp();
    }

    private static final class Pending {
        long source;
        long target;
        long nextQuery;
        int account;
        int context;
        Roa64Store.Request request;
        gxu inventory;
        buk item;
        ajo lease;

        private Pending() {
        }
    }
}

