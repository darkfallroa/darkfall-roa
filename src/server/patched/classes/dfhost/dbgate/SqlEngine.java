// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.dbgate;

import dfhost.dbgate.AtomicFiles;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

public final class SqlEngine {
    private final File dir;
    public final List<String> recoveryNotes = new ArrayList<String>();
    private final Map<String, Table> tables = new TreeMap<String, Table>();
    private final Map<String, Procedure> procedures = new HashMap<String, Procedure>();
    private long lastInsertId = 0L;
    private TableHook hook;
    private final Set<String> dirtyTables = new LinkedHashSet<String>();
    public volatile long saveFailures;
    public volatile long saveRetriesOk;
    private String lastSaveError = "";
    private int depth;
    volatile boolean transactions = Boolean.getBoolean("dfhost.sql.transactions");
    private Tx tx;
    public volatile long txCommits;
    public volatile long txRollbacks;
    public volatile long txGroupCommits;
    static final String TXN_MARK = "_txn.commit";
    int crashTxAt;
    private volatile Log log;
    private static final Set<String> AGGS = new HashSet<String>(Arrays.asList("COUNT", "SUM", "MIN", "MAX", "AVG", "GROUP_CONCAT"));
    private static final Set<String> RESERVED = new HashSet<String>(Arrays.asList("FROM", "WHERE", "GROUP", "ORDER", "HAVING", "LIMIT", "JOIN", "INNER", "LEFT", "RIGHT", "CROSS", "NATURAL", "FULL", "ON", "USING", "SET", "VALUES", "VALUE", "AND", "OR", "NOT", "AS", "UNION", "FOR", "LOCK", "INTO", "SELECT", "OFFSET", "ASC", "DESC", "IS", "IN", "LIKE", "BETWEEN", "WHEN", "THEN", "ELSE", "END", "DUPLICATE", "OUTER", "DIV", "MOD", "XOR", "SEPARATOR"));
    static final int T_ID = 1;
    static final int T_NUM = 2;
    static final int T_STR = 3;
    static final int T_OP = 4;
    static final int T_EOF = 5;
    int faultSaves;

    public synchronized boolean transactionsEnabled() {
        return this.transactions;
    }

    public void setLog(Log log2) {
        this.log = log2;
    }

    public String transactionMode() {
        return "dbgate sql: transactions " + (this.transactions ? "ON (-Ddfhost.sql.transactions=true: CALL and BEGIN..COMMIT are all-or-nothing)" : "off (autocommit per statement; -Ddfhost.sql.transactions=true turns them on)");
    }

    private void say(String string) {
        Log log2 = this.log;
        if (log2 != null) {
            log2.log(string);
        } else {
            System.err.println(string);
        }
    }

    public SqlEngine(File file) throws IOException {
        this.dir = file;
        if (file != null) {
            if (!file.isDirectory() && !file.mkdirs()) {
                throw new IOException("cannot create " + file);
            }
            this.loadAll();
            System.err.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ROOT).format(new Date()) + " " + this.transactionMode() + " [" + file + "]");
        }
    }

    public synchronized void setHook(TableHook tableHook) {
        this.hook = tableHook;
    }

    public synchronized void register(String string, Procedure procedure) {
        this.procedures.put(string.toLowerCase(Locale.ROOT), procedure);
    }

    public synchronized boolean hasProcedure(String string) {
        return this.procedures.containsKey(string.toLowerCase(Locale.ROOT));
    }

    public synchronized List<String> tableNames() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Table table : this.tables.values()) {
            arrayList.add(table.name + "(" + table.rows.size() + ")");
        }
        return arrayList;
    }

    public synchronized int rowCount(String string) {
        Table table = this.tables.get(string.toLowerCase(Locale.ROOT));
        return table == null ? -1 : table.rows.size();
    }

    public synchronized void declare(String string) {
        int n;
        String[] stringArray = string.trim().split("\\s+");
        if (stringArray.length == 0 || stringArray[0].length() == 0) {
            return;
        }
        Table table = this.table(stringArray[0], true);
        ArrayList<Object> arrayList = new ArrayList<Object>();
        for (n = 1; n < stringArray.length; ++n) {
            int n2;
            String string2 = stringArray[n];
            if (!(string2.startsWith("key=") || string2.startsWith("auto=") || string2.equals("virtual"))) {
                n2 = string2.indexOf(58);
                arrayList.add(n2 < 0 ? string2 : string2.substring(0, n2));
            }
            if (string2.startsWith("key=")) {
                table.key = string2.substring(4).split(",");
                continue;
            }
            if (string2.startsWith("auto=")) {
                table.autoCol = string2.substring(5);
                table.ensureColumn(table.autoCol, Type.INT);
                continue;
            }
            if (string2.equals("virtual")) {
                table.virtualOnly = true;
                continue;
            }
            n2 = string2.indexOf(58);
            Iterator<Object> iterator = n2 < 0 ? string2 : string2.substring(0, n2);
            Type type = n2 < 0 ? null : Type.parse(string2.substring(n2 + 1));
            int n3 = table.ensureColumn((String)((Object)iterator), type);
            if (type == null || table.cols.get((int)n3).type == type) continue;
            table.cols.get((int)n3).type = type;
            for (Object[] objectArray : table.rows) {
                objectArray[n3] = SqlEngine.coerce(objectArray[n3], type);
            }
        }
        if (table.autoCol != null) {
            n = table.col(table.autoCol);
            for (Object[] objectArray : table.rows) {
                if (!(objectArray[n] instanceof Long) || (Long)objectArray[n] < table.nextAuto) continue;
                table.nextAuto = (Long)objectArray[n] + 1L;
            }
        }
        if (table.rows.isEmpty()) {
            ArrayList<Column> arrayList2 = new ArrayList<Column>();
            for (String string3 : arrayList) {
                int n4 = table.col(string3);
                if (n4 < 0 || arrayList2.contains(table.cols.get(n4))) continue;
                arrayList2.add(table.cols.get(n4));
            }
            for (Column column : table.cols) {
                if (arrayList2.contains(column)) continue;
                arrayList2.add(column);
            }
            table.cols.clear();
            table.cols.addAll(arrayList2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public synchronized void loadSchemaFile(File file) throws IOException {
        if (!file.isFile()) {
            return;
        }
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)new FileInputStream(file), "UTF-8"));){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                if ((string = string.trim()).length() == 0 || string.startsWith("#")) continue;
                this.declare(string);
            }
        }
    }

    public synchronized boolean upsertRow(String string, String[] stringArray, Object[] objectArray, String[] stringArray2, boolean bl) {
        int n;
        boolean bl2 = this.tables.containsKey(string.toLowerCase(Locale.ROOT));
        Table table = this.table(string, true);
        Snap snap = this.tx != null && bl ? new Snap(table, !bl2) : null;
        int[] nArray = new int[stringArray.length];
        for (n = 0; n < stringArray.length; ++n) {
            nArray[n] = table.ensureColumn(stringArray[n], objectArray[n] instanceof String ? Type.STRING : null);
        }
        for (n = 0; n < table.rows.size(); ++n) {
            Object object;
            int n2;
            Object[] objectArray2 = table.rows.get(n);
            boolean bl3 = true;
            String[] stringArray3 = stringArray2;
            int n3 = stringArray3.length;
            for (n2 = 0; n2 < n3; ++n2) {
                object = stringArray3[n2];
                int n4 = table.col((String)object);
                int n5 = SqlEngine.indexOfIgnoreCase(stringArray, (String)object);
                if (n4 >= 0 && n5 >= 0 && SqlEngine.compare(objectArray2[n4], objectArray[n5]) == 0) continue;
                bl3 = false;
                break;
            }
            if (!bl3) continue;
            boolean bl4 = false;
            Object[] objectArray3 = (Object[])objectArray2.clone();
            for (n2 = 0; n2 < stringArray.length; ++n2) {
                object = SqlEngine.coerce(objectArray[n2], table.cols.get((int)nArray[n2]).type);
                if (SqlEngine.compare(objectArray3[nArray[n2]], object) == 0 && objectArray3[nArray[n2]] == null == (object == null)) continue;
                objectArray3[nArray[n2]] = object;
                bl4 = true;
            }
            if (bl4) {
                table.rows.set(n, objectArray3);
            }
            if (bl4 && snap != null) {
                this.tx.touch(table, snap);
            } else if (bl4 && bl && !this.save(table)) {
                this.dirtyTables.add(table.name.toLowerCase(Locale.ROOT));
            }
            return false;
        }
        Object[] objectArray4 = new Object[table.cols.size()];
        for (int i = 0; i < stringArray.length; ++i) {
            objectArray4[nArray[i]] = SqlEngine.coerce(objectArray[i], table.cols.get((int)nArray[i]).type);
        }
        table.rows.add(objectArray4);
        if (snap != null) {
            this.tx.touch(table, snap);
        } else if (bl && !this.save(table)) {
            this.dirtyTables.add(table.name.toLowerCase(Locale.ROOT));
        }
        return true;
    }

    private static int indexOfIgnoreCase(String[] stringArray, String string) {
        for (int i = 0; i < stringArray.length; ++i) {
            if (!stringArray[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    private Table table(String string, boolean bl) {
        String string2 = string.toLowerCase(Locale.ROOT);
        Table table = this.tables.get(string2);
        if (table == null && bl) {
            table = new Table(string);
            this.tables.put(string2, table);
        }
        return table;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public synchronized Result execute(String string) {
        List<Tok> list = SqlEngine.lex(string);
        ArrayList arrayList = new ArrayList();
        ArrayList<Tok> arrayList2 = new ArrayList<Tok>();
        for (Tok tok : list) {
            if (tok.k == 4 && tok.s.equals(";")) {
                if (!arrayList2.isEmpty()) {
                    arrayList.add(arrayList2);
                }
                arrayList2 = new ArrayList();
                continue;
            }
            if (tok.k == 5) continue;
            arrayList2.add(tok);
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(arrayList2);
        }
        Object object = new Result();
        ((Result)object).summary = "empty statement";
        if (this.depth == 0 && !this.dirtyTables.isEmpty()) {
            this.retryDirty();
        }
        long l = this.txRollbacks;
        ++this.depth;
        try {
            for (int i = 0; i < arrayList.size(); ++i) {
                List list2 = (List)arrayList.get(i);
                boolean bl = SqlEngine.isWrite(list2);
                list2.add(new Tok(5, "", false));
                if (this.depth > 1) {
                    object = this.executeOne(new P(list2));
                } else if (!bl && arrayList.size() == 1) {
                    object = this.executeOne(new P(list2));
                } else {
                    try {
                        object = this.executeOne(new P(list2));
                    }
                    catch (Unsupported unsupported) {
                        String string2 = String.valueOf(unsupported.getMessage());
                        object = SqlEngine.error(string2.startsWith("procedure ") ? 1305 : (string2.indexOf("unknown table") >= 0 ? 1146 : 1064), "UNSUPPORTED (" + string2 + ")");
                    }
                    catch (RuntimeException runtimeException) {
                        object = SqlEngine.error(1105, "ENGINE ERROR " + runtimeException);
                    }
                }
                if (((Result)object).errorCode == 0 || arrayList.size() <= 1) continue;
                ((Result)object).summary = "statement " + (i + 1) + " of " + arrayList.size() + ": " + ((Result)object).summary;
                if (((Result)object).failure != null) break;
                ((Result)object).failure = ((Result)object).summary;
                break;
            }
            if (this.depth == 1 && this.tx != null) {
                if (((Result)object).errorCode != 0) {
                    this.rollbackTx();
                } else if (this.commitTx((Result)object)) {
                    ((Result)object).summary = ((Result)object).summary + "; BEGIN without COMMIT: committed at the end of the request (transactions are request-scoped)";
                }
            }
            if (this.depth == 1 && this.txRollbacks != l && ((Result)object).summary.indexOf("rolled back") < 0) {
                ((Result)object).summary = ((Result)object).summary + "; transaction rolled back";
            }
        }
        finally {
            --this.depth;
            if (this.depth == 0 && this.tx != null) {
                this.rollbackTx();
            }
        }
        return object;
    }

    private static boolean isWrite(List<Tok> list) {
        if (list.isEmpty() || list.get((int)0).k != 1) {
            return false;
        }
        String string = list.get((int)0).s.toUpperCase(Locale.ROOT);
        return string.equals("INSERT") || string.equals("REPLACE") || string.equals("UPDATE") || string.equals("DELETE") || string.equals("CALL");
    }

    private static Result error(int n, String string) {
        Result result = new Result();
        result.errorCode = n;
        result.failure = string;
        result.summary = string;
        return result;
    }

    public synchronized int retryDirty() {
        if (this.dirtyTables.isEmpty()) {
            return 0;
        }
        Iterator<String> iterator = this.dirtyTables.iterator();
        while (iterator.hasNext()) {
            Table table = this.tables.get(iterator.next());
            if (table != null && !this.save(table)) continue;
            iterator.remove();
            if (table == null) continue;
            ++this.saveRetriesOk;
            this.say("dbgate sql: retried save of " + table.name + " OK");
        }
        return this.dirtyTables.size();
    }

    public synchronized int dirtyCount() {
        return this.dirtyTables.size();
    }

    private int rollbackTx() {
        Tx tx2 = this.tx;
        this.tx = null;
        if (tx2 == null) {
            return 0;
        }
        tx2.restore();
        ++this.txRollbacks;
        return tx2.snaps.size();
    }

    private boolean commitTx(Result result) {
        Object object;
        Tx tx2 = this.tx;
        this.tx = null;
        if (tx2 == null) {
            return true;
        }
        ArrayList<Table> arrayList = new ArrayList<Table>();
        for (Map.Entry<String, Snap> entry : tx2.snaps.entrySet()) {
            object = this.tables.get(entry.getKey());
            if (object == null || object != entry.getValue().t || ((Table)object).virtualOnly) continue;
            arrayList.add((Table)object);
        }
        if (this.dir == null || arrayList.isEmpty() || (arrayList.size() == 1 ? this.save((Table)arrayList.get(0)) : this.groupSave(arrayList))) {
            ++this.txCommits;
            return true;
        }
        tx2.restore();
        ++this.txRollbacks;
        for (Table table : arrayList) {
            object = tx2.snaps.get(table.name.toLowerCase(Locale.ROOT));
            if (object == null || ((Snap)object).created || this.fileOf(table).isFile()) continue;
            this.dirtyTables.add(table.name.toLowerCase(Locale.ROOT));
        }
        result.errorCode = 1030;
        result.rowsAffected = 0;
        result.rows.clear();
        result.summary = result.failure = "transaction: save of " + arrayList.size() + " table(s) failed (" + this.lastSaveError + "); rolled back";
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean groupSave(List<Table> list) {
        ArrayList<File> arrayList = new ArrayList<File>();
        File file = new File(this.dir, TXN_MARK);
        File file2 = new File(this.dir, "_txn.commit.tmp");
        try {
            for (Table object2 : list) {
                File file3 = new File(this.dir, this.fileOf(object2).getName() + ".txn");
                arrayList.add(file3);
                this.writeTable(object2, file3);
            }
            if (this.crashTxAt == 1) {
                throw new SimulatedCrash("crash after the .txn files, before the commit marker");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try (OutputStreamWriter outputStreamWriter = new OutputStreamWriter((OutputStream)fileOutputStream, "UTF-8");){
                for (Table table : list) {
                    outputStreamWriter.write(this.fileOf(table).getName() + "\n");
                }
                ((Writer)outputStreamWriter).flush();
                AtomicFiles.sync(fileOutputStream);
            }
            AtomicFiles.replace(file2, file);
        }
        catch (IOException iOException) {
            ++this.saveFailures;
            this.lastSaveError = String.valueOf(iOException);
            for (File file4 : arrayList) {
                file4.delete();
            }
            file2.delete();
            this.say("dbgate sql: SAVE FAILED for a transaction over " + list.size() + " tables: " + iOException + " (failure #" + this.saveFailures + "); nothing stored");
            return false;
        }
        for (int i = 0; i < list.size(); ++i) {
            if (this.crashTxAt == 2 && i == 1) {
                throw new SimulatedCrash("crash after the commit marker and the first move");
            }
            Table table = list.get(i);
            try {
                SqlEngine.moveWithRetry((File)arrayList.get(i), this.fileOf(table));
                continue;
            }
            catch (IOException iOException) {
                ++this.saveFailures;
                this.lastSaveError = String.valueOf(iOException);
                this.dirtyTables.add(table.name.toLowerCase(Locale.ROOT));
                ((File)arrayList.get(i)).delete();
                this.say("dbgate sql: SAVE FAILED moving " + ((File)arrayList.get(i)).getName() + " after the commit point: " + iOException + " - table queued for retry (failure #" + this.saveFailures + ")");
            }
        }
        if (!file.delete() && file.exists()) {
            this.say("dbgate sql: could not remove " + file + " (the next start rolls forward nothing: every .txn is gone)");
        }
        AtomicFiles.syncDir(this.dir);
        ++this.txGroupCommits;
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void recoverTransactions() {
        File[] fileArray;
        File file = new File(this.dir, TXN_MARK);
        new File(this.dir, "_txn.commit.tmp").delete();
        if (file.isFile()) {
            int n = 0;
            try {
                try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)new FileInputStream(file), "UTF-8"));){
                    String string;
                    while ((string = bufferedReader.readLine()) != null) {
                        File file2;
                        if (!(string = string.trim()).endsWith(".tsv") || string.indexOf(47) >= 0 || string.indexOf(92) >= 0 || !(file2 = new File(this.dir, string + ".txn")).isFile()) continue;
                        AtomicFiles.replace(file2, new File(this.dir, string));
                        ++n;
                    }
                }
                this.note("rolled forward a committed transaction interrupted by a crash: " + n + " table file(s) moved into place");
                file.delete();
            }
            catch (IOException iOException) {
                this.note("could not roll forward " + file + ": " + iOException + " (left in place)");
            }
        }
        if ((fileArray = this.dir.listFiles()) != null && !file.exists()) {
            for (File file3 : fileArray) {
                if (!file3.getName().endsWith(".tsv.txn") || !file3.delete()) continue;
                this.note("dropped " + file3.getName() + " of a transaction that never reached its commit point (the table is unchanged)");
            }
        }
    }

    private void note(String string) {
        System.err.println("dbgate sql: " + string);
        this.recoveryNotes.add(string);
    }

    private boolean commit(Table table, Snap snap, Result result) {
        if (this.tx != null) {
            this.tx.touch(table, snap);
            return true;
        }
        if (this.save(table)) {
            return true;
        }
        snap.restore();
        if (!snap.created && !this.fileOf(table).isFile()) {
            this.dirtyTables.add(table.name.toLowerCase(Locale.ROOT));
        }
        result.errorCode = 1030;
        result.rowsAffected = 0;
        result.summary = result.failure = "save of table " + table.name + " failed (" + this.lastSaveError + "); statement undone";
        return false;
    }

    private Result executeOne(P p) {
        if (p.kw("SELECT")) {
            p.next();
            return this.selectStatement(p);
        }
        if (p.kw("INSERT") || p.kw("REPLACE")) {
            return this.insert(p);
        }
        if (p.kw("UPDATE")) {
            p.next();
            return this.update(p);
        }
        if (p.kw("DELETE")) {
            p.next();
            return this.delete(p);
        }
        if (p.kw("CALL")) {
            p.next();
            return this.call(p);
        }
        if (this.transactions && (p.kw("START") || p.kw("BEGIN") || p.kw("COMMIT") || p.kw("ROLLBACK"))) {
            return this.txStatement(p);
        }
        if (p.kw("SET") || p.kw("START") || p.kw("BEGIN") || p.kw("COMMIT") || p.kw("ROLLBACK") || p.kw("LOCK") || p.kw("UNLOCK") || p.kw("USE") || p.kw("FLUSH")) {
            Result result = new Result();
            result.summary = "no-op " + p.peek().s.toUpperCase(Locale.ROOT);
            return result;
        }
        throw new Unsupported("statement " + p.peek().s);
    }

    private Result txStatement(P p) {
        String string = p.next().s.toUpperCase(Locale.ROOT);
        if (string.equals("START")) {
            p.expectKw("TRANSACTION");
        } else if (string.equals("ROLLBACK") && p.kw("TO")) {
            throw new Unsupported("ROLLBACK TO SAVEPOINT");
        }
        while (p.peek().k != 5) {
            p.next();
        }
        Result result = new Result();
        if (string.equals("START") || string.equals("BEGIN")) {
            if (this.tx != null && this.tx.implicit) {
                result.summary = "begin: joined the CALL's transaction";
                return result;
            }
            if (this.tx != null && !this.commitTx(result)) {
                return result;
            }
            this.tx = new Tx(false);
            result.summary = "begin transaction";
        } else if (string.equals("COMMIT")) {
            if (this.tx == null) {
                result.summary = "commit: no transaction";
            } else if (this.tx.implicit) {
                result.summary = "commit: deferred to the end of the CALL";
            } else {
                int n = this.tx.snaps.size();
                if (this.commitTx(result)) {
                    result.summary = "commit " + n + " table(s)";
                }
            }
        } else {
            result.summary = "rollback " + this.rollbackTx() + " table(s)";
        }
        return result;
    }

    private Result selectStatement(P p) {
        Result result = this.select(p, null);
        boolean bl = false;
        while (p.acceptKw("UNION")) {
            Object object;
            bl = true;
            boolean bl2 = p.acceptKw("ALL");
            p.acceptKw("DISTINCT");
            p.expectKw("SELECT");
            Result result2 = this.select(p, null);
            if (result2.names.length != result.names.length) {
                throw new Unsupported("UNION column count mismatch");
            }
            for (Object[] objectArray : result2.rows) {
                object = new Object[result.names.length];
                for (int i = 0; i < ((Object[])object).length; ++i) {
                    object[i] = SqlEngine.coerce(objectArray[i], result.types[i]);
                }
                result.rows.add((Object[])object);
            }
            if (bl2) continue;
            HashSet hashSet = new HashSet();
            for (int i = 0; i < result.rows.size(); ++i) {
                object = new StringBuilder();
                for (Object object2 : result.rows.get(i)) {
                    ((StringBuilder)object).append(object2 == null ? "\u0000N" : SqlEngine.groupKey(object2)).append('\u0001');
                }
                if (hashSet.add(((StringBuilder)object).toString())) continue;
                result.rows.remove(i--);
            }
        }
        p.expectEnd();
        if (bl) {
            result.summary = "select union " + result.rows.size() + " row(s) x " + result.names.length + " col(s)";
        }
        return result;
    }

    /*
     * WARNING - void declaration
     */
    private Result select(P p, Ctx ctx) {
        void var24_80;
        Object object;
        int n;
        Object object22;
        ArrayList<String> arrayList;
        Object object6;
        int n2;
        Object object7;
        boolean bl = false;
        if (p.acceptKw("DISTINCT") || p.acceptKw("DISTINCTROW")) {
            bl = true;
        } else {
            p.acceptKw("ALL");
        }
        while (p.acceptKw("SQL_CALC_FOUND_ROWS") || p.acceptKw("SQL_NO_CACHE") || p.acceptKw("SQL_CACHE") || p.acceptKw("HIGH_PRIORITY") || p.acceptKw("STRAIGHT_JOIN")) {
        }
        ArrayList<SelItem> arrayList2 = new ArrayList<SelItem>();
        do {
            object7 = new SelItem();
            if (p.peekOp("*")) {
                p.next();
                ((SelItem)object7).star = "";
            } else if (p.peek().k == 1 && p.peekAt((int)1).k == 4 && p.peekAt((int)1).s.equals(".") && p.peekAt((int)2).k == 4 && p.peekAt((int)2).s.equals("*")) {
                ((SelItem)object7).star = p.next().s;
                p.next();
                p.next();
            } else {
                n2 = p.i;
                ((SelItem)object7).expr = this.expr(p);
                ((SelItem)object7).label = p.acceptKw("AS") ? p.identOrString() : (p.peek().k == 1 && !SqlEngine.isReserved(p.peek()) || p.peek().k == 3 ? p.identOrString() : (((SelItem)object7).expr instanceof Col ? ((Col)((SelItem)object7).expr).name : p.text(n2, p.i)));
            }
            arrayList2.add((SelItem)object7);
        } while (p.acceptOp(","));
        object7 = new ArrayList();
        if (p.acceptKw("FROM")) {
            object7.add(this.fromItem(p, 0));
            while (true) {
                if (p.acceptOp(",")) {
                    object7.add(this.fromItem(p, 0));
                    continue;
                }
                n2 = -1;
                if (p.kw("JOIN") || p.kw("INNER") || p.kw("CROSS")) {
                    p.acceptKw("INNER");
                    p.acceptKw("CROSS");
                    n2 = 1;
                } else if (p.kw("LEFT")) {
                    p.next();
                    p.acceptKw("OUTER");
                    n2 = 2;
                } else if (p.kw("RIGHT") || p.kw("NATURAL") || p.kw("FULL")) {
                    throw new Unsupported(p.peek().s + " JOIN");
                }
                if (n2 < 0) break;
                p.expectKw("JOIN");
                object6 = this.fromItem(p, n2);
                if (p.acceptKw("ON")) {
                    ((FromItem)object6).on = this.expr(p);
                } else if (p.kw("USING")) {
                    throw new Unsupported("JOIN USING");
                }
                object7.add(object6);
            }
        }
        Expr expr = p.acceptKw("WHERE") ? this.expr(p) : null;
        object6 = new ArrayList<Expr>();
        if (p.acceptKw("GROUP")) {
            p.expectKw("BY");
            do {
                object6.add(this.expr(p));
                p.acceptKw("ASC");
                p.acceptKw("DESC");
            } while (p.acceptOp(","));
        }
        Expr expr2 = p.acceptKw("HAVING") ? this.expr(p) : null;
        List<OrderItem> list = this.orderBy(p);
        long[] lArray = this.limit(p);
        if (p.kw("FOR") || p.kw("LOCK")) {
            while (p.peek().k != 5 && !p.kw("UNION")) {
                p.next();
            }
        }
        if (p.peek().k != 5 && !p.kw("UNION")) {
            throw new Unsupported("unexpected '" + p.peek().s + "'");
        }
        Src[] srcArray = new Src[object7.size()];
        for (int i = 0; i < srcArray.length; ++i) {
            srcArray[i] = new Src(((FromItem)object7.get((int)i)).alias, ((FromItem)object7.get((int)i)).table);
        }
        Ctx ctx2 = new Ctx(this, srcArray);
        ctx2.outer = ctx;
        ArrayList<Object[][]> objectArray2 = new ArrayList<Object[][]>();
        objectArray2.add(new Object[srcArray.length][]);
        for (int i = 0; i < srcArray.length; ++i) {
            arrayList = (FromItem)object7.get(i);
            ArrayList<Object[][]> objectArray3 = new ArrayList<Object[][]>();
            for (Object[][] objectArray : objectArray2) {
                boolean bl2 = false;
                for (Object[] objectArray4 : ((FromItem)((Object)arrayList)).table.rows) {
                    object22 = (Object[][])objectArray.clone();
                    object22[i] = objectArray4;
                    if (((FromItem)((Object)arrayList)).on != null) {
                        ctx2.cur = object22;
                        if (!SqlEngine.truth(((FromItem)((Object)arrayList)).on.eval(ctx2))) continue;
                    }
                    bl2 = true;
                    objectArray3.add((Object[][])object22);
                }
                if (bl2 || ((FromItem)((Object)arrayList)).join != 2) continue;
                Object[][] objectArray5 = (Object[][])objectArray.clone();
                objectArray5[i] = null;
                objectArray3.add(objectArray5);
            }
            objectArray2 = objectArray3;
        }
        if (expr != null) {
            ArrayList<Object[][]> arrayList3 = new ArrayList<Object[][]>();
            for (Object[][] objectArray : objectArray2) {
                ctx2.cur = objectArray;
                if (!SqlEngine.truth(expr.eval(ctx2))) continue;
                arrayList3.add(objectArray);
            }
            objectArray2 = arrayList3;
        }
        ArrayList<Expr> arrayList4 = new ArrayList<Expr>();
        arrayList = new ArrayList<String>();
        for (SelItem selItem : arrayList2) {
            if (selItem.star != null) {
                for (int i = 0; i < srcArray.length; ++i) {
                    if (selItem.star.length() > 0 && !srcArray[i].matches(selItem.star)) continue;
                    for (Column column : srcArray[i].table.cols) {
                        arrayList4.add(new Col(srcArray[i].alias, column.name));
                        arrayList.add(column.name);
                    }
                }
                continue;
            }
            arrayList4.add(selItem.expr);
            arrayList.add(selItem.label);
        }
        boolean bl3 = !object6.isEmpty() || expr2 != null && expr2.hasAgg();
        for (Expr expr3 : arrayList4) {
            var16_25 |= expr3.hasAgg();
        }
        for (OrderItem orderItem : list) {
            n |= orderItem.expr.hasAgg() && !object6.isEmpty() ? 1 : 0;
        }
        ArrayList<List<Object>> arrayList3 = new ArrayList<List<Object>>();
        if (n != 0) {
            if (object6.isEmpty()) {
                arrayList3.add(objectArray2);
            } else {
                LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
                for (Object[][] objectArray : objectArray2) {
                    ctx2.cur = objectArray;
                    StringBuilder stringBuilder = new StringBuilder();
                    object22 = object6.iterator();
                    while (object22.hasNext()) {
                        object = (Expr)object22.next();
                        Object object3 = ((Expr)object).eval(ctx2);
                        stringBuilder.append(object3 == null ? "\u0000N" : SqlEngine.groupKey(object3)).append('\u0001');
                    }
                    object22 = (List)linkedHashMap.get(stringBuilder.toString());
                    if (object22 == null) {
                        object22 = new ArrayList();
                        linkedHashMap.put(stringBuilder.toString(), object22);
                    }
                    object22.add(objectArray);
                }
                arrayList3.addAll(linkedHashMap.values());
            }
        } else {
            for (Object[][] objectArray : objectArray2) {
                arrayList3.add(Collections.singletonList(objectArray));
            }
        }
        ArrayList<Object> arrayList5 = new ArrayList<Object>();
        final ArrayList<Object[]> arrayList6 = new ArrayList<Object[]>();
        Object[][] objectArrayArray = new Object[srcArray.length][];
        for (Object object22 : arrayList3) {
            void var24_73;
            ctx2.group = n != 0 ? object22 : null;
            Object object4 = ctx2.cur = object22.isEmpty() ? objectArrayArray : (Object[][])object22.get(0);
            if (expr2 != null && !SqlEngine.truth(expr2.eval(ctx2))) continue;
            object = new Object[arrayList4.size()];
            boolean bl4 = false;
            while (var24_73 < ((Object[])object).length) {
                object[var24_73] = ((Expr)arrayList4.get((int)var24_73)).eval(ctx2);
                ++var24_73;
            }
            Object[] objectArray = new Object[list.size()];
            for (int i = 0; i < objectArray.length; ++i) {
                Expr expr4 = list.get((int)i).expr;
                int n3 = -1;
                if (expr4 instanceof Lit && ((Lit)expr4).v instanceof Long) {
                    n3 = (int)((Long)((Lit)expr4).v - 1L);
                } else if (expr4 instanceof Col && ((Col)expr4).table == null) {
                    for (int j = 0; j < arrayList.size(); ++j) {
                        if (!((String)arrayList.get(j)).equalsIgnoreCase(((Col)expr4).name) || arrayList4.get(j) instanceof Col) continue;
                        n3 = j;
                        break;
                    }
                }
                objectArray[i] = n3 >= 0 && n3 < ((Object)object).length ? object[n3] : expr4.eval(ctx2);
            }
            arrayList5.add(object);
            arrayList6.add(objectArray);
        }
        ctx2.group = null;
        if (bl) {
            HashSet<String> hashSet = new HashSet<String>();
            for (int i = 0; i < arrayList5.size(); ++i) {
                object = new StringBuilder();
                for (Object object5 : (Object[])arrayList5.get(i)) {
                    ((StringBuilder)object).append(object5 == null ? "\u0000N" : SqlEngine.groupKey(object5)).append('\u0001');
                }
                if (hashSet.add(((StringBuilder)object).toString())) continue;
                arrayList5.remove(i);
                arrayList6.remove(i);
                --i;
            }
        }
        if (!list.isEmpty()) {
            Integer[] integerArray = new Integer[arrayList5.size()];
            for (int i = 0; i < integerArray.length; ++i) {
                integerArray[i] = i;
            }
            final List<OrderItem> list2 = list;
            Arrays.sort(integerArray, new Comparator<Integer>(){

                @Override
                public int compare(Integer n, Integer n2) {
                    Object[] objectArray = (Object[])arrayList6.get(n);
                    Object[] objectArray2 = (Object[])arrayList6.get(n2);
                    for (int i = 0; i < objectArray.length; ++i) {
                        int n3 = SqlEngine.compareNullsFirst(objectArray[i], objectArray2[i]);
                        if (n3 == 0) continue;
                        return ((OrderItem)list2.get((int)i)).desc ? -n3 : n3;
                    }
                    return n - n2;
                }
            });
            object = new ArrayList();
            for (Integer n4 : integerArray) {
                object.add((Object[])arrayList5.get(n4));
            }
            arrayList5.clear();
            arrayList5.addAll((Collection<Object>)object);
        }
        Result result = new Result();
        int n5 = (int)Math.min((long)arrayList5.size(), lArray[1]);
        int n6 = (int)Math.min((long)arrayList5.size(), lArray[0] < 0L ? Long.MAX_VALUE : (long)n5 + lArray[0]);
        result.rows = new ArrayList<Object[]>(arrayList5.subList(n5, n6));
        result.names = arrayList.toArray(new String[arrayList.size()]);
        result.types = new Type[result.names.length];
        boolean bl5 = false;
        while (var24_80 < result.types.length) {
            Type type = ((Expr)arrayList4.get((int)var24_80)).type(ctx2);
            if (type == null) {
                for (Object[] objectArray : result.rows) {
                    if (objectArray[var24_80] == null) continue;
                    type = SqlEngine.typeOfValue(objectArray[var24_80]);
                    break;
                }
            }
            if (type == null) {
                type = SqlEngine.heuristicType(result.names[var24_80]);
            }
            result.types[var24_80] = type;
            for (Object[] objectArray : result.rows) {
                objectArray[var24_80] = SqlEngine.coerce(objectArray[var24_80], type);
            }
            ++var24_80;
        }
        result.summary = "select " + result.rows.size() + " row(s) x " + result.names.length + " col(s)";
        return result;
    }

    private FromItem fromItem(P p, int n) {
        Table table;
        if (p.peekOp("(")) {
            p.next();
            if (!p.kw("SELECT")) {
                throw new Unsupported("parenthesised table reference");
            }
            Result result = this.select(new P(this.subQueryTokens(p)), null);
            p.acceptKw("AS");
            String string = p.ident();
            Table table2 = new Table(string);
            table2.virtualOnly = true;
            for (int i = 0; i < result.names.length; ++i) {
                table2.cols.add(new Column(result.names[i], result.types[i]));
            }
            table2.rows.addAll(result.rows);
            FromItem fromItem = new FromItem();
            fromItem.table = table2;
            fromItem.alias = string;
            fromItem.join = n;
            return fromItem;
        }
        FromItem fromItem = new FromItem();
        String string = p.ident();
        if (p.acceptOp(".")) {
            string = p.ident();
        }
        if (this.hook != null) {
            this.hook.beforeUse(this, string.toLowerCase(Locale.ROOT));
        }
        fromItem.table = (table = this.table(string, false)) != null ? table : new Table(string);
        fromItem.alias = string;
        if (p.acceptKw("AS")) {
            fromItem.alias = p.ident();
        } else if (p.peek().k == 1 && !SqlEngine.isReserved(p.peek())) {
            fromItem.alias = p.ident();
        }
        fromItem.join = n;
        return fromItem;
    }

    private List<OrderItem> orderBy(P p) {
        ArrayList<OrderItem> arrayList = new ArrayList<OrderItem>();
        if (p.acceptKw("ORDER")) {
            p.expectKw("BY");
            do {
                OrderItem orderItem = new OrderItem();
                orderItem.expr = this.expr(p);
                if (p.acceptKw("DESC")) {
                    orderItem.desc = true;
                } else {
                    p.acceptKw("ASC");
                }
                arrayList.add(orderItem);
            } while (p.acceptOp(","));
        }
        return arrayList;
    }

    private long[] limit(P p) {
        long[] lArray = new long[]{-1L, 0L};
        if (p.acceptKw("LIMIT")) {
            long l = p.number();
            if (p.acceptOp(",")) {
                lArray[1] = l;
                lArray[0] = p.number();
            } else {
                lArray[0] = l;
                if (p.acceptKw("OFFSET")) {
                    lArray[1] = p.number();
                }
            }
        }
        return lArray;
    }

    private Result insert(P p) {
        Object object;
        ArrayList<String> arrayList;
        boolean bl = p.next().s.equalsIgnoreCase("REPLACE");
        boolean bl2 = false;
        while (p.acceptKw("LOW_PRIORITY") || p.acceptKw("DELAYED") || p.acceptKw("HIGH_PRIORITY")) {
        }
        if (p.acceptKw("IGNORE")) {
            bl2 = true;
        }
        p.acceptKw("INTO");
        String string = p.ident();
        if (p.acceptOp(".")) {
            string = p.ident();
        }
        if (this.hook != null) {
            this.hook.beforeUse(this, string.toLowerCase(Locale.ROOT));
        }
        ArrayList<String> arrayList2 = null;
        ArrayList<List<Expr>> arrayList3 = new ArrayList<List<Expr>>();
        if (p.peekOp("(") && (p.peekAt((int)1).k != 1 || !p.peekAt((int)1).s.equalsIgnoreCase("SELECT"))) {
            p.next();
            arrayList2 = new ArrayList<String>();
            do {
                arrayList2.add(p.ident());
            } while (p.acceptOp(","));
            p.expectOp(")");
        }
        if (p.acceptKw("VALUES") || p.acceptKw("VALUE")) {
            do {
                p.expectOp("(");
                arrayList = new ArrayList<String>();
                if (!p.peekOp(")")) {
                    do {
                        arrayList.add((String)((Object)this.expr(p)));
                    } while (p.acceptOp(","));
                }
                p.expectOp(")");
                arrayList3.add(arrayList);
            } while (p.acceptOp(","));
        } else if (p.acceptKw("SET")) {
            arrayList2 = new ArrayList();
            arrayList = new ArrayList();
            do {
                arrayList2.add(p.ident());
                p.expectOp("=");
                arrayList.add((String)((Object)this.expr(p)));
            } while (p.acceptOp(","));
            arrayList3.add(arrayList);
        } else {
            throw new Unsupported("INSERT ... SELECT");
        }
        arrayList = new ArrayList();
        ArrayList<Expr> arrayList4 = new ArrayList<Expr>();
        if (p.acceptKw("ON")) {
            p.expectKw("DUPLICATE");
            p.expectKw("KEY");
            p.expectKw("UPDATE");
            do {
                object = p.ident();
                if (p.acceptOp(".")) {
                    object = p.ident();
                }
                arrayList.add((String)object);
                p.expectOp("=");
                arrayList4.add(this.expr(p));
            } while (p.acceptOp(","));
        }
        p.expectEnd();
        object = this.table(string, false);
        Ctx ctx = new Ctx(this, new Src[0]);
        boolean bl3 = false;
        if (object == null) {
            if (arrayList2 == null) {
                throw new Unsupported("INSERT without column list into unknown table " + string);
            }
            object = this.table(string, true);
            bl3 = true;
        }
        Snap snap = new Snap((Table)object, bl3);
        try {
            return this.insertRows((Table)object, snap, arrayList2, arrayList3, arrayList, arrayList4, ctx, bl, bl2);
        }
        catch (RuntimeException runtimeException) {
            snap.restore();
            throw runtimeException;
        }
    }

    private Result insertRows(Table table, Snap snap, List<String> list, List<List<Expr>> list2, List<String> list3, List<Expr> list4, Ctx ctx, boolean bl, boolean bl2) {
        if (list == null) {
            list = new ArrayList<String>();
            for (Column object2 : table.cols) {
                list.add(object2.name);
            }
        }
        int n = 0;
        for (List<Expr> list5 : list2) {
            int n2;
            Object object;
            if (list5.size() != list.size()) {
                snap.restore();
                object = new Result();
                object.errorCode = 1136;
                object.failure = object.summary = "insert: column count mismatch (" + list5.size() + " values, " + list.size() + " columns in " + table.name + ")";
                return object;
            }
            object = new Object[list.size()];
            for (int i = 0; i < ((Object[])object).length; ++i) {
                object[i] = list5.get(i).eval(ctx);
            }
            int[] nArray = new int[list.size()];
            for (int i = 0; i < nArray.length; ++i) {
                nArray[i] = table.ensureColumn(list.get(i), object[i] == null ? null : SqlEngine.typeOfValue(object[i]));
            }
            Object[] objectArray = new Object[table.cols.size()];
            for (n2 = 0; n2 < nArray.length; ++n2) {
                objectArray[nArray[n2]] = SqlEngine.coerce(object[n2], table.cols.get((int)nArray[n2]).type);
            }
            if (table.autoCol != null) {
                long result;
                n2 = table.col(table.autoCol);
                if (objectArray[n2] == null || objectArray[n2] instanceof Long && (Long)objectArray[n2] == 0L) {
                    objectArray[n2] = SqlEngine.coerce(table.nextAuto, table.cols.get((int)n2).type);
                }
                long l = result = objectArray[n2] instanceof Long ? (Long)objectArray[n2] : 0L;
                if (result >= table.nextAuto) {
                    table.nextAuto = result + 1L;
                }
                this.lastInsertId = result;
            }
            if ((n2 = this.findDuplicate(table, objectArray)) >= 0) {
                if (bl) {
                    table.rows.remove(n2);
                    table.rows.add(objectArray);
                    n += 2;
                    continue;
                }
                if (!list3.isEmpty()) {
                    Object[] objectArray2 = table.rows.get(n2);
                    Ctx ctx2 = new Ctx(this, new Src[]{new Src(table.name, table)});
                    ctx2.cur = new Object[][]{objectArray2};
                    ctx2.insertTable = table;
                    ctx2.insertRow = objectArray;
                    Object[] objectArray3 = (Object[])objectArray2.clone();
                    for (int i = 0; i < list3.size(); ++i) {
                        int n3 = table.ensureColumn(list3.get(i), null);
                        if (n3 >= objectArray3.length) {
                            objectArray3 = Arrays.copyOf(objectArray3, table.cols.size());
                        }
                        objectArray3[n3] = SqlEngine.coerce(list4.get(i).eval(ctx2), table.cols.get((int)n3).type);
                    }
                    table.rows.set(n2, objectArray3);
                    n += 2;
                    continue;
                }
                if (bl2) continue;
                snap.restore();
                Result result = new Result();
                result.errorCode = 1062;
                result.summary = "insert: duplicate key in " + table.name;
                return result;
            }
            table.rows.add(objectArray);
            ++n;
        }
        Result result = new Result();
        result.rowsAffected = n;
        result.summary = (bl ? "replace " : "insert ") + n + " into " + table.name;
        if (n > 0 || snap.created || table.cols.size() != snap.cols.size() || table.nextAuto != snap.nextAuto) {
            this.commit(table, snap, result);
        }
        return result;
    }

    private int findDuplicate(Table table, Object[] objectArray) {
        int n;
        if (table.key == null) {
            return -1;
        }
        int[] nArray = new int[table.key.length];
        for (n = 0; n < nArray.length; ++n) {
            nArray[n] = table.col(table.key[n]);
            if (nArray[n] >= 0) continue;
            return -1;
        }
        for (n = 0; n < table.rows.size(); ++n) {
            Object[] objectArray2 = table.rows.get(n);
            boolean bl = true;
            for (int n2 : nArray) {
                Object object;
                Object object2 = n2 < objectArray2.length ? objectArray2[n2] : null;
                Object object3 = object = n2 < objectArray.length ? objectArray[n2] : null;
                if (object2 != null && object != null && SqlEngine.compare(object2, object) == 0) continue;
                bl = false;
                break;
            }
            if (!bl) continue;
            return n;
        }
        return -1;
    }

    private Result update(P p) {
        int n;
        String string;
        p.acceptKw("LOW_PRIORITY");
        p.acceptKw("IGNORE");
        String string2 = p.ident();
        if (p.acceptOp(".")) {
            string2 = p.ident();
        }
        String string3 = string2;
        if (p.peek().k == 1 && !p.kw("SET")) {
            p.acceptKw("AS");
            string3 = p.ident();
        }
        if (p.peekOp(",") || p.kw("JOIN") || p.kw("LEFT") || p.kw("INNER")) {
            throw new Unsupported("multi-table UPDATE");
        }
        if (this.hook != null) {
            this.hook.beforeUse(this, string2.toLowerCase(Locale.ROOT));
        }
        p.expectKw("SET");
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<Expr> arrayList2 = new ArrayList<Expr>();
        do {
            string = p.ident();
            if (p.acceptOp(".")) {
                string = p.ident();
            }
            arrayList.add(string);
            p.expectOp("=");
            arrayList2.add(this.expr(p));
        } while (p.acceptOp(","));
        string = p.acceptKw("WHERE") ? this.expr(p) : null;
        this.orderBy(p);
        long[] lArray = this.limit(p);
        p.expectEnd();
        Table table = this.table(string2, false);
        Result result = new Result();
        if (table == null) {
            result.summary = "update: no table " + string2 + " (0 rows)";
            return result;
        }
        Snap snap = new Snap(table, false);
        ArrayList<Integer> arrayList3 = new ArrayList<Integer>();
        ArrayList<Object[]> arrayList4 = new ArrayList<Object[]>();
        try {
            int[] nArray = new int[arrayList.size()];
            for (int i = 0; i < nArray.length; ++i) {
                nArray[i] = table.ensureColumn((String)arrayList.get(i), null);
            }
            Ctx ctx = new Ctx(this, new Src[]{new Src(string3, table)});
            for (int i = 0; i < table.rows.size() && (lArray[0] < 0L || (long)arrayList3.size() < lArray[0]); ++i) {
                Object[] objectArray = table.rows.get(i);
                ctx.cur = new Object[][]{objectArray};
                if (string != null && !SqlEngine.truth(((Expr)((Object)string)).eval(ctx))) continue;
                Object[] objectArray2 = (Object[])objectArray.clone();
                for (int j = 0; j < nArray.length; ++j) {
                    objectArray2[nArray[j]] = SqlEngine.coerce(((Expr)arrayList2.get(j)).eval(ctx), table.cols.get((int)nArray[j]).type);
                }
                arrayList3.add(i);
                arrayList4.add(objectArray2);
            }
        }
        catch (RuntimeException runtimeException) {
            snap.restore();
            throw runtimeException;
        }
        for (n = 0; n < arrayList3.size(); ++n) {
            table.rows.set((Integer)arrayList3.get(n), (Object[])arrayList4.get(n));
        }
        result.rowsAffected = n = arrayList3.size();
        result.summary = "update " + n + " in " + table.name;
        if (n > 0) {
            this.commit(table, snap, result);
        } else if (table.cols.size() != snap.cols.size()) {
            snap.restore();
        }
        return result;
    }

    private Result delete(P p) {
        p.acceptKw("LOW_PRIORITY");
        p.acceptKw("QUICK");
        p.acceptKw("IGNORE");
        p.expectKw("FROM");
        String string = p.ident();
        if (p.acceptOp(".")) {
            string = p.ident();
        }
        if (p.peekOp(",") || p.kw("USING") || p.kw("JOIN")) {
            throw new Unsupported("multi-table DELETE");
        }
        if (this.hook != null) {
            this.hook.beforeUse(this, string.toLowerCase(Locale.ROOT));
        }
        Expr expr = p.acceptKw("WHERE") ? this.expr(p) : null;
        this.orderBy(p);
        long[] lArray = this.limit(p);
        p.expectEnd();
        Table table = this.table(string, false);
        Result result = new Result();
        if (table == null) {
            result.summary = "delete: no table " + string + " (0 rows)";
            return result;
        }
        Snap snap = new Snap(table, false);
        Ctx ctx = new Ctx(this, new Src[]{new Src(string, table)});
        ArrayList<Object[]> arrayList = new ArrayList<Object[]>(table.rows.size());
        int n = 0;
        for (int i = 0; i < table.rows.size(); ++i) {
            Object[] objectArray = table.rows.get(i);
            if (lArray[0] >= 0L && (long)n >= lArray[0]) {
                arrayList.add(objectArray);
                continue;
            }
            ctx.cur = new Object[][]{objectArray};
            if (expr != null && !SqlEngine.truth(expr.eval(ctx))) {
                arrayList.add(objectArray);
                continue;
            }
            ++n;
        }
        result.rowsAffected = n;
        result.summary = "delete " + n + " from " + table.name;
        if (n > 0) {
            table.rows.clear();
            table.rows.addAll(arrayList);
            this.commit(table, snap, result);
        }
        return result;
    }

    private Result call(P p) {
        Result result;
        String string = p.ident();
        if (p.acceptOp(".")) {
            string = p.ident();
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Ctx ctx = new Ctx(this, new Src[0]);
        if (p.acceptOp("(")) {
            if (!p.peekOp(")")) {
                do {
                    arrayList.add(this.expr(p).eval(ctx));
                } while (p.acceptOp(","));
            }
            p.expectOp(")");
        }
        p.expectEnd();
        Procedure procedure = this.procedures.get(string.toLowerCase(Locale.ROOT));
        if (procedure == null) {
            throw new Unsupported("procedure " + string);
        }
        long l = this.saveFailures;
        Tx tx2 = null;
        if (this.transactions && this.tx == null) {
            tx2 = this.tx = new Tx(true);
        }
        try {
            result = procedure.call(this, arrayList);
        }
        catch (RuntimeException runtimeException) {
            if (tx2 != null && this.tx == tx2) {
                this.rollbackTx();
            }
            throw runtimeException;
        }
        if (result.summary.length() == 0) {
            result.summary = "call " + string + " -> " + result.rows.size() + " row(s)";
        }
        if (tx2 != null && this.tx == tx2) {
            if (result.errorCode != 0) {
                result.summary = result.summary + " (transaction rolled back: " + this.rollbackTx() + " table(s))";
            } else {
                this.commitTx(result);
            }
        }
        if (this.saveFailures != l && result.errorCode == 0) {
            result.errorCode = 1030;
            result.failure = "call " + string + ": a table save failed (" + this.lastSaveError + ")";
        }
        return result;
    }

    static boolean isReserved(Tok tok) {
        return tok.k == 1 && !tok.quoted && RESERVED.contains(tok.s.toUpperCase(Locale.ROOT));
    }

    private Expr expr(P p) {
        Expr expr = this.andExpr(p);
        while (p.acceptKw("OR") || p.acceptOp("||")) {
            expr = new Bin("OR", expr, this.andExpr(p));
        }
        if (p.kw("XOR")) {
            throw new Unsupported("XOR");
        }
        return expr;
    }

    private Expr andExpr(P p) {
        Expr expr = this.notExpr(p);
        while (p.acceptKw("AND") || p.acceptOp("&&")) {
            expr = new Bin("AND", expr, this.notExpr(p));
        }
        return expr;
    }

    private Expr notExpr(P p) {
        if (p.acceptKw("NOT") || p.acceptOp("!")) {
            return new Un("NOT", this.notExpr(p));
        }
        return this.predicate(p);
    }

    private Expr predicate(P p) {
        boolean bl;
        Expr expr = this.bitOr(p);
        while (true) {
            ArrayList<Expr> arrayList;
            Tok tok = p.peek();
            if (tok.k == 4 && (tok.s.equals("=") || tok.s.equals("<>") || tok.s.equals("!=") || tok.s.equals("<") || tok.s.equals(">") || tok.s.equals("<=") || tok.s.equals(">=") || tok.s.equals("<=>"))) {
                p.next();
                if (p.kw("ANY") || p.kw("ALL") || p.kw("SOME")) {
                    throw new Unsupported("quantified comparison");
                }
                expr = new Bin(tok.s, expr, this.bitOr(p));
                continue;
            }
            if (p.acceptKw("IS")) {
                bl = p.acceptKw("NOT");
                if (p.acceptKw("NULL")) {
                    expr = new Pred("ISNULL", bl, expr, null);
                    continue;
                }
                if (p.acceptKw("TRUE")) {
                    expr = new Bin(bl ? "<>" : "=", expr, new Lit(1L));
                    continue;
                }
                if (p.acceptKw("FALSE")) {
                    expr = new Bin(bl ? "<>" : "=", expr, new Lit(0L));
                    continue;
                }
                throw new Unsupported("IS " + p.peek().s);
            }
            bl = false;
            if (p.kw("NOT") && (p.peekAt((int)1).s.equalsIgnoreCase("IN") || p.peekAt((int)1).s.equalsIgnoreCase("LIKE") || p.peekAt((int)1).s.equalsIgnoreCase("BETWEEN"))) {
                p.next();
                bl = true;
            }
            if (p.acceptKw("IN")) {
                p.expectOp("(");
                if (p.kw("SELECT")) {
                    arrayList = new ArrayList();
                    arrayList.add(new SubQuery(this.subQueryTokens(p)));
                    expr = new Pred("IN", bl, expr, arrayList);
                    continue;
                }
                arrayList = new ArrayList();
                do {
                    arrayList.add(this.expr(p));
                } while (p.acceptOp(","));
                p.expectOp(")");
                expr = new Pred("IN", bl, expr, arrayList);
                continue;
            }
            if (p.acceptKw("LIKE")) {
                arrayList = new ArrayList<Expr>();
                arrayList.add(this.bitOr(p));
                if (p.acceptKw("ESCAPE")) {
                    this.bitOr(p);
                }
                expr = new Pred("LIKE", bl, expr, arrayList);
                continue;
            }
            if (!p.acceptKw("BETWEEN")) break;
            arrayList = new ArrayList();
            arrayList.add(this.bitOr(p));
            p.expectKw("AND");
            arrayList.add(this.bitOr(p));
            expr = new Pred("BETWEEN", bl, expr, arrayList);
        }
        if (bl) {
            throw new Unsupported("NOT " + p.peek().s);
        }
        if (p.kw("REGEXP") || p.kw("RLIKE") || p.kw("SOUNDS")) {
            throw new Unsupported(p.peek().s);
        }
        return expr;
    }

    private Expr bitOr(P p) {
        Expr expr = this.bitAnd(p);
        while (p.acceptOp("|")) {
            expr = new Bin("|", expr, this.bitAnd(p));
        }
        return expr;
    }

    private Expr bitAnd(P p) {
        Expr expr = this.addExpr(p);
        while (p.acceptOp("&")) {
            expr = new Bin("&", expr, this.addExpr(p));
        }
        return expr;
    }

    private Expr addExpr(P p) {
        Expr expr = this.mulExpr(p);
        while (true) {
            if (p.acceptOp("+")) {
                expr = new Bin("+", expr, this.mulExpr(p));
                continue;
            }
            if (!p.acceptOp("-")) break;
            expr = new Bin("-", expr, this.mulExpr(p));
        }
        return expr;
    }

    private Expr mulExpr(P p) {
        Expr expr = this.unary(p);
        while (true) {
            if (p.acceptOp("*")) {
                expr = new Bin("*", expr, this.unary(p));
                continue;
            }
            if (p.acceptOp("/")) {
                expr = new Bin("/", expr, this.unary(p));
                continue;
            }
            if (p.acceptOp("%")) {
                expr = new Bin("%", expr, this.unary(p));
                continue;
            }
            if (p.acceptKw("DIV")) {
                expr = new Bin("DIV", expr, this.unary(p));
                continue;
            }
            if (!p.acceptKw("MOD")) break;
            expr = new Bin("MOD", expr, this.unary(p));
        }
        return expr;
    }

    private Expr unary(P p) {
        if (p.acceptOp("-")) {
            Expr expr = this.unary(p);
            if (expr instanceof Lit && ((Lit)expr).v instanceof Long) {
                return new Lit(-((Long)((Lit)expr).v).longValue());
            }
            if (expr instanceof Lit && ((Lit)expr).v instanceof Double) {
                return new Lit(-((Double)((Lit)expr).v).doubleValue());
            }
            return new Un("-", expr);
        }
        if (p.acceptOp("+")) {
            return this.unary(p);
        }
        if (p.acceptKw("BINARY")) {
            return this.unary(p);
        }
        Expr expr = this.primary(p);
        while (p.acceptKw("COLLATE")) {
            String string = p.ident().toLowerCase(Locale.ROOT);
            if (string.equals("utf8_general_ci") || string.equals("utf8mb3_general_ci") || string.equals("utf8mb4_general_ci")) continue;
            throw new Unsupported("Unsupported collation " + string);
        }
        return expr;
    }

    private List<Tok> subQueryTokens(P p) {
        p.expectKw("SELECT");
        ArrayList<Tok> arrayList = new ArrayList<Tok>();
        int n = 0;
        while (true) {
            Tok tok = p.peek();
            if (tok.k == 5) {
                throw new Unsupported("unterminated sub-query");
            }
            if (tok.k == 4 && tok.s.equals("(")) {
                ++n;
            } else if (tok.k == 4 && tok.s.equals(")")) {
                if (n == 0) break;
                --n;
            }
            arrayList.add(p.next());
        }
        p.next();
        arrayList.add(new Tok(5, "", false));
        return arrayList;
    }

    private Expr primary(P p) {
        Tok tok = p.next();
        if (tok.k == 2) {
            if (tok.s.indexOf(46) >= 0 || tok.s.indexOf(101) >= 0 || tok.s.indexOf(69) >= 0) {
                return new Lit(Double.valueOf(tok.s));
            }
            try {
                return new Lit(Long.valueOf(tok.s));
            }
            catch (NumberFormatException numberFormatException) {
                return new Lit(Double.valueOf(tok.s));
            }
        }
        if (tok.k == 3) {
            return new Lit(tok.s);
        }
        if (tok.k == 4 && tok.s.equals("(")) {
            if (p.kw("SELECT")) {
                return new SubQuery(this.subQueryTokens(p));
            }
            Expr expr = this.expr(p);
            if (p.peekOp(",")) {
                throw new Unsupported("row constructor");
            }
            p.expectOp(")");
            return expr;
        }
        if (tok.k != 1) {
            throw new Unsupported("unexpected '" + tok.s + "'");
        }
        String string = tok.s.toUpperCase(Locale.ROOT);
        if (!tok.quoted) {
            if (string.equals("NULL")) {
                return new Lit(null);
            }
            if (string.equals("TRUE")) {
                return new Lit(1L);
            }
            if (string.equals("FALSE")) {
                return new Lit(0L);
            }
            if (string.equals("INTERVAL")) {
                Expr expr = this.bitOr(p);
                String string2 = p.ident().toUpperCase(Locale.ROOT);
                return new Interval(expr, string2);
            }
            if (string.equals("EXISTS")) {
                throw new Unsupported(string);
            }
            if (string.equals("CASE")) {
                Case case_ = new Case();
                if (!p.kw("WHEN")) {
                    case_.subject = this.expr(p);
                }
                while (p.acceptKw("WHEN")) {
                    case_.whens.add(this.expr(p));
                    p.expectKw("THEN");
                    case_.thens.add(this.expr(p));
                }
                if (p.acceptKw("ELSE")) {
                    case_.otherwise = this.expr(p);
                }
                p.expectKw("END");
                return case_;
            }
            if ((string.equals("CURRENT_TIMESTAMP") || string.equals("CURRENT_DATE") || string.equals("LOCALTIMESTAMP")) && !p.peekOp("(")) {
                return new Func(string, new ArrayList<Expr>(), false, false);
            }
            if (p.peekOp("(")) {
                p.next();
                if (string.equals("CAST") || string.equals("CONVERT")) {
                    Type type;
                    Expr expr = this.expr(p);
                    if (string.equals("CAST") ? p.acceptKw("AS") : p.acceptOp(",")) {
                        StringBuilder stringBuilder = new StringBuilder(p.next().s);
                        if (stringBuilder.toString().equalsIgnoreCase("UNSIGNED") || stringBuilder.toString().equalsIgnoreCase("SIGNED")) {
                            p.acceptKw("INTEGER");
                            p.acceptKw("INT");
                        }
                        if (p.acceptOp("(")) {
                            while (!p.acceptOp(")")) {
                                p.next();
                            }
                        }
                        type = Type.parse(stringBuilder.toString());
                    } else if (string.equals("CONVERT") && p.acceptKw("USING")) {
                        String string3 = p.ident().toLowerCase(Locale.ROOT);
                        if (!(string3.equals("utf8") || string3.equals("utf8mb3") || string3.equals("utf8mb4"))) {
                            throw new Unsupported("Unsupported CONVERT charset " + string3);
                        }
                        type = Type.STRING;
                    } else {
                        throw new Unsupported("CAST/CONVERT requires a type or supported charset");
                    }
                    p.expectOp(")");
                    return new Cast(expr, type);
                }
                boolean bl = false;
                boolean bl2 = false;
                ArrayList<Expr> arrayList = new ArrayList<Expr>();
                String string4 = ",";
                if (AGGS.contains(string)) {
                    bl = p.acceptKw("DISTINCT");
                    p.acceptKw("ALL");
                }
                if (p.peekOp("*")) {
                    p.next();
                    bl2 = true;
                } else if (!p.peekOp(")")) {
                    do {
                        arrayList.add(this.expr(p));
                    } while (p.acceptOp(","));
                }
                if (string.equals("GROUP_CONCAT")) {
                    if (p.kw("ORDER")) {
                        throw new Unsupported("GROUP_CONCAT ORDER BY");
                    }
                    if (p.acceptKw("SEPARATOR")) {
                        string4 = SqlEngine.asString(((Lit)this.primary((P)p)).v);
                    }
                }
                p.expectOp(")");
                Func func = new Func(string, arrayList, bl2, bl);
                func.separator = string4;
                if (func.isAgg() && !bl2 && arrayList.size() != 1 && !string.equals("GROUP_CONCAT")) {
                    throw new Unsupported(string + " with " + arrayList.size() + " args");
                }
                return func;
            }
        }
        if (p.acceptOp(".")) {
            Tok tok2 = p.next();
            if (tok2.k != 1) {
                throw new Unsupported("bad column after " + tok.s + ".");
            }
            if (p.acceptOp(".")) {
                return new Col(tok2.s, p.ident());
            }
            return new Col(tok.s, tok2.s);
        }
        return new Col(null, tok.s);
    }

    static List<Tok> lex(String string) {
        ArrayList<Tok> arrayList = new ArrayList<Tok>();
        int n = string.length();
        int n2 = 0;
        while (n2 < n) {
            Tok tok;
            int n3;
            char c = string.charAt(n2);
            if (Character.isWhitespace(c)) {
                ++n2;
                continue;
            }
            if (c == '-' && n2 + 1 < n && string.charAt(n2 + 1) == '-' && (n2 + 2 >= n || Character.isWhitespace(string.charAt(n2 + 2)))) {
                while (n2 < n && string.charAt(n2) != '\n') {
                    ++n2;
                }
                continue;
            }
            if (c == '#') {
                while (n2 < n && string.charAt(n2) != '\n') {
                    ++n2;
                }
                continue;
            }
            if (c == '/' && n2 + 1 < n && string.charAt(n2 + 1) == '*') {
                n3 = string.indexOf("*/", n2 + 2);
                n2 = n3 < 0 ? n : n3 + 2;
                continue;
            }
            n3 = n2;
            if (Character.isLetter(c) || c == '_' || c == '$' || c == '@') {
                while (n2 < n && (Character.isLetterOrDigit(string.charAt(n2)) || string.charAt(n2) == '_' || string.charAt(n2) == '$' || string.charAt(n2) == '@')) {
                    ++n2;
                }
                tok = new Tok(1, string.substring(n3, n2), false);
            } else if (c == '`') {
                int n4 = string.indexOf(96, n2 + 1);
                if (n4 < 0) {
                    n4 = n;
                }
                tok = new Tok(1, string.substring(n2 + 1, n4), true);
                n2 = Math.min(n, n4 + 1);
            } else if (Character.isDigit(c) || c == '.' && n2 + 1 < n && Character.isDigit(string.charAt(n2 + 1)) && (arrayList.isEmpty() || ((Tok)arrayList.get((int)(arrayList.size() - 1))).k == 4 && !((Tok)arrayList.get((int)(arrayList.size() - 1))).s.equals(")"))) {
                while (n2 < n && (Character.isDigit(string.charAt(n2)) || string.charAt(n2) == '.')) {
                    ++n2;
                }
                if (n2 < n && (string.charAt(n2) == 'e' || string.charAt(n2) == 'E') && n2 + 1 < n && (Character.isDigit(string.charAt(n2 + 1)) || (string.charAt(n2 + 1) == '-' || string.charAt(n2 + 1) == '+') && n2 + 2 < n && Character.isDigit(string.charAt(n2 + 2)))) {
                    n2 += 2;
                    while (n2 < n && Character.isDigit(string.charAt(n2))) {
                        ++n2;
                    }
                }
                if (n2 < n && (Character.isLetter(string.charAt(n2)) || string.charAt(n2) == '_')) {
                    while (n2 < n && (Character.isLetterOrDigit(string.charAt(n2)) || string.charAt(n2) == '_')) {
                        ++n2;
                    }
                    tok = new Tok(1, string.substring(n3, n2), false);
                } else {
                    tok = new Tok(2, string.substring(n3, n2), false);
                }
            } else if (c == '\'' || c == '\"') {
                StringBuilder stringBuilder = new StringBuilder();
                ++n2;
                while (n2 < n) {
                    char c2 = string.charAt(n2);
                    if (c2 == '\\' && n2 + 1 < n) {
                        char c3 = string.charAt(n2 + 1);
                        switch (c3) {
                            case 'n': {
                                stringBuilder.append('\n');
                                break;
                            }
                            case 't': {
                                stringBuilder.append('\t');
                                break;
                            }
                            case 'r': {
                                stringBuilder.append('\r');
                                break;
                            }
                            case '0': {
                                stringBuilder.append('\u0000');
                                break;
                            }
                            case 'Z': {
                                stringBuilder.append('\u001a');
                                break;
                            }
                            case 'b': {
                                stringBuilder.append('\b');
                                break;
                            }
                            default: {
                                stringBuilder.append(c3);
                            }
                        }
                        n2 += 2;
                        continue;
                    }
                    if (c2 == c) {
                        if (n2 + 1 < n && string.charAt(n2 + 1) == c) {
                            stringBuilder.append(c);
                            n2 += 2;
                            continue;
                        }
                        ++n2;
                        break;
                    }
                    stringBuilder.append(c2);
                    ++n2;
                }
                tok = new Tok(3, stringBuilder.toString(), false);
            } else {
                String string2;
                String string3 = null;
                if (n2 + 2 < n && string.substring(n2, n2 + 3).equals("<=>")) {
                    string3 = "<=>";
                } else if (n2 + 1 < n && ((string2 = string.substring(n2, n2 + 2)).equals("<=") || string2.equals(">=") || string2.equals("<>") || string2.equals("!=") || string2.equals("||") || string2.equals("&&") || string2.equals(":="))) {
                    string3 = string2;
                }
                if (string3 == null) {
                    string3 = String.valueOf(c);
                }
                n2 += string3.length();
                tok = new Tok(4, string3, false);
            }
            tok.pos = n3;
            arrayList.add(tok);
        }
        Tok tok = new Tok(5, "", false);
        tok.pos = n;
        arrayList.add(tok);
        return arrayList;
    }

    static Type typeOfValue(Object object) {
        if (object instanceof Long) {
            long l = (Long)object;
            return l >= Integer.MIN_VALUE && l <= Integer.MAX_VALUE ? Type.INT : Type.BIGINT;
        }
        if (object instanceof Double) {
            return Type.DOUBLE;
        }
        return Type.STRING;
    }

    static Type heuristicType(String string) {
        String string2 = string.toLowerCase(Locale.ROOT);
        int n = string2.lastIndexOf(46);
        if (n >= 0) {
            string2 = string2.substring(n + 1);
        }
        if (string2.endsWith("guid")) {
            return Type.BIGINT;
        }
        if (string2.startsWith("count(") || string2.startsWith("sum(")) {
            return Type.BIGINT;
        }
        if (string2.endsWith("id") || string2.startsWith("max(") || string2.startsWith("min(") || string2.equals("race") || string2.equals("gender") || string2.equals("enabled") || string2.endsWith("count") || string2.endsWith("level") || string2.equals("state")) {
            return Type.INT;
        }
        return Type.STRING;
    }

    static Object coerce(Object object, Type type) {
        if (object == null || type == null) {
            return object;
        }
        switch (type.ordinal()) {
            case 0: 
            case 1: {
                if (object instanceof Long) {
                    return object;
                }
                Number number = SqlEngine.toNumber(object);
                return number instanceof Long ? (Number)number : (Number)Math.round(number.doubleValue());
            }
            case 2: 
            case 3: {
                return object instanceof Double ? object : Double.valueOf(SqlEngine.toNumber(object).doubleValue());
            }
        }
        return SqlEngine.asString(object);
    }

    static String asString(Object object) {
        double d;
        if (object instanceof Double && (d = ((Double)object).doubleValue()) == Math.rint(d) && Math.abs(d) < 1.0E15) {
            return String.valueOf((long)d);
        }
        return String.valueOf(object);
    }

    static Number toNumber(Object object) {
        if (object instanceof Long || object instanceof Double) {
            return (Number)object;
        }
        if (object instanceof Number) {
            return ((Number)object).doubleValue();
        }
        String string = String.valueOf(object).trim();
        int n = 0;
        boolean bl = false;
        boolean bl2 = false;
        if (n < string.length() && (string.charAt(n) == '-' || string.charAt(n) == '+')) {
            ++n;
        }
        while (n < string.length()) {
            char c = string.charAt(n);
            if (Character.isDigit(c)) {
                bl2 = true;
            } else {
                if (c != '.' || bl) break;
                bl = true;
            }
            ++n;
        }
        if (!bl2) {
            return 0L;
        }
        String string2 = string.substring(0, n);
        try {
            return bl ? (Number)Double.valueOf(string2) : (Number)Long.valueOf(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return Double.valueOf(string2);
        }
    }

    static boolean truth(Object object) {
        if (object == null) {
            return false;
        }
        return SqlEngine.toNumber(object).doubleValue() != 0.0;
    }

    static boolean isNumeric(Object object) {
        return object instanceof Long || object instanceof Double;
    }

    static int compare(Object object, Object object2) {
        if (object == null || object2 == null) {
            return object == object2 ? 0 : (object == null ? -1 : 1);
        }
        if (SqlEngine.isNumeric(object) || SqlEngine.isNumeric(object2)) {
            Number number = SqlEngine.toNumber(object);
            Number number2 = SqlEngine.toNumber(object2);
            if (number instanceof Long && number2 instanceof Long) {
                long l;
                long l2 = (Long)number;
                return l2 < (l = ((Long)number2).longValue()) ? -1 : (l2 == l ? 0 : 1);
            }
            return Double.compare(number.doubleValue(), number2.doubleValue());
        }
        return SqlEngine.asString(object).compareToIgnoreCase(SqlEngine.asString(object2));
    }

    static int compareNullsFirst(Object object, Object object2) {
        if (object == null || object2 == null) {
            return object == object2 ? 0 : (object == null ? -1 : 1);
        }
        return SqlEngine.compare(object, object2);
    }

    static String groupKey(Object object) {
        if (SqlEngine.isNumeric(object)) {
            Number number = (Number)object;
            return number instanceof Long ? "n" + number : "n" + (number.doubleValue() == Math.rint(number.doubleValue()) ? String.valueOf((long)number.doubleValue()) : String.valueOf(number));
        }
        return "s" + SqlEngine.asString(object).toLowerCase(Locale.ROOT);
    }

    static boolean like(String string, String string2) {
        return SqlEngine.likeAt(string.toLowerCase(Locale.ROOT), 0, string2.toLowerCase(Locale.ROOT), 0);
    }

    private static boolean likeAt(String string, int n, String string2, int n2) {
        while (n2 < string2.length()) {
            char c = string2.charAt(n2);
            if (c == '%') {
                while (n2 < string2.length() && string2.charAt(n2) == '%') {
                    ++n2;
                }
                if (n2 == string2.length()) {
                    return true;
                }
                for (int i = n; i <= string.length(); ++i) {
                    if (!SqlEngine.likeAt(string, i, string2, n2)) continue;
                    return true;
                }
                return false;
            }
            if (n >= string.length()) {
                return false;
            }
            if (c == '\\' && n2 + 1 < string2.length()) {
                c = string2.charAt(++n2);
                if (string.charAt(n) != c) {
                    return false;
                }
            } else if (c != '_' && string.charAt(n) != c) {
                return false;
            }
            ++n;
            ++n2;
        }
        return n == string.length();
    }

    static String formatDateTime(long l) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT);
        return simpleDateFormat.format(new Date(l));
    }

    static long parseDateTime(String string) {
        String[] stringArray;
        for (String string2 : stringArray = new String[]{"yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd"}) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(string2, Locale.ROOT);
                simpleDateFormat.setLenient(false);
                return simpleDateFormat.parse(string.trim()).getTime();
            }
            catch (Exception exception) {
            }
        }
        return -1L;
    }

    private File fileOf(Table table) {
        return new File(this.dir, table.name.toLowerCase(Locale.ROOT) + ".tsv");
    }

    private boolean save(Table table) {
        if (this.dir == null || table.virtualOnly) {
            return true;
        }
        File file = this.fileOf(table);
        File file2 = new File(this.dir, file.getName() + ".tmp");
        try {
            this.writeTable(table, file2);
            SqlEngine.moveWithRetry(file2, file);
            return true;
        }
        catch (IOException iOException) {
            ++this.saveFailures;
            this.lastSaveError = String.valueOf(iOException);
            if (file.isFile()) {
                file2.delete();
            }
            this.say("dbgate sql: SAVE FAILED for table " + table.name + ": " + iOException + " (failure #" + this.saveFailures + ")");
            return false;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void writeTable(Table table, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try (OutputStreamWriter outputStreamWriter = new OutputStreamWriter((OutputStream)fileOutputStream, "UTF-8");){
            StringBuilder stringBuilder = new StringBuilder("#table\t").append(table.name);
            if (table.key != null) {
                stringBuilder.append("\tkey=").append(SqlEngine.join(table.key));
            }
            if (table.autoCol != null) {
                stringBuilder.append("\tauto=").append(table.autoCol).append("\tnext=").append(table.nextAuto);
            }
            outputStreamWriter.write(stringBuilder.append('\n').toString());
            StringBuilder stringBuilder2 = new StringBuilder("#cols");
            for (Column objectArray : table.cols) {
                stringBuilder2.append('\t').append(objectArray.name).append(':').append(objectArray.type.name());
            }
            outputStreamWriter.write(stringBuilder2.append('\n').toString());
            for (Object[] objectArray : table.rows) {
                StringBuilder stringBuilder3 = new StringBuilder();
                for (int i = 0; i < table.cols.size(); ++i) {
                    if (i > 0) {
                        stringBuilder3.append('\t');
                    }
                    Object object = i < objectArray.length ? objectArray[i] : null;
                    stringBuilder3.append(object == null ? "\\N" : SqlEngine.escape(SqlEngine.asString(object)));
                }
                outputStreamWriter.write(stringBuilder3.append('\n').toString());
            }
            ((Writer)outputStreamWriter).flush();
            AtomicFiles.sync(fileOutputStream);
        }
        if (this.faultSaves > 0) {
            --this.faultSaves;
            throw new IOException("No space left on device (injected)");
        }
    }

    private static void moveWithRetry(File file, File file2) throws IOException {
        IOException iOException = null;
        for (int i = 0; i < 5; ++i) {
            try {
                AtomicFiles.replace(file, file2);
                return;
            }
            catch (IOException iOException2) {
                iOException = iOException2;
                if (!file.isFile()) break;
                try {
                    Thread.sleep(10L << i);
                    continue;
                }
                catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        throw iOException;
    }

    private void loadAll() throws IOException {
        File[] fileArray = this.dir.listFiles();
        if (fileArray == null) {
            return;
        }
        this.recoverTransactions();
        for (File file : fileArray = this.dir.listFiles()) {
            String string;
            String string2;
            if (!file.getName().endsWith(".tsv.tmp") || (string2 = AtomicFiles.recover(new File(this.dir, (string = file.getName()).substring(0, string.length() - 4)))) == null) continue;
            System.err.println("dbgate sql: " + string2);
            this.recoveryNotes.add(string2);
        }
        for (File file : fileArray = this.dir.listFiles()) {
            if (!file.getName().endsWith(".tsv")) continue;
            this.load(file);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void load(File file) throws IOException {
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)new FileInputStream(file), "UTF-8"));){
            String string = bufferedReader.readLine();
            if (string == null || !string.startsWith("#table\t")) {
                return;
            }
            String[] stringArray = string.split("\t");
            Table table = this.table(stringArray[1], true);
            for (int i = 2; i < stringArray.length; ++i) {
                if (stringArray[i].startsWith("key=")) {
                    table.key = stringArray[i].substring(4).split(",");
                    continue;
                }
                if (stringArray[i].startsWith("auto=")) {
                    table.autoCol = stringArray[i].substring(5);
                    continue;
                }
                if (!stringArray[i].startsWith("next=")) continue;
                table.nextAuto = Long.parseLong(stringArray[i].substring(5));
            }
            string = bufferedReader.readLine();
            if (string == null || !string.startsWith("#cols")) {
                return;
            }
            String[] stringArray2 = string.split("\t", -1);
            for (int i = 1; i < stringArray2.length; ++i) {
                int n = stringArray2[i].lastIndexOf(58);
                table.ensureColumn(stringArray2[i].substring(0, n), Type.valueOf(stringArray2[i].substring(n + 1)));
            }
            while ((string = bufferedReader.readLine()) != null) {
                if (string.length() == 0 && table.cols.size() > 1) continue;
                String[] stringArray3 = string.split("\t", -1);
                Object[] objectArray = new Object[table.cols.size()];
                for (int i = 0; i < objectArray.length && i < stringArray3.length; ++i) {
                    objectArray[i] = stringArray3[i].equals("\\N") ? null : SqlEngine.coerce(SqlEngine.unescape(stringArray3[i]), table.cols.get((int)i).type);
                }
                table.rows.add(objectArray);
            }
        }
    }

    private static String join(String[] stringArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : stringArray) {
            stringBuilder.append(stringBuilder.length() == 0 ? "" : ",").append(string);
        }
        return stringBuilder.toString();
    }

    private static String escape(String string) {
        StringBuilder stringBuilder = new StringBuilder(string.length());
        block6: for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            switch (c) {
                case '\\': {
                    stringBuilder.append("\\\\");
                    continue block6;
                }
                case '\t': {
                    stringBuilder.append("\\t");
                    continue block6;
                }
                case '\n': {
                    stringBuilder.append("\\n");
                    continue block6;
                }
                case '\r': {
                    stringBuilder.append("\\r");
                    continue block6;
                }
                default: {
                    stringBuilder.append(c);
                }
            }
        }
        return stringBuilder.toString();
    }

    private static String unescape(String string) {
        if (string.indexOf(92) < 0) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder(string.length());
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c == '\\' && i + 1 < string.length()) {
                char c2;
                stringBuilder.append((char)((c2 = string.charAt(++i)) == 't' ? 9 : (c2 == 'n' ? 10 : (c2 == 'r' ? 13 : (int)c2))));
                continue;
            }
            stringBuilder.append(c);
        }
        return stringBuilder.toString();
    }

    final class P {
        final List<Tok> t;
        int i;

        P(List<Tok> list) {
            this.t = list;
        }

        Tok peek() {
            return this.t.get(Math.min(this.i, this.t.size() - 1));
        }

        Tok peekAt(int n) {
            return this.t.get(Math.min(this.i + n, this.t.size() - 1));
        }

        Tok next() {
            Tok tok = this.peek();
            if (this.i < this.t.size() - 1) {
                ++this.i;
            }
            return tok;
        }

        boolean kw(String string) {
            Tok tok = this.peek();
            return tok.k == 1 && !tok.quoted && tok.s.equalsIgnoreCase(string);
        }

        boolean acceptKw(String string) {
            if (this.kw(string)) {
                this.next();
                return true;
            }
            return false;
        }

        void expectKw(String string) {
            if (!this.acceptKw(string)) {
                throw new Unsupported("expected " + string + " at '" + this.peek().s + "'");
            }
        }

        boolean peekOp(String string) {
            Tok tok = this.peek();
            return tok.k == 4 && tok.s.equals(string);
        }

        boolean acceptOp(String string) {
            if (this.peekOp(string)) {
                this.next();
                return true;
            }
            return false;
        }

        void expectOp(String string) {
            if (!this.acceptOp(string)) {
                throw new Unsupported("expected '" + string + "' at '" + this.peek().s + "'");
            }
        }

        void expectEnd() {
            if (this.peek().k != 5) {
                throw new Unsupported("unexpected '" + this.peek().s + "'");
            }
        }

        String ident() {
            Tok tok = this.next();
            if (tok.k != 1) {
                throw new Unsupported("expected identifier at '" + tok.s + "'");
            }
            return tok.s;
        }

        String identOrString() {
            Tok tok = this.next();
            if (tok.k != 1 && tok.k != 3) {
                throw new Unsupported("expected alias at '" + tok.s + "'");
            }
            return tok.s;
        }

        long number() {
            Tok tok = this.next();
            if (tok.k != 2) {
                throw new Unsupported("expected number at '" + tok.s + "'");
            }
            return Long.parseLong(tok.s);
        }

        String text(int n, int n2) {
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = n; i < n2; ++i) {
                Tok tok = this.t.get(i);
                if (stringBuilder.length() > 0 && tok.k != 4 && this.t.get((int)(i - 1)).k != 4) {
                    stringBuilder.append(' ');
                }
                stringBuilder.append(tok.k == 3 ? "'" + tok.s + "'" : tok.s);
            }
            return stringBuilder.toString();
        }
    }

    static final class Ctx {
        final SqlEngine engine;
        final Src[] srcs;
        Object[][] cur;
        List<Object[][]> group;
        Table insertTable;
        Object[] insertRow;
        Ctx outer;

        Ctx(SqlEngine sqlEngine, Src[] srcArray) {
            this.engine = sqlEngine;
            this.srcs = srcArray;
            this.cur = new Object[srcArray.length][];
        }
    }

    public static final class Result {
        public String[] names = new String[0];
        public Type[] types = new Type[0];
        public List<Object[]> rows = new ArrayList<Object[]>();
        public int errorCode;
        public int rowsAffected;
        public String summary = "";
        public String failure;
    }

    public static interface Log {
        public void log(String var1);
    }

    public static interface TableHook {
        public void beforeUse(SqlEngine var1, String var2);
    }

    static final class Table {
        final String name;
        final List<Column> cols = new ArrayList<Column>();
        final List<Object[]> rows = new ArrayList<Object[]>();
        String[] key;
        String autoCol;
        long nextAuto = 1L;
        boolean virtualOnly;

        Table(String string) {
            this.name = string;
        }

        int col(String string) {
            for (int i = 0; i < this.cols.size(); ++i) {
                if (!this.cols.get((int)i).name.equalsIgnoreCase(string)) continue;
                return i;
            }
            return -1;
        }

        int ensureColumn(String string, Type type) {
            int n = this.col(string);
            if (n >= 0) {
                return n;
            }
            this.cols.add(new Column(string, type == null ? SqlEngine.heuristicType(string) : type));
            for (int i = 0; i < this.rows.size(); ++i) {
                this.rows.set(i, Arrays.copyOf(this.rows.get(i), this.cols.size()));
            }
            return this.cols.size() - 1;
        }
    }

    public static enum Type {
        INT(0),
        BIGINT(2),
        FLOAT(4),
        DOUBLE(5),
        STRING(6);

        public final int code;

        private Type(int n2) {
            this.code = n2;
        }

        boolean integral() {
            return this == INT || this == BIGINT;
        }

        static Type parse(String string) {
            String string2 = string.trim().toUpperCase(Locale.ROOT);
            int n = string2.indexOf(40);
            if (n >= 0) {
                string2 = string2.substring(0, n).trim();
            }
            if (string2.equals("INT") || string2.equals("INTEGER") || string2.equals("SMALLINT") || string2.equals("TINYINT") || string2.equals("MEDIUMINT") || string2.equals("BOOL") || string2.equals("BOOLEAN") || string2.equals("BIT") || string2.equals("SIGNED") || string2.equals("YEAR")) {
                return INT;
            }
            if (string2.equals("BIGINT") || string2.equals("UNSIGNED") || string2.equals("LONG")) {
                return BIGINT;
            }
            if (string2.equals("FLOAT") || string2.equals("REAL")) {
                return FLOAT;
            }
            if (string2.equals("DOUBLE") || string2.equals("DECIMAL") || string2.equals("NUMERIC") || string2.equals("DEC")) {
                return DOUBLE;
            }
            return STRING;
        }
    }

    static final class Column {
        final String name;
        Type type;

        Column(String string, Type type) {
            this.name = string;
            this.type = type;
        }
    }

    private final class Tx {
        final boolean implicit;
        final Map<String, Snap> snaps = new LinkedHashMap<String, Snap>();

        Tx(boolean bl) {
            this.implicit = bl;
        }

        void touch(Table table, Snap snap) {
            String string = table.name.toLowerCase(Locale.ROOT);
            if (!this.snaps.containsKey(string)) {
                this.snaps.put(string, snap);
            }
        }

        void restore() {
            ArrayList<Snap> arrayList = new ArrayList<Snap>(this.snaps.values());
            for (int i = arrayList.size() - 1; i >= 0; --i) {
                ((Snap)arrayList.get(i)).restore();
            }
        }
    }

    private final class Snap {
        final Table t;
        final boolean created;
        final List<Column> cols;
        final List<Object[]> rows;
        final long nextAuto;
        final long lastId;

        Snap(Table table, boolean bl) {
            this.t = table;
            this.created = bl;
            this.cols = new ArrayList<Column>(table.cols);
            this.rows = new ArrayList<Object[]>(table.rows);
            this.nextAuto = table.nextAuto;
            this.lastId = SqlEngine.this.lastInsertId;
        }

        void restore() {
            this.t.cols.clear();
            this.t.cols.addAll(this.cols);
            this.t.rows.clear();
            this.t.rows.addAll(this.rows);
            this.t.nextAuto = this.nextAuto;
            SqlEngine.this.lastInsertId = this.lastId;
            if (this.created) {
                SqlEngine.this.tables.remove(this.t.name.toLowerCase(Locale.ROOT));
            }
        }
    }

    static final class Tok {
        final int k;
        final String s;
        final boolean quoted;
        int pos;

        Tok(int n, String string, boolean bl) {
            this.k = n;
            this.s = string;
            this.quoted = bl;
        }

        public String toString() {
            return this.s;
        }
    }

    public static final class Unsupported
    extends RuntimeException {
        private static final long serialVersionUID = 1L;

        Unsupported(String string) {
            super(string);
        }
    }

    static final class SimulatedCrash
    extends Error {
        private static final long serialVersionUID = 1L;

        SimulatedCrash(String string) {
            super(string);
        }
    }

    private static final class SelItem {
        Expr expr;
        String star;
        String label;

        private SelItem() {
        }
    }

    static abstract class Expr {
        Expr() {
        }

        abstract Object eval(Ctx var1);

        abstract Type type(Ctx var1);

        boolean hasAgg() {
            return false;
        }
    }

    static final class Col
    extends Expr {
        final String table;
        final String name;

        Col(String string, String string2) {
            this.table = string;
            this.name = string2;
        }

        private int[] resolve(Ctx ctx) {
            for (int i = 0; i < ctx.srcs.length; ++i) {
                int n;
                if (this.table != null && !ctx.srcs[i].matches(this.table) || (n = ctx.srcs[i].table.col(this.name)) < 0) continue;
                return new int[]{i, n};
            }
            return null;
        }

        @Override
        Object eval(Ctx ctx) {
            int[] nArray = this.resolve(ctx);
            if (nArray == null) {
                if (ctx.outer != null) {
                    return this.eval(ctx.outer);
                }
                return null;
            }
            Object[] objectArray = ctx.cur == null ? null : ctx.cur[nArray[0]];
            return objectArray == null || nArray[1] >= objectArray.length ? null : objectArray[nArray[1]];
        }

        @Override
        Type type(Ctx ctx) {
            int[] nArray = this.resolve(ctx);
            if (nArray == null && ctx.outer != null) {
                return this.type(ctx.outer);
            }
            return nArray == null ? SqlEngine.heuristicType(this.name) : ctx.srcs[nArray[0]].table.cols.get((int)nArray[1]).type;
        }
    }

    private static final class FromItem {
        Table table;
        String alias;
        int join;
        Expr on;

        private FromItem() {
        }
    }

    static final class Src {
        final String alias;
        final Table table;

        Src(String string, Table table) {
            this.alias = string;
            this.table = table;
        }

        boolean matches(String string) {
            return this.alias.equalsIgnoreCase(string) || this.table.name.equalsIgnoreCase(string);
        }
    }

    private static final class OrderItem {
        Expr expr;
        boolean desc;

        private OrderItem() {
        }
    }

    static final class Lit
    extends Expr {
        final Object v;

        Lit(Object object) {
            this.v = object;
        }

        @Override
        Object eval(Ctx ctx) {
            return this.v;
        }

        @Override
        Type type(Ctx ctx) {
            if (this.v instanceof Long) {
                long l = (Long)this.v;
                return l >= Integer.MIN_VALUE && l <= Integer.MAX_VALUE ? Type.INT : Type.BIGINT;
            }
            return this.v == null ? null : SqlEngine.typeOfValue(this.v);
        }
    }

    public static interface Procedure {
        public Result call(SqlEngine var1, List<Object> var2);
    }

    static final class Bin
    extends Expr {
        final String op;
        final Expr a;
        final Expr b;

        Bin(String string, Expr expr, Expr expr2) {
            this.op = string;
            this.a = expr;
            this.b = expr2;
        }

        @Override
        Object eval(Ctx ctx) {
            boolean bl;
            if (this.op.equals("AND")) {
                Object object = this.a.eval(ctx);
                if (object != null && !SqlEngine.truth(object)) {
                    return 0L;
                }
                Object object2 = this.b.eval(ctx);
                if (object2 != null && !SqlEngine.truth(object2)) {
                    return 0L;
                }
                return object == null || object2 == null ? null : Long.valueOf(1L);
            }
            if (this.op.equals("OR")) {
                Object object = this.a.eval(ctx);
                if (object != null && SqlEngine.truth(object)) {
                    return 1L;
                }
                Object object3 = this.b.eval(ctx);
                if (object3 != null && SqlEngine.truth(object3)) {
                    return 1L;
                }
                return object == null || object3 == null ? null : Long.valueOf(0L);
            }
            Object object = this.a.eval(ctx);
            Object object4 = this.b.eval(ctx);
            if (this.op.equals("<=>")) {
                return object == null && object4 == null || object != null && object4 != null && SqlEngine.compare(object, object4) == 0 ? 1L : 0L;
            }
            if (object == null || object4 == null) {
                return null;
            }
            if (this.op.equals("=")) {
                return SqlEngine.compare(object, object4) == 0 ? 1L : 0L;
            }
            if (this.op.equals("<>") || this.op.equals("!=")) {
                return SqlEngine.compare(object, object4) != 0 ? 1L : 0L;
            }
            if (this.op.equals("<")) {
                return SqlEngine.compare(object, object4) < 0 ? 1L : 0L;
            }
            if (this.op.equals(">")) {
                return SqlEngine.compare(object, object4) > 0 ? 1L : 0L;
            }
            if (this.op.equals("<=")) {
                return SqlEngine.compare(object, object4) <= 0 ? 1L : 0L;
            }
            if (this.op.equals(">=")) {
                return SqlEngine.compare(object, object4) >= 0 ? 1L : 0L;
            }
            if (object4 instanceof IntervalVal && (this.op.equals("+") || this.op.equals("-"))) {
                return ((IntervalVal)object4).apply(object, this.op.equals("-"));
            }
            if (object instanceof IntervalVal && this.op.equals("+")) {
                return ((IntervalVal)object).apply(object4, false);
            }
            Number number = SqlEngine.toNumber(object);
            Number number2 = SqlEngine.toNumber(object4);
            if (this.op.equals("&")) {
                return number.longValue() & number2.longValue();
            }
            if (this.op.equals("|")) {
                return number.longValue() | number2.longValue();
            }
            boolean bl2 = bl = number instanceof Long && number2 instanceof Long;
            if (this.op.equals("+")) {
                return bl ? (Number)(number.longValue() + number2.longValue()) : (Number)(number.doubleValue() + number2.doubleValue());
            }
            if (this.op.equals("-")) {
                return bl ? (Number)(number.longValue() - number2.longValue()) : (Number)(number.doubleValue() - number2.doubleValue());
            }
            if (this.op.equals("*")) {
                return bl ? (Number)(number.longValue() * number2.longValue()) : (Number)(number.doubleValue() * number2.doubleValue());
            }
            if (this.op.equals("/")) {
                return number2.doubleValue() == 0.0 ? null : Double.valueOf(number.doubleValue() / number2.doubleValue());
            }
            if (this.op.equals("DIV")) {
                return number2.longValue() == 0L ? null : Long.valueOf(number.longValue() / number2.longValue());
            }
            if (this.op.equals("%") || this.op.equals("MOD")) {
                if (bl) {
                    return number2.longValue() == 0L ? null : Long.valueOf(number.longValue() % number2.longValue());
                }
                return number2.doubleValue() == 0.0 ? null : Double.valueOf(number.doubleValue() % number2.doubleValue());
            }
            throw new Unsupported("operator " + this.op);
        }

        @Override
        Type type(Ctx ctx) {
            if ((this.op.equals("+") || this.op.equals("-")) && (this.a instanceof Interval || this.b instanceof Interval)) {
                return Type.STRING;
            }
            if (this.op.equals("+") || this.op.equals("-") || this.op.equals("*") || this.op.equals("%") || this.op.equals("MOD")) {
                Type type = this.a.type(ctx);
                Type type2 = this.b.type(ctx);
                return type != null && type2 != null && type.integral() && type2.integral() ? Type.BIGINT : Type.DOUBLE;
            }
            if (this.op.equals("/")) {
                return Type.DOUBLE;
            }
            if (this.op.equals("DIV") || this.op.equals("&") || this.op.equals("|")) {
                return Type.BIGINT;
            }
            return Type.INT;
        }

        @Override
        boolean hasAgg() {
            return this.a.hasAgg() || this.b.hasAgg();
        }
    }

    static final class Un
    extends Expr {
        final String op;
        final Expr a;

        Un(String string, Expr expr) {
            this.op = string;
            this.a = expr;
        }

        @Override
        Object eval(Ctx ctx) {
            Object object = this.a.eval(ctx);
            if (this.op.equals("NOT")) {
                return object == null ? null : Long.valueOf(SqlEngine.truth(object) ? 0L : 1L);
            }
            if (object == null) {
                return null;
            }
            Number number = SqlEngine.toNumber(object);
            return number instanceof Long ? (Number)(-((Long)number).longValue()) : (Number)(-number.doubleValue());
        }

        @Override
        Type type(Ctx ctx) {
            if (this.op.equals("NOT")) {
                return Type.INT;
            }
            Type type = this.a.type(ctx);
            return type == Type.STRING ? Type.DOUBLE : type;
        }

        @Override
        boolean hasAgg() {
            return this.a.hasAgg();
        }
    }

    static final class Pred
    extends Expr {
        final String kind;
        final boolean not;
        final Expr a;
        final List<Expr> args;

        Pred(String string, boolean bl, Expr expr, List<Expr> list) {
            this.kind = string;
            this.not = bl;
            this.a = expr;
            this.args = list;
        }

        @Override
        Object eval(Ctx ctx) {
            Boolean bl;
            Object object = this.a.eval(ctx);
            if (this.kind.equals("ISNULL")) {
                bl = object == null;
            } else {
                if (object == null) {
                    return null;
                }
                if (this.kind.equals("IN")) {
                    bl = false;
                    if (this.args.size() == 1 && this.args.get(0) instanceof SubQuery) {
                        for (Object object2 : ((SubQuery)this.args.get(0)).values(ctx)) {
                            if (object2 == null || SqlEngine.compare(object, object2) != 0) continue;
                            bl = true;
                            break;
                        }
                    } else {
                        for (Expr expr : this.args) {
                            Object object3 = expr.eval(ctx);
                            if (object3 == null || SqlEngine.compare(object, object3) != 0) continue;
                            bl = true;
                            break;
                        }
                    }
                } else if (this.kind.equals("LIKE")) {
                    Object object4 = this.args.get(0).eval(ctx);
                    if (object4 == null) {
                        return null;
                    }
                    bl = SqlEngine.like(SqlEngine.asString(object), SqlEngine.asString(object4));
                } else {
                    Object object5 = this.args.get(0).eval(ctx);
                    Object object6 = this.args.get(1).eval(ctx);
                    if (object5 == null || object6 == null) {
                        return null;
                    }
                    bl = SqlEngine.compare(object, object5) >= 0 && SqlEngine.compare(object, object6) <= 0;
                }
            }
            return bl != this.not ? 1L : 0L;
        }

        @Override
        Type type(Ctx ctx) {
            return Type.INT;
        }

        @Override
        boolean hasAgg() {
            if (this.a.hasAgg()) {
                return true;
            }
            if (this.args != null) {
                for (Expr expr : this.args) {
                    if (!expr.hasAgg()) continue;
                    return true;
                }
            }
            return false;
        }
    }

    static final class SubQuery
    extends Expr {
        final List<Tok> toks;

        SubQuery(List<Tok> list) {
            this.toks = list;
        }

        Result run(Ctx ctx) {
            SqlEngine sqlEngine = ctx.engine;
            SqlEngine sqlEngine2 = ctx.engine;
            Objects.requireNonNull(sqlEngine2);
            return sqlEngine.select(sqlEngine2.new P(new ArrayList<Tok>(this.toks)), ctx);
        }

        @Override
        Object eval(Ctx ctx) {
            Result result = this.run(ctx);
            return result.rows.isEmpty() || result.rows.get(0).length == 0 ? null : result.rows.get(0)[0];
        }

        List<Object> values(Ctx ctx) {
            Result result = this.run(ctx);
            ArrayList<Object> arrayList = new ArrayList<Object>(result.rows.size());
            for (Object[] objectArray : result.rows) {
                arrayList.add(objectArray.length == 0 ? null : objectArray[0]);
            }
            return arrayList;
        }

        @Override
        Type type(Ctx ctx) {
            Result result = this.run(ctx);
            return result.types.length == 0 ? null : result.types[0];
        }
    }

    static final class Interval
    extends Expr {
        final Expr amount;
        final String unit;

        Interval(Expr expr, String string) {
            this.amount = expr;
            this.unit = string;
        }

        @Override
        Object eval(Ctx ctx) {
            Object object = this.amount.eval(ctx);
            return object == null ? null : new IntervalVal(SqlEngine.toNumber(object).longValue(), this.unit);
        }

        @Override
        Type type(Ctx ctx) {
            return Type.STRING;
        }
    }

    static final class Case
    extends Expr {
        Expr subject;
        final List<Expr> whens = new ArrayList<Expr>();
        final List<Expr> thens = new ArrayList<Expr>();
        Expr otherwise;

        Case() {
        }

        @Override
        Object eval(Ctx ctx) {
            Object object = this.subject == null ? null : this.subject.eval(ctx);
            for (int i = 0; i < this.whens.size(); ++i) {
                boolean bl;
                Object object2 = this.whens.get(i).eval(ctx);
                boolean bl2 = this.subject == null ? SqlEngine.truth(object2) : (bl = object != null && object2 != null && SqlEngine.compare(object, object2) == 0);
                if (!bl) continue;
                return this.thens.get(i).eval(ctx);
            }
            return this.otherwise == null ? null : this.otherwise.eval(ctx);
        }

        @Override
        Type type(Ctx ctx) {
            return this.thens.isEmpty() ? null : this.thens.get(0).type(ctx);
        }

        @Override
        boolean hasAgg() {
            for (Expr expr : this.thens) {
                if (!expr.hasAgg()) continue;
                return true;
            }
            return this.subject != null && this.subject.hasAgg() || this.otherwise != null && this.otherwise.hasAgg();
        }
    }

    static final class Func
    extends Expr {
        final String name;
        final List<Expr> args;
        final boolean star;
        final boolean distinct;
        String separator = ",";

        Func(String string, List<Expr> list, boolean bl, boolean bl2) {
            this.name = string;
            this.args = list;
            this.star = bl;
            this.distinct = bl2;
        }

        boolean isAgg() {
            return AGGS.contains(this.name);
        }

        @Override
        boolean hasAgg() {
            if (this.isAgg()) {
                return true;
            }
            for (Expr expr : this.args) {
                if (!expr.hasAgg()) continue;
                return true;
            }
            return false;
        }

        /*
         * WARNING - void declaration
         */
        @Override
        Object eval(Ctx ctx) {
            Object object2;
            if (this.isAgg()) {
                return this.aggregate(ctx);
            }
            ArrayList<Object> arrayList = new ArrayList<Object>();
            if (!(this.name.equals("IF") || this.name.equals("IFNULL") || this.name.equals("COALESCE") || this.name.equals("VALUES"))) {
                object2 = this.args.iterator();
                while (object2.hasNext()) {
                    Expr object4 = object2.next();
                    arrayList.add(object4.eval(ctx));
                }
            }
            if (this.name.equals("NOW") || this.name.equals("CURRENT_TIMESTAMP") || this.name.equals("SYSDATE") || this.name.equals("LOCALTIMESTAMP") || this.name.equals("UTC_TIMESTAMP")) {
                return SqlEngine.formatDateTime(System.currentTimeMillis());
            }
            if (this.name.equals("CURDATE") || this.name.equals("CURRENT_DATE")) {
                return SqlEngine.formatDateTime(System.currentTimeMillis()).substring(0, 10);
            }
            if (this.name.equals("UNIX_TIMESTAMP")) {
                if (arrayList.isEmpty()) {
                    return System.currentTimeMillis() / 1000L;
                }
                object2 = arrayList.get(0);
                if (object2 == null) {
                    return null;
                }
                if (object2 instanceof Number) {
                    return ((Number)object2).longValue();
                }
                long l = SqlEngine.parseDateTime(SqlEngine.asString(object2));
                return l < 0L ? Long.valueOf(0L) : Long.valueOf(l / 1000L);
            }
            if (this.name.equals("DATE_SUB") || this.name.equals("DATE_ADD") || this.name.equals("SUBDATE") || this.name.equals("ADDDATE")) {
                object2 = arrayList.get(1);
                if (!(object2 instanceof IntervalVal)) {
                    object2 = new IntervalVal(SqlEngine.toNumber(object2).longValue(), "DAY");
                }
                return ((IntervalVal)object2).apply(arrayList.get(0), this.name.equals("DATE_SUB") || this.name.equals("SUBDATE"));
            }
            if (this.name.equals("FROM_UNIXTIME")) {
                return arrayList.get(0) == null ? null : SqlEngine.formatDateTime(SqlEngine.toNumber(arrayList.get(0)).longValue() * 1000L);
            }
            if (this.name.equals("DATE")) {
                Object object = object2 = arrayList.get(0) == null ? null : SqlEngine.asString(arrayList.get(0));
                return object2 == null ? null : (((String)object2).length() >= 10 ? ((String)object2).substring(0, 10) : object2);
            }
            if (this.name.equals("LAST_INSERT_ID")) {
                return ctx.engine.lastInsertId;
            }
            if (this.name.equals("VALUES")) {
                if (ctx.insertRow == null || !(this.args.get(0) instanceof Col)) {
                    return null;
                }
                int n = ctx.insertTable.col(((Col)this.args.get((int)0)).name);
                return n < 0 || n >= ctx.insertRow.length ? null : ctx.insertRow[n];
            }
            if (this.name.equals("IF")) {
                return SqlEngine.truth(this.args.get(0).eval(ctx)) ? this.args.get(1).eval(ctx) : this.args.get(2).eval(ctx);
            }
            if (this.name.equals("IFNULL") || this.name.equals("COALESCE")) {
                for (Expr n2 : this.args) {
                    Object object = n2.eval(ctx);
                    if (object == null) continue;
                    return object;
                }
                return null;
            }
            if (this.name.equals("NULLIF")) {
                return arrayList.get(0) != null && arrayList.get(1) != null && SqlEngine.compare(arrayList.get(0), arrayList.get(1)) == 0 ? null : arrayList.get(0);
            }
            if (this.name.equals("CONCAT")) {
                object2 = new StringBuilder();
                for (Object e : arrayList) {
                    if (e == null) {
                        return null;
                    }
                    ((StringBuilder)object2).append(SqlEngine.asString(e));
                }
                return ((StringBuilder)object2).toString();
            }
            if (this.name.equals("CONCAT_WS")) {
                void var4_12;
                if (arrayList.get(0) == null) {
                    return null;
                }
                object2 = new StringBuilder();
                boolean bl = true;
                while (var4_12 < arrayList.size()) {
                    if (arrayList.get((int)var4_12) != null) {
                        if (((StringBuilder)object2).length() > 0) {
                            ((StringBuilder)object2).append(SqlEngine.asString(arrayList.get(0)));
                        }
                        ((StringBuilder)object2).append(SqlEngine.asString(arrayList.get((int)var4_12)));
                    }
                    ++var4_12;
                }
                return ((StringBuilder)object2).toString();
            }
            for (Object e : arrayList) {
                if (e != null || this.name.equals("GREATEST") || this.name.equals("LEAST")) continue;
                return null;
            }
            if (this.name.equals("LOWER") || this.name.equals("LCASE")) {
                return SqlEngine.asString(arrayList.get(0)).toLowerCase(Locale.ROOT);
            }
            if (this.name.equals("UPPER") || this.name.equals("UCASE")) {
                return SqlEngine.asString(arrayList.get(0)).toUpperCase(Locale.ROOT);
            }
            if (this.name.equals("LENGTH") || this.name.equals("CHAR_LENGTH") || this.name.equals("CHARACTER_LENGTH")) {
                return (long)SqlEngine.asString(arrayList.get(0)).length();
            }
            if (this.name.equals("TRIM")) {
                return SqlEngine.asString(arrayList.get(0)).trim();
            }
            if (this.name.equals("SUBSTRING") || this.name.equals("SUBSTR") || this.name.equals("MID")) {
                int n;
                object2 = SqlEngine.asString(arrayList.get(0));
                int n2 = SqlEngine.toNumber(arrayList.get(1)).intValue();
                int n3 = n = n2 > 0 ? n2 - 1 : Math.max(0, ((String)object2).length() + n2);
                if (n > ((String)object2).length()) {
                    return "";
                }
                int n4 = arrayList.size() > 2 ? SqlEngine.toNumber(arrayList.get(2)).intValue() : ((String)object2).length();
                return ((String)object2).substring(n, Math.min(((String)object2).length(), n + Math.max(0, n4)));
            }
            if (this.name.equals("LEFT")) {
                object2 = SqlEngine.asString(arrayList.get(0));
                return ((String)object2).substring(0, Math.max(0, Math.min(((String)object2).length(), SqlEngine.toNumber(arrayList.get(1)).intValue())));
            }
            if (this.name.equals("RIGHT")) {
                object2 = SqlEngine.asString(arrayList.get(0));
                int n = Math.max(0, Math.min(((String)object2).length(), SqlEngine.toNumber(arrayList.get(1)).intValue()));
                return ((String)object2).substring(((String)object2).length() - n);
            }
            if (this.name.equals("REPLACE")) {
                return SqlEngine.asString(arrayList.get(0)).replace(SqlEngine.asString(arrayList.get(1)), SqlEngine.asString(arrayList.get(2)));
            }
            if (this.name.equals("ABS")) {
                object2 = SqlEngine.toNumber(arrayList.get(0));
                return object2 instanceof Long ? (Number)Math.abs((Long)object2) : (Number)Math.abs(((Number)object2).doubleValue());
            }
            if (this.name.equals("ROUND")) {
                int n;
                double d = SqlEngine.toNumber(arrayList.get(0)).doubleValue();
                int n5 = n = arrayList.size() > 1 ? SqlEngine.toNumber(arrayList.get(1)).intValue() : 0;
                if (n == 0) {
                    return Math.round(d);
                }
                double d2 = Math.pow(10.0, n);
                return (double)Math.round(d * d2) / d2;
            }
            if (this.name.equals("FLOOR")) {
                return (long)Math.floor(SqlEngine.toNumber(arrayList.get(0)).doubleValue());
            }
            if (this.name.equals("CEIL") || this.name.equals("CEILING")) {
                return (long)Math.ceil(SqlEngine.toNumber(arrayList.get(0)).doubleValue());
            }
            if (this.name.equals("GREATEST") || this.name.equals("LEAST")) {
                object2 = null;
                for (Object e : arrayList) {
                    if (e == null) {
                        return null;
                    }
                    if (object2 != null && !(this.name.equals("GREATEST") ? SqlEngine.compare(e, object2) > 0 : SqlEngine.compare(e, object2) < 0)) continue;
                    object2 = e;
                }
                return object2;
            }
            if (this.name.equals("MOD")) {
                object2 = SqlEngine.toNumber(arrayList.get(0));
                Number number = SqlEngine.toNumber(arrayList.get(1));
                return number.longValue() == 0L ? null : Long.valueOf(((Number)object2).longValue() % number.longValue());
            }
            throw new Unsupported("function " + this.name);
        }

        private Object aggregate(Ctx ctx) {
            Object object;
            List<Object[][]> list = ctx.group;
            if (list == null) {
                list = Collections.singletonList(ctx.cur);
            }
            Object[][] objectArray = ctx.cur;
            ArrayList<Long> arrayList = new ArrayList<Long>();
            HashSet<String> hashSet = this.distinct ? new HashSet<String>() : null;
            for (Object[][] object2 : list) {
                ctx.cur = object2;
                Object object3 = this.star ? Long.valueOf(1L) : this.args.get(0).eval(ctx);
                if (object3 == null || hashSet != null && !hashSet.add(SqlEngine.groupKey(object3))) continue;
                arrayList.add((Long)object3);
            }
            ctx.cur = objectArray;
            if (this.name.equals("COUNT")) {
                return (long)arrayList.size();
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            if (this.name.equals("MIN") || this.name.equals("MAX")) {
                object = arrayList.get(0);
                for (Object e : arrayList) {
                    int n = SqlEngine.compare(e, object);
                    if (!(this.name.equals("MAX") ? n > 0 : n < 0)) continue;
                    object = e;
                }
                return object;
            }
            if (this.name.equals("GROUP_CONCAT")) {
                object = new StringBuilder();
                for (Object e : arrayList) {
                    if (((StringBuilder)object).length() > 0) {
                        ((StringBuilder)object).append(this.separator);
                    }
                    ((StringBuilder)object).append(SqlEngine.asString(e));
                }
                return ((StringBuilder)object).toString();
            }
            boolean bl = true;
            double d = 0.0;
            long l = 0L;
            for (Object e : arrayList) {
                Number number = SqlEngine.toNumber(e);
                if (!(number instanceof Long)) {
                    bl = false;
                }
                d += number.doubleValue();
                l += number.longValue();
            }
            if (this.name.equals("AVG")) {
                return d / (double)arrayList.size();
            }
            return bl ? (Number)l : (Number)d;
        }

        @Override
        Type type(Ctx ctx) {
            if (this.name.equals("COUNT") || this.name.equals("UNIX_TIMESTAMP") || this.name.equals("LAST_INSERT_ID") || this.name.equals("LENGTH") || this.name.equals("CHAR_LENGTH") || this.name.equals("CHARACTER_LENGTH") || this.name.equals("FLOOR") || this.name.equals("CEIL") || this.name.equals("CEILING")) {
                return Type.BIGINT;
            }
            if (this.name.equals("SUM")) {
                Type type = this.args.get(0).type(ctx);
                return type != null && type.integral() ? Type.BIGINT : Type.DOUBLE;
            }
            if (this.name.equals("AVG")) {
                return Type.DOUBLE;
            }
            if (this.name.equals("MIN") || this.name.equals("MAX") || this.name.equals("IFNULL") || this.name.equals("COALESCE") || this.name.equals("NULLIF") || this.name.equals("GREATEST") || this.name.equals("LEAST") || this.name.equals("ABS")) {
                return this.args.isEmpty() ? null : this.args.get(0).type(ctx);
            }
            if (this.name.equals("IF")) {
                return this.args.get(1).type(ctx);
            }
            if (this.name.equals("VALUES")) {
                return null;
            }
            if (this.name.equals("ROUND")) {
                return this.args.size() > 1 ? Type.DOUBLE : Type.BIGINT;
            }
            if (this.name.equals("MOD")) {
                return Type.BIGINT;
            }
            return Type.STRING;
        }
    }

    static final class Cast
    extends Expr {
        final Expr a;
        final Type t;

        Cast(Expr expr, Type type) {
            this.a = expr;
            this.t = type;
        }

        @Override
        Object eval(Ctx ctx) {
            return SqlEngine.coerce(this.a.eval(ctx), this.t);
        }

        @Override
        Type type(Ctx ctx) {
            return this.t;
        }

        @Override
        boolean hasAgg() {
            return this.a.hasAgg();
        }
    }

    static final class IntervalVal {
        final long amount;
        final String unit;

        IntervalVal(long l, String string) {
            this.amount = l;
            this.unit = string;
        }

        Object apply(Object object, boolean bl) {
            long l;
            if (object == null) {
                return null;
            }
            long l2 = l = object instanceof Number ? ((Number)object).longValue() * 1000L : SqlEngine.parseDateTime(SqlEngine.asString(object));
            if (l < 0L) {
                return null;
            }
            long l3 = bl ? -this.amount : this.amount;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(l);
            if (this.unit.startsWith("YEAR")) {
                calendar.add(1, (int)l3);
            } else if (this.unit.startsWith("MONTH")) {
                calendar.add(2, (int)l3);
            } else if (this.unit.startsWith("WEEK")) {
                calendar.add(5, (int)(7L * l3));
            } else if (this.unit.startsWith("DAY")) {
                calendar.add(5, (int)l3);
            } else if (this.unit.startsWith("HOUR")) {
                calendar.add(11, (int)l3);
            } else if (this.unit.startsWith("MINUTE")) {
                calendar.add(12, (int)l3);
            } else if (this.unit.startsWith("SECOND")) {
                calendar.add(13, (int)l3);
            } else {
                throw new Unsupported("INTERVAL unit " + this.unit);
            }
            return SqlEngine.formatDateTime(calendar.getTimeInMillis());
        }
    }
}

