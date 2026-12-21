// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.world.WalletTransfer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.WeakHashMap;
import spenefett.gamelogic.framework.object.session.SFSessionConstants;
import spenefett.util.SFGUID;

public final class DfRoa64Wallet {
    private static boolean registered;
    private static long nextBankCheck;
    private static final Map<beo, Long> bankErrors;
    public static final int CURRENCY = 4096;
    public static final long MAX = 9000000000000000L;
    private static final int WRIT_SAVE = 9492;
    static final String WRIT_RESOURCE = "r_Writ of Fortune";
    private static final Map<beo, Long> writBalances;

    static boolean isWrit(String string) {
        return WRIT_RESOURCE.equalsIgnoreCase(string);
    }

    private static boolean depositable(buk buk2) {
        String string = hsj.bvJ().getName(buk2.br());
        return "r_Gold".equalsIgnoreCase(string) || DfRoa64Wallet.isWrit(string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static long writs(beo beo2) {
        Class<DfRoa64Wallet> clazz = DfRoa64Wallet.class;
        synchronized (DfRoa64Wallet.class) {
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return writBalances.getOrDefault(beo2, 0L);
        }
    }

    static void validateWritCredit(beo beo2, long l) {
        if (l < 1L || l > 9000000000000000L - DfRoa64Wallet.writs(beo2)) {
            throw new IllegalArgumentException("Writ of Fortune balance limit reached.");
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void creditWrits(beo beo2, long l) {
        Class<DfRoa64Wallet> clazz = DfRoa64Wallet.class;
        synchronized (DfRoa64Wallet.class) {
            DfRoa64Wallet.validateWritCredit(beo2, l);
            writBalances.put(beo2, DfRoa64Wallet.writs(beo2) + l);
            // ** MonitorExit[var3_2] (shouldn't be in output)
            try {
                DfRoa64Wallet.reply(beo2);
            }
            catch (RuntimeException runtimeException) {
                // empty catch block
            }
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void takeWrits(beo beo2, int n) {
        Class<DfRoa64Wallet> clazz = DfRoa64Wallet.class;
        synchronized (DfRoa64Wallet.class) {
            if (!DfRoa64Wallet.canWager(beo2, n)) {
                throw new IllegalArgumentException("Not enough Writs of Fortune in your wallet.");
            }
            writBalances.put(beo2, DfRoa64Wallet.writs(beo2) - (long)n);
            // ** MonitorExit[var2_2] (shouldn't be in output)
            try {
                DfRoa64Wallet.reply(beo2);
            }
            catch (RuntimeException runtimeException) {
                // empty catch block
            }
            return;
        }
    }

    static boolean canWager(beo beo2, int n) {
        return n > 0 && DfRoa64Wallet.writs(beo2) >= (long)n;
    }

    static String writError(int n) {
        return n == 1 ? "You need 1 Writ of Fortune to wager." : "You need " + n + " Writs of Fortune for this drop.";
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static long settleWager(beo beo2, eme eme2, long l, int n) {
        Class<DfRoa64Wallet> clazz = DfRoa64Wallet.class;
        synchronized (DfRoa64Wallet.class) {
            long l2 = DfRoa64Wallet.writs(beo2);
            if (n < 0 || l2 < (long)n) {
                throw new IllegalArgumentException(DfRoa64Wallet.writError(n));
            }
            eme2.ib(Long.toString(l));
            if (n != 0) {
                writBalances.put(beo2, l2 - (long)n);
            }
            // ** MonitorExit[var5_4] (shouldn't be in output)
            return l2 - (long)n;
        }
    }

    public static long amount(String string) {
        if (string == null || !string.matches("[0-9]{1,16}")) {
            throw new IllegalArgumentException("Enter a whole positive gold amount");
        }
        long l = Long.parseLong(string);
        if (l < 1L || l > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Use 1-2147483647 gold per withdrawal");
        }
        return l;
    }

    public static void prepare(gf gf2) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            return;
        }
        if (gf2.jZ != null) {
            for (eme eme2 : gf2.jZ) {
                if (eme2.getType() != 4096) continue;
                if (!(eme2 instanceof eme)) {
                    throw new IllegalStateException("Currency type collision");
                }
                DfRoa64Wallet.balance(eme2);
                return;
            }
        }
        eme eme3 = new eme();
        eme3.setType(4096);
        eme3.ib("0");
        dsy[] dsyArray = gf2.jZ == null ? new dsy[]{} : gf2.jZ;
        gf2.jZ = Arrays.copyOf(dsyArray, dsyArray.length + 1);
        gf2.jZ[dsyArray.length] = eme3;
    }

    static long balance(eme eme2) {
        long l = Long.parseLong(eme2.getStringValue());
        if (l < 0L || l > 9000000000000000L) {
            throw new IllegalStateException("Invalid saved wallet balance");
        }
        return l;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void capture(gf gf2, jis jis2) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || jis2.bQR() == null) {
            return;
        }
        jis2.bQR();
        Class<DfRoa64Wallet> clazz = DfRoa64Wallet.class;
        synchronized (DfRoa64Wallet.class) {
            eme eme2;
            jis2.bQR();
            jis2.bQR();
            long l = DfRoa64Wallet.writs(jis2.bQR());
            if (l != 0L || writBalances.containsKey(jis2.bQR())) {
                eme2 = new eme();
                eme2.setType(9492);
                eme2.ib(Long.toString(l));
                DfRoa64Wallet.putSaved(gf2, eme2);
            }
            if ((eme2 = jis2.bQR().baZ().lE(4096)) == null) {
                // ** MonitorExit[var2_2] (shouldn't be in output)
                return;
            }
            DfRoa64Wallet.balance(eme2);
            eme eme3 = new eme();
            eme3.setType(4096);
            eme3.ib(eme2.getStringValue());
            DfRoa64Wallet.putSaved(gf2, eme3);
            // ** MonitorExit[var2_2] (shouldn't be in output)
            return;
        }
    }

    static void putSaved(gf gf2, eme eme2) {
        dsy[] dsyArray = gf2.jZ == null ? new dsy[]{} : gf2.jZ;
        for (int i = 0; i < dsyArray.length; ++i) {
            if (dsyArray[i].getType() != eme2.getType()) continue;
            dsyArray[i] = eme2;
            return;
        }
        gf2.jZ = Arrays.copyOf(dsyArray, dsyArray.length + 1);
        gf2.jZ[dsyArray.length] = eme2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void restore(gf gf2, jis jis2) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || jis2.bQR() == null) {
            return;
        }
        jis2.bQR();
        Class<DfRoa64Wallet> clazz = DfRoa64Wallet.class;
        synchronized (DfRoa64Wallet.class) {
            DfRoa64Wallet.prepare(gf2);
            beo beo2 = jis2.bQR();
            writBalances.remove(beo2);
            for (dsy dsy2 : gf2.jZ) {
                if (dsy2.getType() == 4096) {
                    DfRoa64Wallet.currency(beo2).ib(Long.toString(DfRoa64Wallet.balance((eme)dsy2)));
                }
                if (dsy2.getType() != 9492) continue;
                writBalances.put(beo2, DfRoa64Wallet.balance((eme)dsy2));
            }
            // ** MonitorExit[var2_2] (shouldn't be in output)
            return;
        }
    }

    static eme currency(beo beo2) {
        eme eme2 = beo2.baZ().lE(4096);
        if (eme2 == null) {
            eme2 = new eme();
            eme2.setType(4096);
            eme2.ib("0");
            beo2.baZ().d((dsy)eme2);
        }
        return eme2;
    }

    static void assignPoker(beo beo2, long l, long l2) {
        DfRoa64Wallet.currency(beo2).ib(Long.toString(l));
        writBalances.put(beo2, l2);
    }

    static void reply(beo beo2) {
        DfFigurinePlacement.say((Object)beo2, (String)("[wallet-ui] balance|" + DfRoa64Wallet.balance(DfRoa64Wallet.currency(beo2))));
        gxu gxu2 = DfLootBoxes.inventory(beo2);
        iup iup2 = gxu2 == null ? null : gxu2.ccY().sK(hsj.bvJ().getType("r_Gold"));
        long l = DfRoa64Wallet.balance(DfRoa64Wallet.currency(beo2)) + (long)(iup2 == null ? 0 : iup2.eo());
        DfFigurinePlacement.say((Object)beo2, (String)("[wallet-ui] crafting-gold|" + l));
        DfFigurinePlacement.say((Object)beo2, (String)("[wallet-ui] writs|" + DfRoa64Wallet.writs(beo2)));
    }

    public static void register() {
        if (registered || !"roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            return;
        }
        registered = true;
        DfChatCommands.register("wallet", "balance | deposit ITEM | withdraw AMOUNT", "personal global gold wallet", new String[]{"Deposit gold at an actual bank using its native wallet controls."}, 0, (DfChatCommands.Handler)new /* Unavailable Anonymous Inner Class!! */);
    }

    static void command(DfChatCommands.Ctx ctx) throws Exception {
        beo beo2 = DfChatCommands.body(ctx.pso);
        if (beo2 == null) {
            return;
        }
        try {
            gxu gxu2 = DfLootBoxes.inventory(beo2);
            if (gxu2 == null || !beo2.bbg()) {
                throw new IllegalArgumentException("Wallet unavailable while dead or outside the world");
            }
            if (ctx.args.length == 1 && ctx.args[0].equals("balance")) {
                DfRoa64Wallet.reply(beo2);
                return;
            }
            if (ctx.args.length == 1 && ctx.args[0].equals("depositall")) {
                DfRoa64Wallet.requireBank(beo2);
                ArrayList<buk> arrayList = new ArrayList<buk>();
                for (Object object : gxu2.ccW().aoX().values()) {
                    jyq jyq2 = ((aji)object).xA();
                    if (!(jyq2 instanceof buk) || !DfRoa64Wallet.depositable((buk)jyq2)) continue;
                    arrayList.add((buk)jyq2);
                }
                for (buk buk2 : arrayList) {
                    DfRoa64Wallet.deposit(beo2, gxu2, buk2);
                }
            } else if (ctx.args.length == 2 && ctx.args[0].equals("deposit")) {
                DfRoa64Wallet.requireBank(beo2);
                SFGUID sFGUID = new SFGUID(Long.parseLong(ctx.args[1]));
                buk buk2 = DfLootBoxes.owned(gxu2, sFGUID);
                if (buk2 == null) {
                    gxu gxu3;
                    hnd hnd2 = beo2.Kx();
                    hty hty2 = hnd2 == null ? null : hnd2.bsI();
                    gxu gxu4 = gxu3 = hty2 == null ? null : (gxu)hty2.eR().rK();
                    if (gxu3 != null && (buk2 = DfLootBoxes.owned(gxu3, sFGUID)) != null) {
                        gxu2 = gxu3;
                    }
                }
                DfRoa64Wallet.deposit(beo2, gxu2, buk2);
            } else if (ctx.args.length == 2 && ctx.args[0].equals("withdraw")) {
                DfRoa64Wallet.withdraw(beo2, gxu2, (int)DfRoa64Wallet.amount(ctx.args[1]));
            } else {
                throw new IllegalArgumentException("Invalid wallet operation");
            }
            DfRoa64Wallet.reply(beo2);
        }
        catch (Exception exception) {
            DfFigurinePlacement.say((Object)beo2, (String)("[wallet-ui] error|" + String.valueOf(exception.getMessage()).replace('|', ' ')));
            DfRoa64Wallet.reply(beo2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void deposit(beo beo2, gxu gxu2, buk buk2) throws Exception {
        String string;
        DfRoa64Wallet.requireBank(beo2);
        String string2 = string = buk2 == null ? "" : hsj.bvJ().getName(buk2.br());
        if (buk2 == null || !"r_Gold".equalsIgnoreCase(string) && !DfRoa64Wallet.isWrit(string) || buk2.eo() < 1 || !gxu2.ccX().ix(buk2.getGUID())) {
            throw new IllegalArgumentException("Choose an unlocked gold or Writ of Fortune stack");
        }
        if (DfRoa64Wallet.isWrit(string)) {
            Class<DfRoa64Wallet> clazz = DfRoa64Wallet.class;
            synchronized (DfRoa64Wallet.class) {
                long l = DfRoa64Wallet.writs(beo2);
                int n = buk2.eo();
                DfRoa64Wallet.validateWritCredit(beo2, n);
                WalletTransfer.execute((WalletTransfer.Operation)new /* Unavailable Anonymous Inner Class!! */, (long)l, (long)(l + (long)n));
                // ** MonitorExit[var4_4] (shouldn't be in output)
                return;
            }
        }
        eme eme2 = DfRoa64Wallet.currency(beo2);
        long l = DfRoa64Wallet.balance(eme2);
        long l2 = Math.addExact(l, (long)buk2.eo());
        if (l2 > 9000000000000000L) {
            throw new IllegalArgumentException("Wallet limit reached");
        }
        int n = buk2.eo();
        WalletTransfer.execute((WalletTransfer.Operation)new /* Unavailable Anonymous Inner Class!! */, (long)l, (long)l2);
        HostBridge.hostLog((String)("wallet: deposited character=" + beo2.Kw().getGUID().getObjectSpaceGUID() + " amount=" + n));
    }

    static void withdraw(beo beo2, gxu gxu2, int n) throws Exception {
        DfRoa64Wallet.withdrawStack(beo2, gxu2, n);
    }

    static buk withdrawStack(beo beo2, gxu gxu2, int n) throws Exception {
        eme eme2 = DfRoa64Wallet.currency(beo2);
        long l = DfRoa64Wallet.balance(eme2);
        if (n < 1 || l < (long)n) {
            throw new IllegalArgumentException("Not enough gold in your wallet");
        }
        if (gxu2.ccW().aoX().size() >= 1900) {
            throw new IllegalArgumentException("Make room in your backpack first");
        }
        int n2 = hsj.bvJ().getType("r_Gold");
        if (n2 <= 0) {
            throw new IllegalStateException("Gold resource unavailable");
        }
        buk buk2 = new buk();
        buk2.setGUID(beo2.getMessageDelegator().DT());
        buk2.S(n2);
        buk2.a(((cex)hsj.bvJ().pi(n2)).zr());
        buk2.aa(n);
        efr efr2 = new efr();
        efr2.setType(1104);
        efr2.cL(lft.yb((int)n2) * (float)n);
        buk2.c((dsy)efr2);
        WalletTransfer.execute((WalletTransfer.Operation)new /* Unavailable Anonymous Inner Class!! */, (long)l, (long)(l - (long)n));
        HostBridge.hostLog((String)("wallet: withdrew character=" + beo2.Kw().getGUID().getObjectSpaceGUID() + " amount=" + n));
        return buk2;
    }

    static void requireBank(beo beo2) {
        if (beo2 == null || beo2.bu() == null || beo2.Kv() == null) {
            throw new IllegalArgumentException("Open an actual bank before depositing gold");
        }
        cbg cbg2 = beo2.Kv().c(SFSessionConstants.SessionTypes.SESSION_BANK);
        if (!(cbg2 instanceof fwr) || ((fwr)cbg2).ai(beo2.bu().getPosition())) {
            throw new IllegalArgumentException("Open an actual bank before depositing gold");
        }
    }

    public static void tick() {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l < nextBankCheck) {
            return;
        }
        nextBankCheck = l + 100L;
        for (beo beo2 : DfSkillExt.onlineBodies()) {
            Long l2;
            try {
                jyq jyq2;
                Object object2;
                gxu gxu2;
                if (!beo2.bbg()) continue;
                try {
                    DfRoa64Wallet.requireBank(beo2);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    continue;
                }
                hnd hnd2 = beo2.Kx();
                l2 = hnd2 == null ? null : hnd2.bsI();
                gxu gxu3 = gxu2 = l2 == null || l2.eR() == null ? null : (gxu)l2.eR().rK();
                if (gxu2 == null) continue;
                ArrayList<buk> arrayList = new ArrayList<buk>();
                for (Object object2 : gxu2.ccW().aoX().values()) {
                    jyq2 = ((aji)object2).xA();
                    if (!(jyq2 instanceof buk) || !DfRoa64Wallet.depositable((buk)jyq2) || !gxu2.ccX().ix(jyq2.getGUID())) continue;
                    arrayList.add((buk)jyq2);
                }
                boolean bl = false;
                object2 = arrayList.iterator();
                while (object2.hasNext()) {
                    jyq2 = (buk)object2.next();
                    DfRoa64Wallet.deposit(beo2, gxu2, (buk)jyq2);
                    bl = true;
                }
                if (!bl) continue;
                DfRoa64Wallet.reply(beo2);
                bankErrors.remove(beo2);
            }
            catch (Exception exception) {
                DfRoa64Wallet.reply(beo2);
                l2 = bankErrors.get(beo2);
                if (l2 != null && l - l2 <= 10000L) continue;
                bankErrors.put(beo2, l);
                HostBridge.hostLog((String)("wallet: bank conversion refused: " + exception));
                DfFigurinePlacement.say((Object)beo2, (String)"[wallet-ui] error|Bank gold could not be deposited; the stack remains safe.");
            }
        }
    }

    private DfRoa64Wallet() {
    }

    static /* synthetic */ Map access$000() {
        return writBalances;
    }

    static {
        bankErrors = new WeakHashMap<beo, Long>();
        writBalances = new WeakHashMap<beo, Long>();
    }
}

