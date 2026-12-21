package dfhost.proxy;


public final class Roa64Journal {
    public static final int REQUEST = 2156, RESPONSE = 2157, INTERNAL = 0x7f04;
    private Roa64Journal() { }

    public static final class Request {
        public int quest, step, type, tag, page;
        public String faction;
    }

    public static Request request(byte[] payload) throws ProxyCodecException {
        if (payload.length > 1024) throw new ProxyCodecException("Journal request too large");
        ProxyCodec.Source in = new ProxyCodec.Source(payload, 0, payload.length);
        Request r = new Request();
        r.quest = in.i32();
        int flag = in.u8();
        if (flag > 1) throw new ProxyCodecException("Invalid journal boolean");
        r.step = in.i32(); r.type = in.i32(); r.tag = in.i32();
        r.faction = ProxyCodec.readString(in);
        r.page = in.i32();
        if (in.remaining() != 0 || r.type < 0 || r.type > 7 || r.page < 0 || r.page > 100000
                || r.faction != null && r.faction.length() > 256)
            throw new ProxyCodecException("Invalid journal request");
        return r;
    }

    public static final class Entry {
        public int id, step, skill;
        public String name = "", vendor = "", location = "", start = "";
        public String[] history = new String[0], progressText = new String[0];
        public int[] targets = new int[0], counts = new int[0];
        public int[] rewards = new int[0], quantities = new int[0];
        public boolean counted, complete, randomRewards;
        public float progress = -1;
    }

    public static final class Reply {
        public int type, tag, quest = -1, shown, total, factionType;
        public String faction = "";
        public int[] activeFactions = new int[0], solvedFactions = new int[0];
        public Entry[] active = new Entry[0], solved = new Entry[0];
        public Entry detail;
        public boolean abandoned;
    }

    private static void ints(ProxyCodec.Sink out, int[] values) throws ProxyCodecException {
        if (values == null) values = new int[0];
        if (values.length > 4096) throw new ProxyCodecException("Journal array too large");
        out.u16(values.length);
        for (int v : values) out.i32(v);
    }

    private static void text(ProxyCodec.Sink out, String value) throws ProxyCodecException {
        out.u16(2154); out.u16(303);
        ProxyCodec.writeString(out, value == null ? "" : value);
        out.u16(0); out.u16(0);
    }

    private static void texts(ProxyCodec.Sink out, String[] values) throws ProxyCodecException {
        if (values == null) values = new String[0];
        if (values.length > 4096) throw new ProxyCodecException("Journal text array too large");
        out.u16(values.length);
        for (String value : values) text(out, value);
    }

    private static void entry(ProxyCodec.Sink out, Entry e, int kind) throws ProxyCodecException {
        out.u16(kind);
        if (kind == 2158) texts(out, e.history);
        ProxyCodec.writeString(out, e.name);
        out.i32(e.id);
        if (kind == 2160) { text(out, e.start); return; }
        if (kind == 2159) {
            out.u8(e.randomRewards ? 1 : 0); out.i32(0); text(out, e.start);
            ints(out, e.quantities); ints(out, e.rewards); return;
        }
        out.u8(0); out.i32(e.step); out.u8(e.randomRewards ? 1 : 0);
        out.i32(0); out.i32(0); out.i32(0);
        out.i32(Float.floatToIntBits(e.progress));
        texts(out, e.progressText); ints(out, e.quantities); ints(out, e.rewards);
        out.u8(e.counted ? 1 : 0); out.i32(e.skill); text(out, e.start);
        ints(out, e.counts); ints(out, e.targets); out.u8(e.complete ? 1 : 0);
        ProxyCodec.writeString(out, e.location); ProxyCodec.writeString(out, e.vendor);
    }

    public static byte[] reply(Reply r) throws ProxyCodecException {
        ProxyCodec.Sink out = new ProxyCodec.Sink(512);
        ints(out, r.activeFactions);
        if (r.active.length > 4096 || r.solved.length > 4096) throw new ProxyCodecException("Too many journal entries");
        out.u16(r.active.length);
        for (Entry e : r.active) entry(out, e, 2158);
        out.i32(r.quest); out.u8(0); out.i32(r.shown); out.i32(r.total);
        out.i32(0); out.i32(r.factionType); out.i32(r.type); out.i32(r.tag);
        out.u8(r.abandoned ? 1 : 0);
        if (r.detail == null) out.u16(0xffff); else entry(out, r.detail, 2159);
        ProxyCodec.writeString(out, r.faction);
        ints(out, r.solvedFactions); out.u16(r.solved.length);
        for (Entry e : r.solved) entry(out, e, 2160);
        return out.toByteArray();
    }
}
