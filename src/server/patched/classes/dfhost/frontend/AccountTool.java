// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.frontend;

import dfhost.Home;
import dfhost.frontend.AccountStore;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

public final class AccountTool {
    public static void main(String[] stringArray) throws Exception {
        String string = System.getProperty("dfhost.accountsFile", Home.path("Source/server_host/accounts/accounts.properties"));
        int n = 0;
        if (stringArray.length >= 2 && stringArray[0].equals("--file")) {
            string = stringArray[1];
            n = 2;
        }
        if (stringArray.length <= n) {
            AccountTool.usage();
            System.exit(2);
        }
        String string2 = stringArray[n];
        String string3 = stringArray.length > n + 1 ? stringArray[n + 1] : null;
        AccountStore accountStore = new AccountStore(new File(string), 0);
        if (accountStore.migratedOnLoad() > 0) {
            System.out.println("converted " + accountStore.migratedOnLoad() + " plain-text password(s) to hashes in " + string);
        }
        if (string2.equals("list")) {
            for (AccountStore.Account account : accountStore.all()) {
                System.out.println(account);
            }
            System.out.println(accountStore.size() + " account(s) in " + string);
        } else if (string2.equals("migrate")) {
            accountStore.save();
            System.out.println("saved " + string);
        } else if (string2.equals("create") && string3 != null) {
            if (accountStore.get(string3) != null) {
                System.out.println("exists: " + accountStore.get(string3));
                System.exit(1);
            }
            AccountStore.Account account = accountStore.getOrCreate(string3, true);
            if (stringArray.length > n + 2) {
                account.accessLevel = Integer.parseInt(stringArray[n + 2]);
                accountStore.save();
            }
            System.out.println("created " + account);
        } else if (string2.equals("set-password") && string3 != null) {
            String string4 = AccountTool.readLine("password for '" + string3 + "': ");
            if (string4 == null || string4.length() == 0) {
                System.out.println("empty password refused");
                System.exit(1);
            }
            if (!accountStore.setPassword(string3, string4)) {
                System.out.println("no such account: " + string3);
                System.exit(1);
            }
            System.out.println("password set (hashed) for " + accountStore.get(string3));
        } else if (string2.equals("clear-password") && string3 != null) {
            if (!accountStore.setPassword(string3, null)) {
                System.out.println("no such account: " + string3);
                System.exit(1);
            }
            System.out.println("own password removed for " + accountStore.get(string3));
        } else if (string2.equals("verify") && string3 != null) {
            AccountStore.Account account = accountStore.get(string3);
            String string5 = AccountTool.readLine("password for '" + string3 + "': ");
            boolean bl = account != null && account.verifyPassword(string5);
            System.out.println(bl ? "OK" : "FAIL");
            System.exit(bl ? 0 : 1);
        } else {
            AccountTool.usage();
            System.exit(2);
        }
    }

    private static String readLine(String string) throws Exception {
        if (System.console() != null) {
            char[] cArray = System.console().readPassword(string, new Object[0]);
            return cArray == null ? null : new String(cArray);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));
        return bufferedReader.readLine();
    }

    private static void usage() {
        System.out.println("usage: AccountTool [--file accounts.properties] list | migrate | create NAME [ACCESS] | set-password NAME | clear-password NAME | verify NAME   (passwords are read from stdin)");
    }
}

