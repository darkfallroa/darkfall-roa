package dfhost.dbgate;

import java.util.List;





public final class PetCollectionProcedures {
    private PetCollectionProcedures() { }

    public static void register(SqlEngine sql) {
        sql.declare("pet_collection AccountID:INT PetName:VARCHAR Nickname:VARCHAR ToySpace:BIGINT ToyObject:BIGINT key=AccountID,PetName");
        sql.register("collectPetToy", new SqlEngine.Procedure() {
            public SqlEngine.Result call(SqlEngine e, List<Object> a) { return collect(e, a, false); }
        });
        sql.register("roaCollectPetToy", new SqlEngine.Procedure() {
            public SqlEngine.Result call(SqlEngine e, List<Object> a) { return collect(e, a, true); }
        });
        sql.register("renamePet", new SqlEngine.Procedure() {
            public SqlEngine.Result call(SqlEngine e, List<Object> a) { return rename(e, a); }
        });
        sql.register("roaListPets", new SqlEngine.Procedure() {
            public SqlEngine.Result call(SqlEngine e, List<Object> a) {
                if (a == null || a.size() != 2 || !character(e, number(a.get(0)), number(a.get(1))))
                    return refusal("Character is not owned by this account");
                return e.execute("SELECT PetName,Nickname FROM pet_collection WHERE AccountID=" + number(a.get(0)) + " ORDER BY PetName");
            }
        });
        sql.register("roaRenamePet", new SqlEngine.Procedure() {
            public SqlEngine.Result call(SqlEngine e, List<Object> a) {
                if (a == null || a.size() != 4 || !character(e, number(a.get(0)), number(a.get(1))))
                    return refusal("Character is not owned by this account");
                return rename(e, java.util.Arrays.asList(a.get(0), a.get(2), a.get(3)));
            }
        });
    }

    private static long number(Object value) {
        try { return Long.parseLong(String.valueOf(value)); }
        catch (RuntimeException error) { throw new SqlEngine.Unsupported("Invalid pet identity"); }
    }
    private static String text(Object value) { return value == null ? "" : String.valueOf(value); }
    private static String quote(String value) { return "'" + value.replace("\\", "\\\\").replace("'", "\\'") + "'"; }
    private static boolean pet(String value) {
        return value.length() <= 128 && value.matches("r_Pet [A-Za-z0-9 _-]{1,122}");
    }
    static boolean nickname(String value) {
        if (value.isEmpty()) return true;
        return value.matches("[A-Za-z0-9]{3,20}") && value.replaceAll("[^0-9]", "").length() <= 2;
    }
    private static SqlEngine.Result refusal(String reason) {
        SqlEngine.Result r = new SqlEngine.Result(); r.errorCode = 1105; r.summary = reason; return r;
    }
    private static SqlEngine.Result status(int status, String summary) {
        SqlEngine.Result r = new SqlEngine.Result(); r.names = new String[]{"Collected"};
        r.types = new SqlEngine.Type[]{SqlEngine.Type.INT}; r.rows.add(new Object[]{status}); r.summary = summary; return r;
    }
    private static String where(long account, String pet) {
        return " WHERE AccountID=" + account + " AND PetName=" + quote(pet);
    }
    private static boolean account(SqlEngine e, long account) {
        SqlEngine.Result r = e.execute("SELECT AccountID FROM login_accounts WHERE AccountID=" + account);
        return r.errorCode == 0 && r.rows.size() == 1;
    }
    private static boolean character(SqlEngine e, long account, long character) {
        if (account <= 0 || character <= 0 || !account(e, account)) return false;
        SqlEngine.Result r = e.execute("SELECT CharacterID FROM login_characters WHERE AccountID=" + account + " AND CharacterID=" + character);
        return r.errorCode == 0 && r.rows.size() == 1;
    }

    static SqlEngine.Result collect(SqlEngine e, List<Object> a, boolean receipt) {
        if (a == null || a.size() != (receipt ? 6 : 3)) return refusal("Invalid pet collection arguments");
        long account = number(a.get(0));
        String pet = text(a.get(receipt ? 4 : 1)), nick = text(a.get(receipt ? 5 : 2));
        if (account <= 0 || !pet(pet) || !nickname(nick) || !account(e, account)) return refusal("Invalid pet collection owner/name");
        long space = 0, object = 0;
        if (receipt) {
            long character = number(a.get(1)); space = number(a.get(2)); object = number(a.get(3));
            if (character <= 0 || space <= 0 || object <= 0) return refusal("A real owned toy is required");
            if (!character(e, account, character)) return refusal("Character is not owned by this account");
            SqlEngine.Result used = e.execute("SELECT AccountID,PetName FROM pet_collection WHERE ToySpace=" + space + " AND ToyObject=" + object);
            if (used.errorCode != 0) return used;
            if (!used.rows.isEmpty()) {
                Object[] row = used.rows.get(0);
                return used.rows.size() == 1 && number(row[0]) == account && pet.equals(text(row[1]))
                    ? status(2, "This toy was already committed") : refusal("This toy has already been redeemed");
            }
        }
        SqlEngine.Result existing = e.execute("SELECT PetName FROM pet_collection" + where(account, pet));
        if (existing.errorCode != 0) return existing;
        if (!existing.rows.isEmpty()) return status(0, "Pet already collected; do not consume the toy");
        SqlEngine.Result count = e.execute("SELECT PetName FROM pet_collection WHERE AccountID=" + account);
        if (count.errorCode != 0) return count;
        if (count.rows.size() >= 4096) return refusal("Pet collection capacity exceeded");
        SqlEngine.Result saved = e.execute("INSERT INTO pet_collection(AccountID,PetName,Nickname,ToySpace,ToyObject) VALUES("
            + account + "," + quote(pet) + "," + quote(nick) + "," + space + "," + object + ")");
        if (saved.errorCode != 0 || saved.rowsAffected != 1) return saved.errorCode != 0 ? saved : refusal("Pet collection was not saved");
        return status(1, "Pet collection committed");
    }

    static SqlEngine.Result rename(SqlEngine e, List<Object> a) {
        if (a == null || a.size() != 3) return refusal("Invalid pet rename arguments");
        long account = number(a.get(0)); String pet = text(a.get(1)), nick = text(a.get(2));
        if (account <= 0 || !pet(pet) || !nickname(nick) || !account(e, account)) return refusal("Invalid pet rename owner/name");
        SqlEngine.Result old = e.execute("SELECT Nickname FROM pet_collection" + where(account, pet));
        if (old.errorCode != 0) return old;
        if (old.rows.size() != 1) return refusal("Pet is not in this account's collection");
        if (nick.equals(text(old.rows.get(0)[0]))) return status(1, "Pet name unchanged");
        SqlEngine.Result saved = e.execute("UPDATE pet_collection SET Nickname=" + quote(nick) + where(account, pet));
        if (saved.errorCode != 0 || saved.rowsAffected != 1) return saved.errorCode != 0 ? saved : refusal("Pet rename was not saved");
        return status(1, "Pet name saved");
    }
}
