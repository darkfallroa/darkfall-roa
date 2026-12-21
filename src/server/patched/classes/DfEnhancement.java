// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.loot.LootBoxExchange;
import dfhost.world.WalletTransfer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import spenefett.util.SFGUID;

public final class DfEnhancement {
    private static final Map<beo, Session> sessions = new WeakHashMap<beo, Session>();
    private static final SecureRandom random = new SecureRandom();
    private static final long DURATION = 5500L;
    private static hdl figurineFactory;

    static void register() {
        try {
        }
        catch (Exception exception) {
            throw new IllegalStateException("Mount abilities could not initialize", exception);
        }
        DfChatCommands.register("enhance", "open | select ITEM | roll TOKEN STEPS", "Enhance a carried Bluetail figurine", new String[0], 0, (DfChatCommands.Handler)new /* Unavailable Anonymous Inner Class!! */);
    }

    private static void ui(beo beo2, String string) {
        DfFigurinePlacement.say((Object)beo2, (String)("[enhance-ui] " + string));
    }

    private static long funds(beo beo2, gxu gxu2) {
        long l = DfRoa64Wallet.balance(DfRoa64Wallet.currency(beo2));
        for (Object v : gxu2.ccW().aoX().values()) {
            jyq jyq2 = ((aji)v).xA();
            if (!(jyq2 instanceof buk)) continue;
            buk buk2 = (buk)jyq2;
            if (!"r_Gold".equalsIgnoreCase(hsj.bvJ().getName(buk2.br())) || !gxu2.ccX().ix(buk2.getGUID())) continue;
            l += (long)buk2.eo();
        }
        return l;
    }

    private static void list(beo beo2, gxu gxu2) {
        DfEnhancement.ui(beo2, "begin|" + DfEnhancement.funds(beo2, gxu2));
        for (Object v : gxu2.ccW().aoX().values()) {
            buk buk2;
            int n;
            jyq jyq2 = ((aji)v).xA();
            if (!(jyq2 instanceof buk) || (n = DfEnhancementRules.tier((int)(buk2 = (buk)jyq2).br())) < 0 || buk2.eo() <= 0 || !gxu2.ccX().ix(buk2.getGUID())) continue;
            DfEnhancement.ui(beo2, "item|" + buk2.getGUID().getGUID() + "|" + buk2.br() + "|" + n);
        }
        DfEnhancement.ui(beo2, "ready");
    }

    private static void command(DfChatCommands.Ctx ctx) {
        beo beo2 = DfChatCommands.body(ctx.pso);
        if (beo2 == null) {
            return;
        }
        try {
            gxu gxu2 = DfLootBoxes.inventory(beo2);
            if (gxu2 == null || !beo2.bbg()) {
                throw new IllegalArgumentException("Enhancement is unavailable while dead or outside the world");
            }
            Session session = sessions.get(beo2);
            if (ctx.args.length == 1 && ctx.args[0].equals("status")) {
                DfEnhancement.ui(beo2, "balance|" + DfEnhancement.funds(beo2, gxu2));
                return;
            }
            if (ctx.args.length == 1 && ctx.args[0].equals("open")) {
                if (session != null && session.rolling) {
                    DfEnhancement.ui(beo2, "busy|" + session.token);
                    return;
                }
                DfEnhancement.list(beo2, gxu2);
                return;
            }
            if (ctx.args.length == 2 && (ctx.args[0].equals("select") || ctx.args[0].equals("inspect"))) {
                if (session != null && session.rolling) {
                    throw new IllegalArgumentException("An enhancement is already in progress");
                }
                buk buk2 = DfLootBoxes.owned(gxu2, new SFGUID(Long.parseLong(ctx.args[1])));
                if (!DfLootBoxes.usable(beo2, gxu2, buk2)) {
                    throw new IllegalArgumentException("That item is not available in your backpack");
                }
                if (DfEnhancementRules.bonuses((int)buk2.br()).isEmpty()) {
                    throw new IllegalArgumentException("This item has no enhancements yet");
                }
                Session session2 = new Session(buk2);
                sessions.put(beo2, session2);
                DfEnhancement.ui(beo2, "selected|" + session2.token + "|" + session2.item.getGUID() + "|" + buk2.br() + "|" + session2.tier + "|" + DfEnhancement.funds(beo2, gxu2) + "|" + DfEnhancementRules.bonuses((int)buk2.br()));
                return;
            }
            if (ctx.args.length == 2 && ctx.args[0].equals("cancel")) {
                if (session == null || !session.token.equals(ctx.args[1])) {
                    return;
                }
                if (session.done) {
                    DfEnhancement.ui(beo2, session.receipt);
                    return;
                }
                if (session.rolling) {
                    if (gxu2.ccX().b(session.item, session.lease)) {
                        gxu2.ccX().a(session.item, session.lease);
                    }
                    session.attempt.cancel();
                    session.rolling = false;
                    session.lease = null;
                }
                DfEnhancement.ui(beo2, "cancelled|" + session.token);
                return;
            }
            if (ctx.args.length != 3 || !ctx.args[0].equals("roll") && !ctx.args[0].equals("charge") || session == null || !session.token.equals(ctx.args[1])) {
                throw new IllegalArgumentException("Select the figurine again");
            }
            if (session.done) {
                DfEnhancement.ui(beo2, session.receipt);
                return;
            }
            if (session.rolling) {
                DfEnhancement.ui(beo2, "busy|" + session.token);
                return;
            }
            if (System.currentTimeMillis() > session.expires) {
                throw new IllegalArgumentException("Selection expired; select the figurine again");
            }
            DfEnhancement.start(ctx.pso, beo2, gxu2, session, Integer.parseInt(ctx.args[2]));
        }
        catch (Exception exception) {
            DfEnhancement.ui(beo2, "error|" + String.valueOf(exception.getMessage()).replace('|', ' '));
            HostBridge.hostLog((String)("enhancement refused: " + exception));
        }
    }

    private static void start(final jis jis2, beo beo2, final gxu gxu2, final Session session, int n) throws Exception {
        final int n2 = DfEnhancementRules.cost((int)session.tier, (int)n);
        final int n3 = DfEnhancementRules.chance((int)session.tier, (int)n);
        buk buk2 = DfLootBoxes.owned(gxu2, session.item);
        if (!DfLootBoxes.usable(beo2, gxu2, buk2) || DfEnhancementRules.tier((int)buk2.br()) != session.tier) {
            throw new IllegalArgumentException("The selected figurine is no longer available");
        }
        if (gxu2.ccW().aoX().size() >= 1900) {
            throw new IllegalArgumentException("Make room in your backpack first");
        }
        if (DfEnhancement.funds(beo2, gxu2) < (long)n2) {
            throw new IllegalArgumentException("Not enough usable gold");
        }
        final ajo ajo2 = gxu2.ccX().iA(session.item);
        if (ajo2 == null) {
            throw new IllegalArgumentException("The selected figurine is busy");
        }
        final long l = session.attempt.begin();
        session.lease = ajo2;
        session.rolling = true;
        DfEnhancement.ui(beo2, "started|" + session.token + "|" + 5500L + "|" + n3 + "|" + n2);
        DfChatCommands.later(5500L, new DfChatCommands.Pending(){

            /*
             * WARNING - Removed try catching itself - possible behaviour change.
             */
            void run() throws Exception {
                if (!session.rolling || !session.attempt.claim(l)) {
                    return;
                }
                beo beo2 = DfChatCommands.body(jis2);
                try {
                    if (!gxu2.ccX().b(session.item, ajo2) || !gxu2.ccX().a(session.item, ajo2)) {
                        throw new IllegalStateException("Figurine reservation expired");
                    }
                    if (beo2 == null || DfLootBoxes.inventory(beo2) != gxu2) {
                        throw new IllegalStateException("Disconnected; no gold spent and figurine kept");
                    }
                    buk buk2 = DfLootBoxes.owned(gxu2, session.item);
                    if (!DfLootBoxes.usable(beo2, gxu2, buk2) || DfEnhancementRules.tier((int)buk2.br()) != session.tier) {
                        throw new IllegalStateException("Figurine unavailable; no gold spent");
                    }
                    Class<DfRoa64Wallet> clazz = DfRoa64Wallet.class;
                    synchronized (DfRoa64Wallet.class) {
                        boolean bl = random.nextInt(100) < n3;
                        buk buk3 = bl ? DfEnhancement.reward(beo2, buk2, session.tier + 1) : null;
                        exv exv2 = beo2.getMessageDelegator();
                        gcu gcu2 = bl ? DfEnhancement.createFigurine(buk3, session.tier + 1) : null;
                        DfEnhancement.fund(beo2, gxu2, n2);
                        eme eme2 = DfRoa64Wallet.currency(beo2);
                        long l2 = DfRoa64Wallet.balance(eme2);
                        if (l2 < (long)n2) {
                            throw new IllegalArgumentException("Gold balance changed; no enhancement attempted");
                        }
                        try {
                            DfEnhancement.settle(eme2, l2, n2, bl, (LootBoxExchange.Inventory)new /* Unavailable Anonymous Inner Class!! */);
                        }
                        finally {
                            if (buk3 != null && gxu2.e(buk3.getGUID()) == null) {
                                DfTalismans.discardReward((exv)exv2, (gcu)gcu2);
                            }
                        }
                        session.receipt = "result|" + session.token + "|" + (bl ? 1 : 0) + "|" + (bl ? buk3.getGUID().getGUID() : 0L) + "|" + (bl ? buk3.br() : 0) + "|" + DfEnhancement.funds(beo2, gxu2) + "|" + (bl ? session.tier + 1 : 0);
                        session.done = true;
                        session.rolling = false;
                        DfEnhancement.ui(beo2, session.receipt);
                        DfRoa64Wallet.reply(beo2);
                        HostBridge.hostLog((String)("enhancement receipt=" + session.token + " owner=" + jis2.getGUID().getObjectSpaceGUID() + " item=" + session.item + " tier=" + session.tier + " chance=" + n3 + " cost=" + n2 + " success=" + bl));
                        // ** MonitorExit[var3_4] (shouldn't be in output)
                    }
                }
                catch (Exception exception) {
                    session.rolling = false;
                    session.done = true;
                    session.receipt = "error|" + String.valueOf(exception.getMessage()).replace('|', ' ');
                    if (beo2 != null) {
                        DfEnhancement.ui(beo2, session.receipt);
                    }
                    HostBridge.hostLog((String)("enhancement cancelled: " + exception));
                }
                finally {
                    if (gxu2.ccX().b(session.item, ajo2)) {
                        gxu2.ccX().a(session.item, ajo2);
                    }
                }
                {
                    return;
                }
            }
        });
    }

    static void settle(eme eme2, long l, int n, boolean bl, LootBoxExchange.Inventory inventory) throws Exception {
        WalletTransfer.execute((WalletTransfer.Operation)new /* Unavailable Anonymous Inner Class!! */, (long)l, (long)(l - (long)n));
    }

    private static buk reward(beo beo2, buk buk2, int n) {
        int n2 = hsj.bvJ().getType(DfEnhancementRules.item((int)n));
        if (n2 <= 0) {
            throw new IllegalStateException("Enhanced figurine content is missing");
        }
        buk buk3 = new buk();
        buk3.setGUID(beo2.getMessageDelegator().DT());
        buk3.S(n2);
        buk3.a(((cex)hsj.bvJ().pi(n2)).zr());
        buk3.aa(1);
        efr efr2 = new efr();
        efr2.setType(1104);
        efr2.cL(lft.yb((int)n2));
        buk3.c((dsy)efr2);
        DfEnhancement.figurineAttributes(buk2, buk3, n);
        kof kof2 = DfEnhancement.figurineObject(beo2.getMessageDelegator(), buk2.getGUID());
        if (kof2 instanceof gcu && ((gcu)kof2).br() == buk2.br()) {
            for (int n3 : new int[]{1360, 9472}) {
                dsy dsy2 = ((gcu)kof2).aup().js(n3);
                if (dsy2 == null) continue;
                buk3.c(dsy2.FF());
            }
        }
        return buk3;
    }

    private static kof figurineObject(exv exv2, SFGUID sFGUID) {
        guv guv2 = exv2.aKm();
        return guv2 != null && guv2.bkz() != null ? guv2.bkz().br(sFGUID) : exv2.br(sFGUID);
    }

    private static gcu createFigurine(buk buk2, int n) {
        gcu gcu2;
        if (figurineFactory == null) {
            figurineFactory = new hdl(true);
        }
        if ((gcu2 = figurineFactory.E(buk2.br(), true)) == null || gcu2.br() != buk2.br() || gcu2.isInitialized()) {
            throw new IllegalStateException("Enhanced figurine resource could not be created");
        }
        gcu2.setGUID(buk2.getGUID());
        gcu2.aa(1);
        DfEnhancement.prepareFigurine(gcu2, buk2, n);
        return gcu2;
    }

    static void prepareFigurine(gcu gcu2, buk buk2, int n) {
        if (gcu2.br() != buk2.br() || n <= 0 || n != DfEnhancementRules.tier((int)buk2.br())) {
            throw new IllegalArgumentException("Enhanced figurine identity changed");
        }
        for (int n2 : new int[]{1360, 9472}) {
            dsy dsy2 = buk2.js(n2);
            dsy dsy3 = gcu2.aup().js(n2);
            if (dsy2 == null || dsy3 != null && gcu2.isInitialized()) continue;
            if (dsy3 == null) {
                gcu2.aup().d(dsy2.FE());
                continue;
            }
            dsy3.setValue(dsy2.getValue());
        }
        Object object = DfEnhancementRules.mount((int)n);
        eme eme2 = gcu2.aup().lE(9552);
        if (eme2 == null) {
            eme2 = new eme();
            eme2.setType(9552);
            eme2.ib((String)object);
            gcu2.aup().d((dsy)eme2);
        } else if (!((String)object).equals(eme2.getStringValue())) {
            eme2.ib((String)object);
        }
        if (gcu2.aup().lE(1360) == null) {
            eme eme3 = new eme();
            eme3.setType(1360);
            eme3.ib("Unknown");
            gcu2.aup().d((dsy)eme3);
        }
    }

    static boolean readyToSummon(beo beo2, gxu gxu2, buk buk2) {
        int n = DfEnhancementRules.tier((int)buk2.br());
        if (n <= 0) {
            return true;
        }
        if (!gxu2.ccX().ix(buk2.getGUID())) {
            return false;
        }
        try {
            exv exv2 = beo2.getMessageDelegator();
            kof kof2 = DfEnhancement.figurineObject(exv2, buk2.getGUID());
            if (kof2 == null) {
                gcu gcu2 = DfEnhancement.createFigurine(buk2, n);
                exv2.a((kof)gcu2);
                if (DfEnhancement.figurineObject(exv2, buk2.getGUID()) != gcu2) {
                    throw new IllegalStateException("Enhanced figurine registration failed");
                }
                HostBridge.hostLog((String)("enhancement: restored missing figurine object " + buk2.getGUID() + " tier=" + n));
            } else if (kof2 instanceof gcu) {
                DfEnhancement.prepareFigurine((gcu)kof2, buk2, n);
            } else {
                throw new IllegalStateException("Unexpected figurine object");
            }
            return true;
        }
        catch (Exception exception) {
            HostBridge.hostLog((String)("enhancement: could not restore figurine " + buk2.getGUID() + ": " + exception));
            DfFigurinePlacement.say((Object)beo2, (String)"The figurine could not be prepared. It was not consumed.");
            return false;
        }
    }

    static void figurineAttributes(buk buk2, buk buk3, int n) {
        eme eme2;
        eme eme3 = new eme();
        eme3.setType(9552);
        eme3.ib(DfEnhancementRules.mount((int)n));
        buk3.c((dsy)eme3);
        dsy dsy2 = buk2.js(1360);
        if (dsy2 instanceof eme) {
            buk3.c(dsy2.FF());
        } else {
            eme2 = new eme();
            eme2.setType(1360);
            eme2.ib("Unknown");
            buk3.c((dsy)eme2);
        }
        eme2 = buk2.js(9472);
        if (eme2 instanceof efr) {
            buk3.c(eme2.FF());
        }
    }

    private static void fund(beo beo2, gxu gxu2, int n) throws Exception {
        eme eme2 = DfRoa64Wallet.currency(beo2);
        if (DfEnhancement.funds(beo2, gxu2) < (long)n) {
            throw new IllegalArgumentException("Not enough usable gold");
        }
        for (Object v : new ArrayList(gxu2.ccW().aoX().values())) {
            int n2;
            int n3;
            long l = DfRoa64Wallet.balance(eme2);
            if (l >= (long)n) {
                return;
            }
            jyq jyq2 = ((aji)v).xA();
            if (!(jyq2 instanceof buk)) continue;
            buk buk2 = (buk)jyq2;
            if (!"r_Gold".equalsIgnoreCase(hsj.bvJ().getName(buk2.br())) || !gxu2.ccX().ix(buk2.getGUID()) || (n3 = (int)Math.min((long)(n2 = buk2.eo()), (long)n - l)) <= 0) continue;
            WalletTransfer.execute((WalletTransfer.Operation)new /* Unavailable Anonymous Inner Class!! */, (long)l, (long)(l + (long)n3));
        }
    }

    static float damage(gcu gcu2, float f) {
        return f;
    }

    private DfEnhancement() {
    }

    static /* synthetic */ void access$000(DfChatCommands.Ctx ctx) {
        DfEnhancement.command(ctx);
    }
}

