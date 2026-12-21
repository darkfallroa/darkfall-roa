// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hyk {
    public static final int iFH = 1;
    public static final int iFI = 2;
    public static final int iFJ = 3;
    public static final int iFK = 4;
    public static final int iFL = 5;
    public static final int hny = 6;
    public static final int iFM = 7;
    public static final int iFN = 8;
    public static final int iFO = 9;
    public static final int iFP = 10;
    public static final int iFQ = 11;
    public static final int iFR = 12;
    public static final int iFS = 13;
    public static final int hnw = 14;
    public static final int hnx = 15;
    private static final String[] iFT = new String[]{"Undefined Transaction", "Transaction Add", "Transaction Change Slot", "Transaction Merge", "Transaction Merge Internally", "Transaction Remove", "Transaction Sell To Player", "Transaction Split", "Transaction Split And Drop", "Transaction Split And Merge", "Transaction Split And Merge Internally", "Transaction Split Internally", "Transaction Transfer", "Transaction Transfer Internally", "Transaction Add Starting Weapon", "Transaction Change Starting Weapon"};
    public static final boolean iFU = true;
    public static boolean iFV = false;
    public static boolean iFW = true;

    public static final String Bp(int n2) {
        if (n2 <= 0 || n2 >= iFT.length) {
            dkh.c(5, "SFTransactionConstants", "getTransactionName() TransactionType is invalid.");
            return null;
        }
        return iFT[n2];
    }

    public static final int mW(String string) {
        if (string == null) {
            dkh.c(5, "SFTransactionConstants", "getTransactionType() TransactionName is null.");
            return -1;
        }
        int n2 = iFT.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!iFT[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFTransactionConstants", "getTransactionType() TransactionName '" + string + "' is invalid.");
        return -1;
    }

    public static final boolean Bq(int n2) {
        switch (n2) {
            case 1: 
            case 2: 
            case 5: 
            case 8: 
            case 13: {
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
            case 15: {
                return false;
            }
        }
        dkh.c(5, "SFTransactionConstants", "isOneSided() Invalid TransactionType provided: " + n2);
        assert (false);
        return false;
    }

    private hyk() {
    }
}

