package dfhost.proxy;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;





public final class Roa64PetCollection {
    public static final int ENTRY = 2506, REQUEST = 2507, REPLY = 2508;
    public static final int INTERNAL = 0x7f09;
    public static final int LIST = 0, SUMMON = 1, DISMISS = 2, RENAME = 3;
    public static final int MAX_COLLECTION = 4096;
    private Roa64PetCollection() { }

    public static final class Request {
        public final int action;
        public final String pet, nickname;
        private Request(int action, String pet, String nickname) {
            this.action = action; this.pet = pet; this.nickname = nickname;
        }
    }
    public static final class Reply {
        public final String active, error;
        public final Map<String, String> pets;
        private Reply(String active, String error, Map<String, String> pets) {
            this.active = active; this.error = error; this.pets = java.util.Collections.unmodifiableMap(pets);
        }
    }
    public static final class Envelope {
        public final int account;
        public final Request request;
        private Envelope(int account, Request request) { this.account = account; this.request = request; }
    }

    public static byte[] authenticated(int client, int character, int server, int account,
            long source, long target, byte[] bytes) throws ProxyCodecException {
        if (client < 1024 || client > 65500 || character < 50000 || character >= 0x100000
                || server < 300 || server > 399 || node(source) != client || node(target) != server
                || space(target) != character || (target & 0xfffffL) != 50 || account <= 0)
            throw new ProxyCodecException("Pet request must target its authenticated character");
        request(bytes);
        ProxyCodec.Sink out = new ProxyCodec.Sink(bytes.length + 4);
        out.i32(account); out.bytes(bytes, 0, bytes.length); return out.toByteArray();
    }

    public static Envelope unwrap(byte[] bytes) throws ProxyCodecException {
        if (bytes == null || bytes.length < 4 || bytes.length > 516)
            throw new ProxyCodecException("Invalid pet service envelope");
        ProxyCodec.Source in = new ProxyCodec.Source(bytes, 0, bytes.length);
        int account = in.i32();
        if (account <= 0) throw new ProxyCodecException("Authenticated account required");
        return new Envelope(account, request(java.util.Arrays.copyOfRange(bytes, 4, bytes.length)));
    }
    public static long clientManager(long source) {
        return ((long)node(source) << 48) | (2L << 20) | 1L;
    }
    public static boolean acceptsInternal(int peer, int frontend, int own, long source, long target) {
        return peer == frontend && own >= 300 && own <= 399 && node(target) == own
                && node(source) >= 1024 && node(source) <= 65500
                && space(target) >= 50000 && space(target) < 0x100000 && (target & 0xfffffL) == 50;
    }
    private static int node(long guid) { return (int)((guid >>> 48) & 0xffff); }
    private static int space(long guid) { return (int)((guid >>> 20) & 0xfffffff); }
    private static boolean validPet(String value, boolean optional) {
        return value != null && ((optional && value.isEmpty())
            || value.length() <= 128 && value.matches("r_Pet [A-Za-z0-9 _-]{1,122}"));
    }
    private static boolean validNickname(String value) {
        return value != null && (value.isEmpty() || value.matches("[A-Za-z0-9]{3,20}")
            && value.replaceAll("[^0-9]", "").length() <= 2);
    }
    public static Request request(byte[] bytes) throws ProxyCodecException {
        if (bytes == null || bytes.length > 512) throw new ProxyCodecException("Invalid pet request length");
        ProxyCodec.Source in = new ProxyCodec.Source(bytes, 0, bytes.length);
        int action = in.i32(), reliable = in.u8();

        String nickname = ProxyCodec.readString(in), pet = ProxyCodec.readString(in);
        if (action < LIST || action > RENAME || reliable > 1 || in.remaining() != 0
                || !validPet(pet, action == LIST || action == DISMISS) || !validNickname(nickname))
            throw new ProxyCodecException("Invalid pet collection action or name");
        return new Request(action, pet, nickname);
    }
    public static byte[] reply(Map<String, String> pets, String active, String error) throws ProxyCodecException {
        if (pets == null || pets.size() > MAX_COLLECTION || !validPet(active, true)
                || (!active.isEmpty() && !pets.containsKey(active)) || error == null || error.length() > 256)
            throw new ProxyCodecException("Invalid pet collection result");
        ProxyCodec.Sink out = new ProxyCodec.Sink(128);
        ProxyCodec.writeString(out, active); out.u8(0); out.u16(pets.size());
        Set<String> keys = new HashSet<String>();
        for (Map.Entry<String, String> item : pets.entrySet()) {
            if (!validPet(item.getKey(), false) || !validNickname(item.getValue())
                    || !keys.add(item.getKey().toLowerCase(java.util.Locale.ROOT)))
                throw new ProxyCodecException("Invalid collected pet row");
            out.u16(ENTRY);

            ProxyCodec.writeString(out, item.getValue()); ProxyCodec.writeString(out, item.getKey());
        }
        ProxyCodec.writeString(out, error); return out.toByteArray();
    }
    public static Reply readReply(byte[] bytes) throws ProxyCodecException {
        if (bytes == null || bytes.length > 700000) throw new ProxyCodecException("Invalid pet reply length");
        ProxyCodec.Source in = new ProxyCodec.Source(bytes, 0, bytes.length);
        String active = ProxyCodec.readString(in); int reliable = in.u8(), size = in.u16();
        if (!validPet(active, true) || reliable > 1 || size > MAX_COLLECTION)
            throw new ProxyCodecException("Invalid pet collection header");
        Map<String, String> pets = new LinkedHashMap<String, String>();
        Set<String> keys = new HashSet<String>();
        for (int i = 0; i < size; i++) {
            if (in.u16() != ENTRY) throw new ProxyCodecException("Unexpected pet collection entry type");
            String nick = ProxyCodec.readString(in), pet = ProxyCodec.readString(in);
            if (!validPet(pet, false) || !validNickname(nick) || !keys.add(pet.toLowerCase(java.util.Locale.ROOT)))
                throw new ProxyCodecException("Invalid or duplicate collected pet");
            pets.put(pet, nick);
        }
        String error = ProxyCodec.readString(in);
        if (in.remaining() != 0 || error == null || error.length() > 256 || !active.isEmpty() && !pets.containsKey(active))
            throw new ProxyCodecException("Invalid pet collection footer");
        return new Reply(active, error, pets);
    }
}
