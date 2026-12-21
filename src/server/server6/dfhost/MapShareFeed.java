package dfhost;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;






















public final class MapShareFeed {
    public static final int CHUNK = 40;
    public static final float MOVE_EPS = 2.0f;


    public static final class Member {
        public int m;
        public String name;
        public float x, z;

        public Object clan;

        public Object party;
        public boolean share = true;


        public boolean ready = true;

        public Member(int m, String name, float x, float z, Object clan, Object party, boolean share) {
            this.m = m;
            this.name = name;
            this.x = x;
            this.z = z;
            this.clan = clan;
            this.party = party;
            this.share = share;
        }
    }

    static final class Sent {
        char kind;
        float x, z;
        String name;
    }


    public static final class Out {
        public final int m;
        public final List<String> lines = new ArrayList<String>();

        Out(int m) {
            this.m = m;
        }
    }

    private final long fullMs;
    private final Map<Integer, Map<Integer, Sent>> last = new HashMap<Integer, Map<Integer, Sent>>();
    private final Map<Integer, Long> lastFull = new HashMap<Integer, Long>();
    private final Set<Integer> toldOff = new HashSet<Integer>();
    private final Set<Integer> forced = new HashSet<Integer>();
    public int linesSent = 0, entriesSent = 0, rounds = 0;

    public MapShareFeed(long fullMs) {
        this.fullMs = fullMs;
    }


    public void force(int m) {
        forced.add(Integer.valueOf(m));
        toldOff.remove(Integer.valueOf(m));
    }


    public static char kind(Member to, Member of) {
        if (to.party != null && to.party.equals(of.party)) return 'p';
        if (to.clan != null && to.clan.equals(of.clan)) return 'c';
        return 0;
    }

    static String num(float v) {
        return String.format(Locale.US, "%.1f", Float.valueOf(v));
    }

    static String entry(char kind, Member u) {
        String n = u.name == null ? "?" : u.name.replace('|', ' ').trim();
        return kind + " " + u.m + " " + num(u.x) + " " + num(u.z) + " " + (n.length() == 0 ? "?" : n);
    }


    public List<Out> compute(List<Member> online, long now) {
        rounds++;
        List<Out> result = new ArrayList<Out>();
        Set<Integer> here = new HashSet<Integer>();
        for (Member r : online) here.add(Integer.valueOf(r.m));
        last.keySet().retainAll(here);
        lastFull.keySet().retainAll(here);
        toldOff.retainAll(here);
        for (Member r : online) {
            Integer key = Integer.valueOf(r.m);
            if (!r.ready) continue;
            if (!r.share) {
                if (!toldOff.contains(key)) {
                    Out o = new Out(r.m);
                    o.lines.add("off");
                    result.add(o);
                    toldOff.add(key);
                }
                last.remove(key);
                lastFull.remove(key);
                forced.remove(key);
                continue;
            }
            boolean wasOff = toldOff.remove(key);
            List<Member> mates = new ArrayList<Member>();
            List<Character> kinds = new ArrayList<Character>();
            for (Member u : online) {
                if (u == r || u.m == r.m || !u.share) continue;
                char k = kind(r, u);
                if (k == 0) continue;
                mates.add(u);
                kinds.add(Character.valueOf(k));
            }
            Map<Integer, Sent> prev = last.get(key);
            Long lf = lastFull.get(key);
            boolean wasForced = forced.remove(key);
            boolean full = prev == null || wasOff || wasForced || (lf != null && !mates.isEmpty() && now - lf.longValue() >= fullMs);
            Map<Integer, Sent> next = new HashMap<Integer, Sent>();
            List<String> entries = new ArrayList<String>();
            for (int i = 0; i < mates.size(); i++) {
                Member u = mates.get(i);
                char k = kinds.get(i).charValue();
                Sent s = prev == null ? null : prev.get(Integer.valueOf(u.m));
                boolean changed = s == null || s.kind != k || !eq(s.name, u.name)
                        || Math.abs(s.x - u.x) >= MOVE_EPS || Math.abs(s.z - u.z) >= MOVE_EPS;
                Sent n = new Sent();
                if (full || changed) {
                    n.kind = k;
                    n.x = u.x;
                    n.z = u.z;
                    n.name = u.name;
                    entries.add(entry(k, u));
                } else {
                    n = s;
                }
                next.put(Integer.valueOf(u.m), n);
            }
            List<String> gone = new ArrayList<String>();
            if (!full && prev != null) {
                for (Iterator<Integer> it = prev.keySet().iterator(); it.hasNext();) {
                    Integer g = it.next();
                    if (!next.containsKey(g)) gone.add("- " + g);
                }
            }
            last.put(key, next);
            if (full) {
                lastFull.put(key, Long.valueOf(now));
                Out o = new Out(r.m);
                String head = "full share=1 n=" + entries.size();
                for (int i = 0; i < entries.size() || i == 0; i += CHUNK) {
                    StringBuilder b = new StringBuilder(i == 0 ? head : "more");
                    for (int k = i; k < Math.min(entries.size(), i + CHUNK); k++) b.append(" | ").append(entries.get(k));
                    o.lines.add(b.toString());
                }
                entriesSent += entries.size();
                result.add(o);
            } else if (!entries.isEmpty() || !gone.isEmpty()) {
                List<String> all = new ArrayList<String>(entries);
                all.addAll(gone);
                Out o = new Out(r.m);
                for (int i = 0; i < all.size(); i += CHUNK) {
                    StringBuilder b = new StringBuilder("delta");
                    for (int k = i; k < Math.min(all.size(), i + CHUNK); k++) b.append(" | ").append(all.get(k));
                    o.lines.add(b.toString());
                }
                entriesSent += all.size();
                result.add(o);
            }
        }
        for (Out o : result) linesSent += o.lines.size();
        return result;
    }

    static boolean eq(String a, String b) {
        return a == null ? b == null : a.equals(b);
    }

    public String report() {
        return "mapshare: rounds=" + rounds + " lines=" + linesSent + " entries=" + entriesSent + " recipients=" + last.size() + " off=" + toldOff.size();
    }



    static int fails = 0, checks = 0;

    static void check(String what, boolean ok) {
        checks++;
        if (!ok) fails++;
        System.out.println((ok ? "PASS " : "FAIL ") + what);
    }

    static String joined(List<Out> outs, int m) {
        StringBuilder b = new StringBuilder();
        for (Out o : outs) if (o.m == m) for (String l : o.lines) b.append(l).append('\n');
        return b.toString();
    }

    public static void main(String[] args) {
        MapShareFeed f = new MapShareFeed(15000);
        Object wolves = "clanW", bears = "clanB", party1 = "party1";
        Member a = new Member(1, "Ann A", 10, 20, wolves, null, true);
        Member b = new Member(2, "Bob B", 100, 200, wolves, null, true);
        Member c = new Member(3, "Cid C", 300, 400, bears, null, true);
        Member d = new Member(4, "Dee D", 500, 600, null, null, true);
        List<Member> on = new ArrayList<Member>();
        on.add(a); on.add(b); on.add(c); on.add(d);
        List<Out> r = f.compute(on, 0);
        check("A sees clan mate B", joined(r, 1).contains("| c 2 100.0 200.0 Bob B"));
        check("A does not see C (other clan) or D (no clan)", !joined(r, 1).contains(" 3 ") && !joined(r, 1).contains(" 4 "));
        check("B sees A", joined(r, 2).contains("| c 1 10.0 20.0 Ann A"));
        check("C gets an empty full list", joined(r, 3).equals("full share=1 n=0\n"));
        check("D gets an empty full list", joined(r, 4).equals("full share=1 n=0\n"));
        r = f.compute(on, 2500);
        check("nothing moved: nothing sent", r.isEmpty());
        b.x = 101;
        r = f.compute(on, 5000);
        check("a 1 m move is not sent", r.isEmpty());
        b.x = 110;
        r = f.compute(on, 7500);
        check("a 10 m move is a delta to A only", joined(r, 1).equals("delta | c 2 110.0 200.0 Bob B\n") && joined(r, 2).length() == 0 && joined(r, 3).length() == 0);

        a.party = party1; d.party = party1;
        r = f.compute(on, 10000);
        check("A sees party member D (no clan) as p", joined(r, 1).contains("| p 4 500.0 600.0 Dee D"));
        check("D sees A as p, still not B", joined(r, 4).contains("| p 1 10.0 20.0 Ann A") && !joined(r, 4).contains(" 2 "));
        b.party = party1;
        r = f.compute(on, 12000);
        check("party wins over clan: A gets B as p", joined(r, 1).contains("| p 2 110.0 200.0 Bob B"));
        check("C never sees anything", joined(r, 3).length() == 0);

        b.share = false;
        r = f.compute(on, 13000);
        check("B off: B told 'off'", joined(r, 2).equals("off\n"));
        check("B off: A gets '- 2'", joined(r, 1).contains("- 2"));
        check("B off: D gets '- 2'", joined(r, 4).contains("- 2"));
        a.x = 50;
        r = f.compute(on, 14000);
        check("B off: B does not receive A's move (reciprocal)", joined(r, 2).length() == 0);
        check("B off: A's move still reaches D", joined(r, 4).contains("p 1 50.0 20.0 Ann A"));
        r = f.compute(on, 30000);
        check("periodic full to A without B", joined(r, 1).startsWith("full share=1 n=1") && !joined(r, 1).contains(" 2 "));
        check("periodic full: B still nothing", joined(r, 2).length() == 0);
        check("no periodic full for C (no mates)", joined(r, 3).length() == 0);
        b.share = true;
        r = f.compute(on, 31000);
        check("B on again: full list for B with A and D", joined(r, 2).startsWith("full share=1 n=2") && joined(r, 2).contains(" 1 ") && joined(r, 2).contains(" 4 "));
        check("B on again: A gets B back", joined(r, 1).contains("p 2 110.0 200.0 Bob B"));
        f.force(2);
        r = f.compute(on, 31500);
        check("a forced full list is sent once", joined(r, 2).startsWith("full share=1 n=2"));
        r = f.compute(on, 31800);
        check("... and not again in the next round", joined(r, 2).length() == 0);

        Member e = new Member(6, "Eve E", 7, 7, wolves, null, true);
        e.ready = false;
        on.add(e);
        r = f.compute(on, 31900);
        check("not ready: Eve gets nothing, A sees her", joined(r, 6).length() == 0 && joined(r, 1).contains("c 6 7.0 7.0 Eve E"));
        e.ready = true;
        r = f.compute(on, 31950);
        check("ready: Eve gets her first full list", joined(r, 6).startsWith("full share=1"));
        on.remove(e);

        on.remove(d);
        r = f.compute(on, 32000);
        check("D logged out: A gets '- 4'", joined(r, 1).contains("- 4"));

        MapShareFeed g = new MapShareFeed(15000);
        List<Member> big = new ArrayList<Member>();
        for (int i = 0; i < 101; i++) big.add(new Member(1000 + i, "P " + i, i, i, wolves, null, true));
        r = g.compute(big, 0);
        String j = joined(r, 1000);
        check("100 mates in 3 lines (40 per line)", j.split("\n").length == 3 && j.startsWith("full share=1 n=100") && j.split("\n")[1].startsWith("more |"));
        check("names with '|' are cleaned", entry('c', new Member(5, "A|B", 0, 0, null, null, true)).equals("c 5 0.0 0.0 A B"));
        System.out.println(f.report());
        System.out.println(fails == 0 ? "ALL PASS (" + checks + ")" : fails + " FAILURE(S) of " + checks);
        System.exit(fails == 0 ? 0 : 1);
    }
}
