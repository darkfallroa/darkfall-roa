// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class drg {
    public static final int yyh = 1;
    public static final int yyi = 2;
    public static final int yyj = 3;
    public static final int yyk = 4;
    public static final int yyl = 5;
    public static final int yym = 6;
    public static final int yyn = 7;
    public static final int yyo = 8;
    public static final int yyp = 9;
    public static final int yyq = 10;
    public static final int yyr = 11;
    public static final int yys = 12;
    public static final int yyt = 13;
    public static final int yyu = 14;
    public static final int yyv = 15;
    public static final int yyw = 16;
    public static final int yyx = 17;
    public static final int yyy = 18;
    public static final int yyz = 19;
    public static final int yza = 20;
    private static final String[] yzb = new String[]{"Undefined Transaction", "Transaction Add", "Transaction Change Slot", "Transaction Merge", "Transaction Merge Internally", "Transaction Remove", "Transaction Sell To Player", "Transaction Split", "Transaction Split And Drop", "Transaction Split And Merge", "Transaction Split And Merge Internally", "Transaction Split Internally", "Transaction Transfer", "Transaction Transfer Internally", "Transaction Add Starting Weapon", "Transaction Change Starting Weapon", "Transaction Split And Drop On Ground", "Transaction Split And Equip", "Transaction Batch Remove", "Transaction Batch Transfer", "Transaction Batch Merge"};
    public static final boolean yzc = true;
    public static boolean yzd = false;
    public static boolean yze = true;

    public static final String cdp(int n) {
        if (n <= 0 || n >= yzb.length) {
            nhv.aav(5, "SFTransactionConstants", "getTransactionName() TransactionType is invalid.");
            return null;
        }
        return yzb[n];
    }

    public static final int arv(String string) {
        if (string == null) {
            nhv.aav(5, "SFTransactionConstants", "getTransactionType() TransactionName is null.");
            return -1;
        }
        int n = yzb.length;
        for (int i = 0; i < n; ++i) {
            if (!yzb[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFTransactionConstants", "getTransactionType() TransactionName '" + string + "' is invalid.");
        return -1;
    }

    public static final boolean cdq(int n) {
        switch (n) {
            case 1: 
            case 2: 
            case 5: 
            case 8: 
            case 13: 
            case 18: {
                return true;
            }
            case 3: 
            case 4: 
            case 6: 
            case 7: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 14: 
            case 15: 
            case 17: 
            case 20: {
                return false;
            }
        }
        nhv.aav(5, "SFTransactionConstants", "isOneSided() Invalid TransactionType provided: " + n);
        assert (false);
        return false;
    }

    private drg() {
    }
}

