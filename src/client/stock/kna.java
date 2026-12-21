// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;

class kna
implements Runnable {
    final /* synthetic */ Throwable azfa;
    final /* synthetic */ List azfb;
    final /* synthetic */ bnm azfc;

    kna(bnm bnm2, Throwable throwable, List list) {
        this.azfc = bnm2;
        this.azfa = throwable;
        this.azfb = list;
    }

    @Override
    public void run() {
        if (this.azfa != null) {
            nhv.aav(5, "SFClan", "handleClanMembersRequestMessage() pso_titles lookup failed: " + this.azfa.getMessage());
        } else if (this.azfb != null && this.azfc.azdb != null) {
            HashMap<String, Long> hashMap = new HashMap<String, Long>();
            for (Object object : this.azfb) {
                Object object2 = object.get((Object)"_id");
                Object object3 = object.get((Object)"last_time_player_was_online");
                if (object2 == null || !(object3 instanceof Number)) continue;
                hashMap.put(object2.toString(), ((Number)object3).longValue());
            }
            for (int i = 0; i < this.azfc.azdb.length; ++i) {
                Object object;
                if (this.azfc.azdb[i] == null || (object = (Long)hashMap.get(this.azfc.azdb[i].toString())) == null) continue;
                this.azfc.azdc[i] = (Long)object;
            }
        }
        this.azfc.azez.aaa(this.azfc.azdd, this.azfc.azdm, this.azfc.azdb, this.azfc.azem, this.azfc.azer, this.azfc.azes, this.azfc.azet, this.azfc.azeu, this.azfc.azew, this.azfc.azex, this.azfc.azey, this.azfc.azdc);
    }
}

