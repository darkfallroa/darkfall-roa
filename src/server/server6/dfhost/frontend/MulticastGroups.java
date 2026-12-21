package dfhost.frontend;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;











final class MulticastGroups {

    static final int OP_CREATE = 0, OP_DELETE = 1, OP_ADD = 2, OP_REMOVE = 3;

    static final int GROUP_NODE = 65529;

    static final class Group {
        final long guid;
        final int ownerNode;
        final Set<Long> members = new LinkedHashSet<Long>();
        volatile long messages, copies;

        Group(long guid, int ownerNode) {
            this.guid = guid;
            this.ownerNode = ownerNode;
        }
    }

    private final Map<Long, Group> groups = new ConcurrentHashMap<Long, Group>();
    final AtomicLong ops = new AtomicLong(), messages = new AtomicLong(), copies = new AtomicLong();

    static String opName(int op) {
        return op == OP_CREATE ? "create" : op == OP_DELETE ? "delete" : op == OP_ADD ? "add" : op == OP_REMOVE ? "remove"
                : "op" + op;
    }


    int apply(int op, long group, List<Long> members, int fromNode, StringBuilder note) {
        ops.incrementAndGet();
        Group g = groups.get(group);
        switch (op) {
            case OP_CREATE:
                if (g != null) {
                    note.append(" (group existed with ").append(g.members.size()).append(" members; replaced)");
                }
                g = new Group(group, fromNode);
                synchronized (g) {
                    g.members.addAll(members);
                }
                groups.put(group, g);
                return g.members.size();
            case OP_DELETE:
                if (groups.remove(group) == null) {
                    note.append(" (unknown group)");
                }
                return -1;
            case OP_ADD:
                if (g == null) {
                    note.append(" (unknown group: created)");
                    g = new Group(group, fromNode);
                    groups.put(group, g);
                }
                synchronized (g) {
                    g.members.addAll(members);
                    return g.members.size();
                }
            case OP_REMOVE:
                if (g == null) {
                    note.append(" (unknown group)");
                    return -1;
                }
                synchronized (g) {
                    g.members.removeAll(members);
                    return g.members.size();
                }
            default:
                note.append(" (unknown operation; ignored)");
                return g == null ? -1 : g.members.size();
        }
    }


    List<Long> membersForSend(long group) {
        Group g = groups.get(group);
        if (g == null) {
            return null;
        }
        List<Long> l;
        synchronized (g) {
            l = new ArrayList<Long>(g.members);
        }
        g.messages++;
        g.copies += l.size();
        messages.incrementAndGet();
        copies.addAndGet(l.size());
        return l;
    }

    int size(long group) {
        Group g = groups.get(group);
        if (g == null) {
            return -1;
        }
        synchronized (g) {
            return g.members.size();
        }
    }


    int removeNode(int node) {
        int n = 0;
        for (Group g : groups.values()) {
            synchronized (g) {
                for (java.util.Iterator<Long> it = g.members.iterator(); it.hasNext();) {
                    if (Guid.node(it.next()) == node) {
                        it.remove();
                        n++;
                    }
                }
            }
        }
        return n;
    }

    int groupCount() {
        return groups.size();
    }

    String report() {
        return groups.size() + " multicast group(s), " + ops.get() + " 281 ops, " + messages.get() + " group messages -> "
                + copies.get() + " copies";
    }
}
