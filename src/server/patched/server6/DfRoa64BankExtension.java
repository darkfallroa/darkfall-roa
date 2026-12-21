import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import dfhost.proxy.ProxyTable;
import dfhost.proxy.Roa64InventoryGuard;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.util.SFGUID;


public final class DfRoa64BankExtension {
    private static final Map<Long, Entry> sessions = new ConcurrentHashMap<Long, Entry>();
    private static volatile ProxyTable referenceSchema;
    private static double nextSweep;

    private static final class Entry {
        hnd session;
        hty storage;
        hty research;
        long playerInventory;
    }

    public static final class ReadOnlyInventory extends le {
        @Override protected void a(jnu request) {
            dfhost.HostBridge.hostLog("roa64: bank-extension operation refused (read-only compatibility container), message " + request.caC());
        }
    }

    private DfRoa64BankExtension() { }

    public static long root(long sessionGuid) {
        kof object = jej.gcl.br(new SFGUID(sessionGuid));
        if (!(object instanceof hnd)) throw new IllegalArgumentException("RoA extension requires an active player session");
        hnd session = (hnd) object;
        Entry entry = sessions.get(Long.valueOf(sessionGuid));
        if (entry != null && entry.session == session) return entry.storage.eR().rK().getGUID().getGUID();
        exv delegator = session.getMessageDelegator();
        hty storage = storage(delegator);
        hty research = storage(delegator);
        entry = new Entry();
        entry.session = session;
        entry.storage = storage;
        entry.research = research;
        entry.playerInventory = session.aZn.eR().rK().getGUID().getGUID();
        sessions.put(Long.valueOf(sessionGuid), entry);
        dfhost.HostBridge.hostLog("roa64: created separate read-only extension root " + storage.eR().rK().getGUID()
                + " and research root " + research.eR().rK().getGUID() + " for " + session.getGUID());
        return storage.eR().rK().getGUID().getGUID();
    }

    private static hty storage(exv delegator) {
        ReadOnlyInventory inventory = new ReadOnlyInventory();
        inventory.d(SFInventoryConstants$InventoryType.INVENTORY_BANK);
        inventory.setGUID(delegator.DT());
        hty storage = new hty();
        storage.setGUID(delegator.DT());
        storage.setObjectType(115);
        storage.S(lft.lcT);
        storage.eR().setGUID(delegator.DT());
        storage.eR().a(inventory);
        delegator.a(storage);
        return storage;
    }

    public static boolean snapshot(Object value) {
        brv snapshot = (brv) value;
        if ((snapshot.aGI & 1) == 0 || snapshot.Li == null || snapshot.bT == null) return false;
        Entry match = null;
        for (Entry entry : sessions.values()) {
            SFGUID root = new SFGUID(entry.playerInventory);
            if (root.getObjectSpaceGUID() == snapshot.bT.getObjectSpaceGUID()
                    && root.getObjectGUID() == snapshot.bT.getObjectGUID()) { match = entry; break; }
        }
        if (match == null) return false;
        int property = 0;
        for (enm item : snapshot.Li) {
            property = Math.max(property, item.tj + 1);
            if (item instanceof cdp && ((cdp) item).dzG == 5) return false;
        }
        cdp research = new cdp();
        research.dzG = 5;
        research.aGI = 1;
        research.GUID = match.research.eR().rK().getGUID();
        research.tj = property;
        enm[] properties = new enm[snapshot.Li.length + 1];
        System.arraycopy(snapshot.Li, 0, properties, 0, snapshot.Li.length);
        properties[snapshot.Li.length] = research;
        snapshot.Li = properties;
        dfhost.HostBridge.hostLog("roa64: supplied research container in inventory snapshot " + snapshot.bT);
        return true;
    }

    public static void tick() {
        if (jej.gcl == null || sessions.isEmpty()) return;
        double now = ((Entry) sessions.values().iterator().next()).session.getMessageDelegator().yx().TotalTime;
        if (now < nextSweep) return;
        nextSweep = now + 1;
        Iterator<Map.Entry<Long, Entry>> iterator = sessions.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Long, Entry> item = iterator.next();
            Entry entry = item.getValue();
            if (jej.gcl.br(new SFGUID(item.getKey().longValue())) == entry.session) continue;
            entry.session.getMessageDelegator().bv(entry.storage.getGUID());
            entry.session.getMessageDelegator().bv(entry.research.getGUID());
            iterator.remove();
        }
    }

    public static boolean allowOperation(Object value) throws Exception {
        if (!(value instanceof SFMessageBase)) return true;
        SFMessageBase message = (SFMessageBase) value;
        if (message.caC() < 7936 || message.caC() >= 8192 || message.cC() == null
                || message.cC().getNodeID() < 1024) return true;
        if (referenceSchema == null) referenceSchema = ProxyTable.loadDefault();
        java.util.List<Long> roots = new java.util.ArrayList<Long>();
        for (Entry entry : sessions.values()) {
            roots.add(Long.valueOf(entry.storage.eR().rK().getGUID().getGUID()));
            roots.add(Long.valueOf(entry.research.eR().rK().getGUID().getGUID()));
        }
        long[] protectedRoots = new long[roots.size()];
        for (int i = 0; i < protectedRoots.length; i++) protectedRoots[i] = roots.get(i).longValue();
        boolean refused = Roa64InventoryGuard.references(referenceSchema, message, protectedRoots);
        if (refused) dfhost.HostBridge.hostLog("roa64: refused inventory operation involving temporary read-only storage");
        return !refused;
    }

}
