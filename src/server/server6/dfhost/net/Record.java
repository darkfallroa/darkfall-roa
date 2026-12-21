package dfhost.net;








public final class Record {

    public static final int GUID_ABSENT = 0;

    public static final int GUID_SHORT = 6;

    public static final int GUID_LONG = 8;

    public static final int GUID_AUTO = -1;

    public final int type;
    public final byte[] payload;
    public final long src;
    public final long dst;

    public final int flags;

    public final int srcForm;
    public final int dstForm;

    public Record(int type, byte[] payload) {
        this(type, payload, 0L, 0L);
    }

    public Record(int type, byte[] payload, long src, long dst) {
        this(type, payload, src, dst, -1, GUID_AUTO, GUID_AUTO);
    }

    public Record(int type, byte[] payload, long src, long dst, int flags, int srcForm, int dstForm) {
        if (payload == null) {
            throw new IllegalArgumentException("payload must not be null");
        }
        this.type = type;
        this.payload = payload;
        this.src = src;
        this.dst = dst;
        this.flags = flags;
        this.srcForm = srcForm;
        this.dstForm = dstForm;
    }


    public Record withGuidForms(int newSrcForm, int newDstForm) {
        return new Record(type, payload, src, dst, -1, newSrcForm, newDstForm);
    }

    public int length() {
        return payload.length;
    }

    public static String guidString(long g) {
        if (g == 0) {
            return "-";
        }
        String h = Long.toHexString(g);
        StringBuilder sb = new StringBuilder("0x");
        for (int i = h.length(); i < 16; i++) {
            sb.append('0');
        }
        return sb.append(h).toString();
    }

    public static String hex(byte[] b, int off, int len) {
        StringBuilder sb = new StringBuilder(len * 3);
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            int v = b[off + i] & 0xff;
            sb.append(Character.forDigit(v >> 4, 16)).append(Character.forDigit(v & 15, 16));
        }
        return sb.toString();
    }

    public static String hex(byte[] b) {
        return hex(b, 0, b.length);
    }


    public String describe(RecordCodec codec, int maxBytes) {
        StringBuilder sb = new StringBuilder();
        sb.append("type ").append(type);
        String n = codec == null ? null : codec.typeName(type);
        if (n != null) {
            sb.append(" (").append(n).append(')');
        }
        sb.append(" len ").append(payload.length);
        if (flags >= 0) {
            sb.append(" flags 0x").append(Integer.toHexString(flags));
        }
        sb.append(" src ").append(guidString(src));
        if (srcForm == GUID_SHORT) {
            sb.append("/6");
        }
        sb.append(" dst ").append(guidString(dst));
        if (dstForm == GUID_SHORT) {
            sb.append("/6");
        }
        int n2 = Math.min(maxBytes, payload.length);
        sb.append(" data ").append(hex(payload, 0, n2));
        if (n2 < payload.length) {
            sb.append(" ..");
        }
        return sb.toString();
    }

    public String toString() {
        return describe(null, 32);
    }
}
