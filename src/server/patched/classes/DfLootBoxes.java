// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.loot.LootBoxExchange;
import dfhost.loot.LootBoxTable;
import dfhost.loot.LootCaseSessions;
import dfhost.loot.LootCaseTable;
import dfhost.loot.ScratchTickets;
import java.io.File;
import java.security.SecureRandom;
import spenefett.util.SFGUID;

public final class DfLootBoxes {
    private static final SecureRandom rng = new SecureRandom();
    private static LootBoxTable table;
    private static long nextReload;
    private static boolean halted;
    private static LootCaseTable cases;
    private static long nextCases;
    private static final LootCaseSessions sessions;

    public static void register() {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            return;
        }
        DfRoa64Wallet.register();
        DfInstruments.register();
        DfPortableWorkbench.register();
        DfScratchTickets.register();
        DfEnhancement.register();
        DfChatCommands.register("loot", "preview ITEM_GUID | roll TOKEN", "native case opener", new String[0], 0, (DfChatCommands.Handler)new /* Unavailable Anonymous Inner Class!! */);
    }

    private static LootCaseTable prizeTable() throws Exception {
        block4: {
            long l = System.currentTimeMillis();
            if (l >= nextCases) {
                nextCases = l + 5000L;
                String string = System.getProperty("dfhost.lootCases.file");
                String string2 = System.getProperty("dfhost.worldEdit.file");
                File file = string != null ? new File(string) : new File(new File(string2).getAbsoluteFile().getParentFile(), "loot_cases.properties");
                try {
                    cases = LootCaseTable.load((File)file);
                }
                catch (Exception exception) {
                    HostBridge.hostLog((String)("loot-case: invalid table: " + exception));
                    if (cases != null) break block4;
                    throw exception;
                }
            }
        }
        if (cases == null) {
            throw new IllegalStateException("No valid case prize table");
        }
        return cases;
    }

    static void ui(beo beo2, String string) {
        DfFigurinePlacement.say((Object)beo2, (String)("[loot-ui] " + string));
    }

    static buk owned(gxu gxu2, SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (Object v : gxu2.ccW().aoX().values()) {
            jyq jyq2 = ((aji)v).xA();
            if (!(jyq2 instanceof buk) || !jyq2.getGUID().equalsWithoutNodeID(sFGUID)) continue;
            return (buk)jyq2;
        }
        return null;
    }

    static gxu inventory(beo beo2) {
        return beo2.eR() == null ? null : (gxu)beo2.eR().rK();
    }

    static boolean usable(beo beo2, gxu gxu2, buk buk2) {
        keb keb2 = beo2.iH() == null ? null : beo2.iH().LI();
        return !halted && keb2 != null && keb2.isAlive() && buk2 != null && buk2.eo() > 0 && gxu2.ccX().ix(buk2.getGUID());
    }

    static int caseTier(String string) {
        return "r_Loot Box".equals(string) ? 4 : LootBoxTable.tierIndex((String)string);
    }

    static void preview(beo beo2, gxu gxu2, buk buk2) throws Exception {
        if (!DfLootBoxes.usable(beo2, gxu2, buk2)) {
            throw new IllegalArgumentException("This case is unavailable or busy");
        }
        int n = DfLootBoxes.caseTier(hsj.bvJ().getName(buk2.br()));
        if (n < 0) {
            throw new IllegalArgumentException("Select a Loot Box");
        }
        LootCaseSessions.Session session = sessions.open(beo2.Kw().getGUID().getObjectSpaceGUID(), buk2.getGUID().getGUID(), n, n == 4 ? LootCaseTable.rarity((LootBoxTable)DfLootBoxes.settings()) : DfLootBoxes.prizeTable().prizes(n), System.currentTimeMillis());
        for (LootCaseTable.Prize prize : session.prizes) {
            if (hsj.bvJ().getType(prize.resource) > 0) continue;
            throw new IllegalStateException("Missing prize resource: " + prize.resource);
        }
        DfLootBoxes.ui(beo2, "begin|" + session.token + "|" + n + "|" + session.prizes.length + "|" + buk2.br());
        for (int i = 0; i < session.prizes.length; ++i) {
            LootCaseTable.Prize prize = session.prizes[i];
            DfLootBoxes.ui(beo2, "item|" + session.token + "|" + i + "|" + hsj.bvJ().getType(prize.resource) + "|" + prize.quantity + "|" + prize.weight);
        }
        DfLootBoxes.ui(beo2, "ready|" + session.token);
    }

    static void command(DfChatCommands.Ctx ctx) throws Exception {
        beo beo2 = DfChatCommands.body(ctx.pso);
        if (beo2 == null) {
            return;
        }
        try {
            if (ctx.args.length != 2) {
                throw new IllegalArgumentException("Invalid case request");
            }
            gxu gxu2 = DfLootBoxes.inventory(beo2);
            if (gxu2 == null) {
                throw new IllegalStateException("Backpack unavailable");
            }
            if (ctx.args[0].equals("preview")) {
                DfLootBoxes.preview(beo2, gxu2, DfLootBoxes.owned(gxu2, new SFGUID(Long.parseLong(ctx.args[1]))));
                return;
            }
            if (!ctx.args[0].equals("roll") || !ctx.args[1].matches("[0-9a-f]{32}")) {
                throw new IllegalArgumentException("Invalid case request");
            }
            LootCaseSessions.Session session = sessions.get(ctx.pso.getGUID().getObjectSpaceGUID(), ctx.args[1], System.currentTimeMillis());
            if (session.completed) {
                DfLootBoxes.ui(beo2, "spin|" + session.token + "|" + session.choice);
                DfLootBoxes.ui(beo2, "paid|" + session.token);
                return;
            }
            if (session.rolling) {
                DfLootBoxes.ui(beo2, "spin|" + session.token + "|" + session.choice);
                return;
            }
            buk buk2 = DfLootBoxes.owned(gxu2, new SFGUID(session.box));
            if (!DfLootBoxes.usable(beo2, gxu2, buk2) || DfLootBoxes.caseTier(hsj.bvJ().getName(buk2.br())) != session.tier) {
                throw new IllegalArgumentException("The case is no longer available in your backpack");
            }
            if (gxu2.ccW().aoX().size() + 1 > 2000) {
                throw new IllegalArgumentException("Make room in your backpack first");
            }
            gxu gxu3 = gxu2;
            SFGUID sFGUID = buk2.getGUID();
            jis jis2 = ctx.pso;
            ajo ajo2 = gxu2.ccX().iA(sFGUID);
            if (ajo2 == null) {
                throw new IllegalStateException("The case is busy; please try again");
            }
            try {
                sessions.start(session, System.currentTimeMillis());
            }
            catch (Exception exception) {
                gxu2.ccX().a(sFGUID, ajo2);
                throw exception;
            }
            DfLootBoxes.ui(beo2, "spin|" + session.token + "|" + session.choice);
            DfChatCommands.later(10200L, (DfChatCommands.Pending)new /* Unavailable Anonymous Inner Class!! */);
            HostBridge.hostLog((String)("loot-case: reserved=" + session.token + " owner=" + session.owner + " finishAt=" + session.finishAt));
        }
        catch (Exception exception) {
            DfLootBoxes.ui(beo2, "error|" + exception.getMessage().replace('|', ' '));
            HostBridge.hostLog((String)("loot-case: refused: " + exception));
        }
    }

    private static LootBoxTable settings() throws Exception {
        block6: {
            long l = System.currentTimeMillis();
            if (l >= nextReload) {
                nextReload = l + 5000L;
                String string = System.getProperty("dfhost.lootBoxes.file");
                if (string == null) {
                    String string2 = System.getProperty("dfhost.worldEdit.file");
                    if (string2 == null) {
                        throw new IllegalStateException("No instance-local state path");
                    }
                    string = new File(new File(string2).getAbsoluteFile().getParentFile(), "loot_boxes.properties").getPath();
                }
                try {
                    table = LootBoxTable.load((File)new File(string));
                }
                catch (Exception exception) {
                    HostBridge.hostLog((String)("loot-box: configuration rejected: " + exception));
                    if (table != null) break block6;
                    throw exception;
                }
            }
        }
        if (table == null) {
            throw new IllegalStateException("Loot boxes have no valid configuration");
        }
        return table;
    }

    public static ayz onUse(yr yr2, ayz ayz2) {
        buk buk2;
        if (!(ayz2 instanceof ghu) || ayz2.caC() != 9239 || ayz2.SourceObjectGUID == null || !ayz2.SourceObjectGUID.equalsObjectSpace(yr2.GUID)) {
            return ayz2;
        }
        kof kof2 = yr2.MessageDelegator.br(ayz2.SourceObjectGUID);
        if (!(kof2 instanceof beo)) {
            return ayz2;
        }
        beo beo2 = (beo)kof2;
        gxu gxu2 = beo2.eR() == null ? null : (gxu)beo2.eR().rK();
        buk buk3 = buk2 = gxu2 == null ? null : gxu2.e(((ghu)ayz2).hoB);
        if (buk2 == null) {
            return ayz2;
        }
        if (!DfEnhancement.readyToSummon(beo2, gxu2, buk2)) {
            if (ayz2.Cq()) {
                DfTesterToken.reply((yr)yr2, (ayz)ayz2, (boolean)false);
            }
            return null;
        }
        String string = hsj.bvJ().getName(buk2.br());
        int n = ScratchTickets.tier((String)string);
        if (n >= 0) {
            boolean bl = DfScratchTickets.open((beo)beo2, (gxu)gxu2, (buk)buk2, (int)n);
            if (ayz2.Cq()) {
                DfTesterToken.reply((yr)yr2, (ayz)ayz2, (boolean)bl);
            }
            return null;
        }
        if (!"r_Loot Box".equals(string) && LootBoxTable.tierIndex((String)string) < 0) {
            return ayz2;
        }
        boolean bl = false;
        try {
            bl = DfLootBoxes.use(yr2, beo2, gxu2, buk2, string);
        }
        catch (Exception exception) {
            HostBridge.hostLog((String)("loot-box: use failed item=" + buk2.getGUID() + " " + exception));
            DfFigurinePlacement.say((Object)beo2, (String)"The loot box could not open. Its contents were not awarded. Please try again later.");
        }
        if (ayz2.Cq()) {
            DfTesterToken.reply((yr)yr2, (ayz)ayz2, (boolean)bl);
        }
        return null;
    }

    static boolean use(yr yr2, beo beo2, gxu gxu2, buk buk2, String string) throws Exception {
        keb keb2;
        keb keb3 = keb2 = beo2.iH() == null ? null : beo2.iH().LI();
        if (halted || beo2.Kw() == null || keb2 == null || !keb2.isAlive() || buk2.eo() < 1 || !gxu2.ccX().ix(buk2.getGUID())) {
            DfFigurinePlacement.say((Object)beo2, (String)"You cannot open this loot box right now. It has not been consumed.");
            return false;
        }
        DfLootBoxes.preview(beo2, gxu2, buk2);
        return true;
    }

    static boolean exchange(beo beo2, gxu gxu2, buk buk2, LootBoxTable.Reward[] rewardArray) throws Exception {
        return DfLootBoxes.exchange(beo2, gxu2, buk2, rewardArray, 1);
    }

    static boolean exchange(beo beo2, gxu gxu2, buk buk2, LootBoxTable.Reward[] rewardArray, int n) throws Exception {
        int n2;
        int n3;
        buk[] bukArray = new buk[rewardArray.length];
        gcu[] gcuArray = new gcu[rewardArray.length];
        exv exv2 = beo2.getMessageDelegator();
        for (n3 = 0; n3 < bukArray.length; ++n3) {
            n2 = hsj.bvJ().getType(rewardArray[n3].resource);
            if (n2 <= 0) {
                throw new IllegalStateException("Missing reward resource: " + rewardArray[n3].resource);
            }
            bukArray[n3] = new buk();
            bukArray[n3].setGUID(beo2.getMessageDelegator().DT());
            bukArray[n3].S(n2);
            bukArray[n3].a(((cex)hsj.bvJ().pi(n2)).zr());
            bukArray[n3].aa(rewardArray[n3].quantity);
            efr efr2 = new efr();
            efr2.setType(1104);
            efr2.cL(DfTalismans.unitWeight((int)n2) * (float)rewardArray[n3].quantity);
            bukArray[n3].c((dsy)efr2);
            DfTalismans.prepare((jyq)bukArray[n3]);
            gcuArray[n3] = DfTalismans.rewardPhysical((buk)bukArray[n3]);
        }
        n2 = buk2.eo();
        try {
            n3 = LootBoxExchange.execute((LootBoxExchange.Inventory)new /* Unavailable Anonymous Inner Class!! */, (int)bukArray.length) ? 1 : 0;
        }
        catch (IllegalStateException illegalStateException) {
            halted = true;
            throw illegalStateException;
        }
        finally {
            for (int i = 0; i < bukArray.length; ++i) {
                if (gxu2.e(bukArray[i].getGUID()) != null) continue;
                DfTalismans.discardReward((exv)exv2, (gcu)gcuArray[i]);
            }
        }
        if (n3 == 0) {
            return false;
        }
        String string = hsj.bvJ().getName(buk2.br());
        StringBuilder stringBuilder = new StringBuilder("loot-box: consumed=").append(buk2.getGUID()).append(" type=").append(string).append(" owner=").append(beo2.Kw().getGUID().getObjectSpaceGUID());
        for (LootBoxTable.Reward reward : rewardArray) {
            stringBuilder.append(" reward=").append(reward.resource).append('x').append(reward.quantity);
        }
        HostBridge.hostLog((String)stringBuilder.toString());
        return true;
    }

    private DfLootBoxes() {
    }

    static /* synthetic */ LootCaseSessions access$000() {
        return sessions;
    }

    static {
        sessions = new LootCaseSessions();
    }
}

