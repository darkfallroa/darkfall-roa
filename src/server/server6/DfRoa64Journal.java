import dfhost.HostBridge;
import dfhost.proxy.Roa64Journal;
import dfhost.proxy.Roa64Journal.Entry;
import dfhost.proxy.Roa64Journal.Reply;
import dfhost.proxy.Roa64Journal.Request;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGUID;


public final class DfRoa64Journal {
    private DfRoa64Journal() { }

    private static Object field(Object object, String name) throws Exception {
        java.lang.reflect.Field f = object.getClass().getDeclaredField(name);
        f.setAccessible(true);
        return f.get(object);
    }

    private static boolean faction(SFComplexQuestDefinitionNew definition, String name) {
        return name == null || name.length() == 0 || definition.FactionAvatar.equals("r_" + name)
                || definition.FactionAvatar.equals(name);
    }

    private static int[] factions(int[] quests) {
        TreeSet<Integer> ids = new TreeSet<Integer>();
        for (int id : quests) {
            SFComplexQuestDefinitionNew definition = hsj.bwE().ql(id);
            if (definition != null) {
                int type = hsj.bvJ().getType(definition.FactionAvatar);
                if (type > 0) ids.add(Integer.valueOf(type));
            }
        }
        int[] result = new int[ids.size()]; int i = 0;
        for (Integer id : ids) result[i++] = id.intValue();
        return result;
    }

    private static Entry entry(jis player, fiu persistence, SFComplexQuestDefinitionNew definition,
            boolean solved) throws Exception {
        Entry e = new Entry();
        e.id = definition.ID; e.name = definition.Name; e.location = definition.TileLocation;
        gms state = (gms) ((Map) field(persistence, "gei")).get(Integer.valueOf(e.id));
        e.step = solved ? definition.SubQuestIDs.length - 1 : state == null ? 0 : ((Number) state.fGJ).intValue();
        if (e.step < 0 || e.step >= definition.SubQuestIDs.length) throw new IllegalStateException("Invalid saved quest step");
        e.vendor = state != null && state.fGI instanceof String ? (String) state.fGI : "";
        SFSimpleQuestDefinitionNew step = definition.getQuestDefinition(e.step);
        if (step == null) throw new IllegalStateException("Missing quest definition " + e.id);
        e.start = solved ? step.QuestDiaryText : step.QuestStartText;
        e.progressText = new String[]{step.ShortDescription};
        e.history = new String[e.step];
        for (int i = 0; i < e.step; i++) {
            SFSimpleQuestDefinitionNew previous = definition.getQuestDefinition(i);
            e.history[i] = previous == null ? "" : previous.QuestDiaryText;
        }
        if (!solved && step.TargetedResources.length > 0) {
            List counters = (List) ((Map) field(persistence, "gel")).get(Integer.valueOf(e.id));
            e.targets = new int[step.TargetedResources.length]; e.counts = new int[e.targets.length];
            int required = 0, done = 0;
            for (int i = 0; i < e.targets.length; i++) {
                e.targets[i] = hsj.bvJ().getType(step.TargetedResources[i].ResourceName);
                int amount = Math.max(0, step.TargetedResources[i].Amount);
                required += amount;
                if (counters != null) for (Object value : counters) {
                    gms counter = (gms) value;
                    if (hsj.bvJ().isDescendant(((Number) counter.fGI).intValue(), e.targets[i]))
                        e.counts[i] += ((Number) counter.fGJ).intValue();
                }
                if ("GATHER_QUEST".equals(step.Type.name()) && player.bQR() != null
                        && player.bQR().eR() != null && player.bQR().eR().rK() != null
                        && player.bQR().eR().rK().ccY() != null)
                    e.counts[i] = player.bQR().eR().rK().ccY().u(e.targets[i], true);
                done += Math.min(amount, e.counts[i]);
            }
            e.counted = required > 0;
            if (e.counted) { e.progress = 100.0f * done / required; e.complete = done >= required; }
        }
        ArrayList<Integer> rewards = new ArrayList<Integer>(), quantities = new ArrayList<Integer>();
        for (int i = 0; i < definition.SubQuestIDs.length; i++) {
            SFSimpleQuestDefinitionNew rewardStep = definition.getQuestDefinition(i);
            if (rewardStep == null) continue;
            for (int j = 0; j < rewardStep.Rewards.length; j++) {
                int type = hsj.bvJ().getType(rewardStep.Rewards[j].ResourceName);
                if (type > 0) { rewards.add(type); quantities.add(rewardStep.Rewards[j].Amount); }
                if (rewardStep.Rewards[j].Probability < 1.0f) e.randomRewards = true;
            }
        }
        e.rewards = new int[rewards.size()]; e.quantities = new int[quantities.size()];
        for (int i = 0; i < e.rewards.length; i++) { e.rewards[i] = rewards.get(i); e.quantities[i] = quantities.get(i); }
        return e;
    }

    public static void handle(long src, long dst, byte[] payload) throws Exception {
        SFGUID source = new SFGUID(src), target = new SFGUID(dst);
        if (source.getNodeID() < 1024 || target.getObjectGUID() != 50) return;
        kof object = jej.gcl == null ? null : jej.gcl.br(target);
        if (!(object instanceof jis)) return;
        jis player = (jis) object;
        if (player.uD() != source.getNodeID()) return;
        Request request = Roa64Journal.request(payload);
        fiu persistence = player.bRg();
        Reply reply = new Reply(); reply.type = request.type; reply.tag = request.tag;
        reply.faction = request.faction == null ? "" : request.faction;
        reply.factionType = hsj.bvJ().getType("r_" + reply.faction);
        int[] active = persistence.aPH(), solved = persistence.aPJ();
        if (request.type == 0) reply.activeFactions = factions(active);
        else if (request.type == 1) reply.solvedFactions = factions(solved);
        else if (request.type == 2 || request.type == 3) {
            ArrayList<Entry> entries = new ArrayList<Entry>();
            int[] ids = request.type == 2 ? active : solved;
            for (int id : ids) {
                SFComplexQuestDefinitionNew definition = hsj.bwE().ql(id);
                if (definition != null && faction(definition, reply.faction)) entries.add(entry(player, persistence, definition, request.type == 3));
            }
            reply.total = entries.size();
            if (request.type == 2) reply.active = entries.toArray(new Entry[entries.size()]);
            else {
                int from = Math.min(entries.size(), request.page), to = Math.min(entries.size(), from + 20);
                reply.solved = entries.subList(from, to).toArray(new Entry[to - from]); reply.shown = to - from;
            }
        } else if (request.type == 4) {
            boolean owned = false;
            for (int id : active) if (id == request.quest) owned = true;
            for (int id : solved) if (id == request.quest) owned = true;
            SFComplexQuestDefinitionNew definition = owned ? hsj.bwE().ql(request.quest) : null;
            if (definition != null) reply.detail = entry(player, persistence, definition, true);
        } else {
            HostBridge.hostLog("roa64: journal operation " + request.type + " is not implemented; no quest state changed");
            return;
        }
        HostBridge.routerIfAny().sendFrame(Roa64Journal.RESPONSE, dst, src, Roa64Journal.reply(reply));
        HostBridge.hostLog("roa64: journal type=" + request.type + " active=" + active.length + " solved=" + solved.length
                + " entries=" + reply.active.length + " target=" + source);
    }
}
