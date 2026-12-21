import dfhost.HostBridge;
import dfhost.proxy.Roa64PetCollection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;


public final class DfPetCollections extends esw {
    private static final Map<Integer, DfPetCollections> services = new HashMap<Integer, DfPetCollections>();
    private final Map<String, String> pets = new LinkedHashMap<String, String>();
    private jis player;
    private int account, serial;
    private boolean loaded;
    private long replyTarget, nextList;
    private Pending pending;
    private static final class Pending {
        String sql, pet, nickname;
        int context, attempts;
        long nextAttempt;
        boolean rename;
    }
    public static void handle(long source, long target, byte[] bytes) throws Exception {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile"))) return;
        SFGUID src = new SFGUID(source), dst = new SFGUID(target);
        if (dst.getObjectGUID() != 50) return;
        kof object = jej.gcl.br(dst);
        if (!(object instanceof jis) || ((jis)object).uD() != src.getNodeID()) return;
        jis owner = (jis)object;
        Roa64PetCollection.Envelope envelope = Roa64PetCollection.unwrap(bytes);
        DfPetCollections service = services.get(dst.getObjectSpaceGUID());
        if (service == null || service.player != owner) {
            if (service != null) service.selfDestruct();
            service = new DfPetCollections(); service.player = owner; service.account = envelope.account;
            service.setGUID(owner.getMessageDelegator().DT()); owner.getMessageDelegator().a(service);
            services.put(dst.getObjectSpaceGUID(), service);
        }
        if (service.account != envelope.account) return;
        service.replyTarget = Roa64PetCollection.clientManager(source);
        service.begin(envelope.request);
    }
    private void reply(String error) {
        try {
            String active=DfPetWorld.active(player);
            HostBridge.routerIfAny().sendFrame(Roa64PetCollection.REPLY, getGUID().getGUID(), replyTarget,
                    Roa64PetCollection.reply(pets, pets.containsKey(active)?active:"", error));
        } catch (Exception failure) { HostBridge.hostLog("pets: collection reply failed: " + failure); }
    }
    private void begin(Roa64PetCollection.Request request) {
        if (pending != null) { reply("pet_error_retry"); return; }
        if (request.action == Roa64PetCollection.LIST) {
            if (loaded && System.currentTimeMillis() < nextList) { reply(""); return; }
            Pending p = new Pending();
            p.sql = "CALL roaListPets(" + account + "," + player.getGUID().getObjectSpaceGUID() + ")";
            pending = p; query(); return;
        }
        if (request.action == Roa64PetCollection.DISMISS) { DfPetWorld.dismiss(player); reply(""); return; }
        if (!loaded) { reply("pet_error_retry"); return; }
        if (!pets.containsKey(request.pet)) { reply("pet_error_locked"); return; }
        if (request.action == Roa64PetCollection.SUMMON) {

            reply(DfPetWorld.summon(player,request.pet,pets.get(request.pet))); return;
        }
        Pending p = new Pending(); p.rename = true; p.pet = request.pet; p.nickname = request.nickname;

        p.sql = "CALL roaRenamePet(" + account + "," + player.getGUID().getObjectSpaceGUID()
                + ",'" + p.pet + "','" + p.nickname + "')";
        pending = p; query();
    }
    private void query() {
        Pending p = pending; if (p == null) return;
        if (++serial <= 0) serial = 1;
        p.context = serial; p.attempts++; p.nextAttempt = System.currentTimeMillis() + 5000;
        bck request = (bck)MessageDelegator.b(259, getGUID(), crh.dTO);
        request.dw("Darkfall"); request.dx(p.sql); request.setContext(p.context); MessageDelegator.b(request);
    }
    @Override public void receiveMiddlewareMessage(SFMiddlewareMessage message) {
        if (!(message instanceof ekn)) { super.receiveMiddlewareMessage(message); return; }
        ekn answer = (ekn)message; Pending p = pending;
        if (p == null || answer.getContext() != p.context) return;
        hsy result = answer.aDP();
        try {
            if (result == null || result.getErrorCode() != 0 || result.bxb() == null)
                throw new IllegalStateException("Collection query was refused");
            if (p.rename) {
                if (result.bxb().length != 1) throw new IllegalStateException("Missing rename receipt");
                czn[] row = result.bxb()[0].bqM();
                if (row == null || row.length != 1 || !"1".equals(row[0].toString()))
                    throw new IllegalStateException("Invalid rename receipt");
                pets.put(p.pet, p.nickname);
                DfPetWorld.nickname(player,p.pet,p.nickname);
            } else {
                Map<String, String> replacement = new LinkedHashMap<String, String>();
                if (result.bxb().length > Roa64PetCollection.MAX_COLLECTION)
                    throw new IllegalStateException("Collection limit exceeded");
                for (hiu record : result.bxb()) {
                    czn[] row = record.bqM();
                    if (row == null || row.length != 2 || row[0] == null || row[1] == null
                            || replacement.put(row[0].toString(), row[1].toString()) != null)
                        throw new IllegalStateException("Invalid or duplicate collection row");
                }

                Roa64PetCollection.reply(replacement, "", "");
                pets.clear(); pets.putAll(replacement); loaded = true; nextList = System.currentTimeMillis() + 2000;
            }
            pending = null; reply("");
            HostBridge.hostLog("pets: " + (p.rename ? "rename committed" : "collection loaded")
                    + " character=" + player.getGUID().getObjectSpaceGUID() + " count=" + pets.size());
        } catch (Exception failure) {
            pending = null; loaded = false; reply("pet_error_retry");
            HostBridge.hostLog("pets: collection result rejected: " + failure);
        }
    }
    public static void tick() {
        for (Iterator<Map.Entry<Integer, DfPetCollections>> it = services.entrySet().iterator(); it.hasNext();) {
            DfPetCollections service = it.next().getValue();
            if (jej.gcl.br(service.player.getGUID()) != service.player) {
                service.selfDestruct(); it.remove(); continue;
            }
            Pending p = service.pending;
            if (p != null && System.currentTimeMillis() >= p.nextAttempt) {
                if (p.attempts < 3) service.query();
                else { service.pending = null; service.loaded = false; service.reply("pet_error_retry"); }
            }
        }
    }
    public static void worldChanged(jis owner) {
        DfPetCollections service=services.get(owner.getGUID().getObjectSpaceGUID());
        if(service!=null&&service.player==owner&&service.loaded)service.reply("");
    }
    @Override public void cleanUp() { pending = null; pets.clear(); super.cleanUp(); }
}
