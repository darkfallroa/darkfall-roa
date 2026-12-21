package dfhost.terrain;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;



































public final class MeshFiles {


    public static final class Soup {
        public float[] v;
        public float[] n;
        public int[] idx;
        public int tris() { return idx.length / 3; }
        public float minY() { float m = Float.MAX_VALUE; for (int i = 1; i < v.length; i += 3) m = Math.min(m, v[i]); return m; }
        public float maxY() { float m = -Float.MAX_VALUE; for (int i = 1; i < v.length; i += 3) m = Math.max(m, v[i]); return m; }
        public float minX() { float m = Float.MAX_VALUE; for (int i = 0; i < v.length; i += 3) m = Math.min(m, v[i]); return m; }
        public float maxX() { float m = -Float.MAX_VALUE; for (int i = 0; i < v.length; i += 3) m = Math.max(m, v[i]); return m; }
        public float minZ() { float m = Float.MAX_VALUE; for (int i = 2; i < v.length; i += 3) m = Math.min(m, v[i]); return m; }
        public float maxZ() { float m = -Float.MAX_VALUE; for (int i = 2; i < v.length; i += 3) m = Math.max(m, v[i]); return m; }
    }

    private MeshFiles() {}

    static ByteBuffer buf(File f) throws IOException {
        return ByteBuffer.wrap(Tiles.readBytes(f)).order(ByteOrder.LITTLE_ENDIAN);
    }


    public static Soup readTer(File f) throws IOException {
        ByteBuffer b = buf(f);
        if (b.remaining() < 24) throw new IOException("too short: " + f);
        int magic = b.getInt(0);
        if (magic != 0x45544653) throw new IOException("not SFTE: " + f);
        int version = b.getInt(4);
        int nv = b.getInt(8), ni = b.getInt(12);
        if (version != 1) throw new IOException("SFTE version " + version + ": " + f);
        if (nv <= 0 || ni <= 0 || ni % 3 != 0) throw new IOException("bad counts V=" + nv + " I=" + ni + ": " + f);
        long vstart = (long) b.limit() - 4L * ni - 32L * nv;
        if (vstart < 24) throw new IOException("vertex block offset " + vstart + " < header: " + f);
        Soup s = new Soup();
        s.v = new float[3 * nv];
        s.n = new float[3 * nv];
        int p = (int) vstart;
        for (int i = 0; i < nv; i++) {
            s.v[3 * i] = b.getFloat(p);
            s.v[3 * i + 1] = b.getFloat(p + 4);
            s.v[3 * i + 2] = b.getFloat(p + 8);
            s.n[3 * i] = b.getFloat(p + 12);
            s.n[3 * i + 1] = b.getFloat(p + 16);
            s.n[3 * i + 2] = b.getFloat(p + 20);
            p += 32;
        }
        s.idx = new int[ni];
        for (int i = 0; i < ni; i++) {
            int k = b.getInt(p); p += 4;
            if (k < 0 || k >= nv) throw new IOException("index " + k + " out of range at " + i + ": " + f);
            s.idx[i] = k;
        }
        return s;
    }


    public static Soup readSfm(File f) throws IOException {
        ByteBuffer b = buf(f);
        if (b.remaining() < 48) throw new IOException("too short: " + f);
        if (b.getInt(0) != 0x454d4653) throw new IOException("not SFME: " + f);
        int nv = b.getInt(8), ni = b.getInt(12), stride = b.getInt(24);
        if (nv <= 0 || ni <= 0 || ni % 3 != 0) throw new IOException("bad counts V=" + nv + " I=" + ni + ": " + f);
        if (stride < 12 || stride > 128) throw new IOException("vertex stride " + stride + ": " + f);
        int isz = -1;
        long vstart = -1;
        for (int cand = 2; cand <= 4; cand += 2) {
            long vs = (long) b.limit() - (long) cand * ni - (long) stride * nv;
            if (vs >= 28 && vs <= 65536) { isz = cand; vstart = vs; if (cand == 2 && nv <= 65536) break; }
        }
        if (isz < 0) throw new IOException("cannot locate the vertex block (V=" + nv + " I=" + ni + " stride=" + stride + " len=" + b.limit() + "): " + f);
        Soup s = new Soup();
        s.v = new float[3 * nv];
        s.n = stride >= 24 ? new float[3 * nv] : null;
        int p = (int) vstart;
        for (int i = 0; i < nv; i++) {
            s.v[3 * i] = b.getFloat(p);
            s.v[3 * i + 1] = b.getFloat(p + 4);
            s.v[3 * i + 2] = b.getFloat(p + 8);
            if (s.n != null) { s.n[3 * i] = b.getFloat(p + 12); s.n[3 * i + 1] = b.getFloat(p + 16); s.n[3 * i + 2] = b.getFloat(p + 20); }
            p += stride;
        }
        s.idx = new int[ni];
        for (int i = 0; i < ni; i++) {
            int k = isz == 2 ? (b.getShort(p) & 0xffff) : b.getInt(p);
            p += isz;
            if (k < 0 || k >= nv) throw new IOException("index " + k + " out of range at " + i + ": " + f);
            s.idx[i] = k;
        }
        return s;
    }


    public static final class Collision {
        public int flags;
        public int[] items;
        public Soup own;
        public float[] rootBox;
    }


    public static Collision readCollision(File f) throws IOException {
        ByteBuffer b = buf(f);
        if (b.remaining() < 7) throw new IOException("too short: " + f);
        int magic = b.get() & 0xff;
        if (magic != 0xC5) throw new IOException("magic 0x" + Integer.toHexString(magic) + ": " + f);
        Collision c = new Collision();
        c.flags = b.get() & 0xff;
        b.get();
        int n = b.getInt();
        if (n < 0 || (long) n * 32 > b.remaining()) throw new IOException("bad node count " + n + ": " + f);
        c.rootBox = new float[6];
        for (int i = 0; i < n; i++) {
            if (i == 0) for (int k = 0; k < 6; k++) c.rootBox[k] = b.getFloat();
            else b.position(b.position() + 24);
            b.getInt(); b.getInt();
        }
        int m = b.getInt();
        if (m < 0 || (long) m * 4 > b.remaining()) throw new IOException("bad item count " + m + ": " + f);
        c.items = new int[m];
        for (int i = 0; i < m; i++) {
            int o = b.getInt();
            if (o < 0 || o % 3 != 0) throw new IOException("bad item " + o + ": " + f);
            c.items[i] = o / 3;
        }
        if (b.remaining() >= 8) {
            int ni = b.getInt();
            if (ni < 0 || ni % 3 != 0 || (long) ni * 4 > b.remaining()) throw new IOException("bad own index count " + ni + ": " + f);
            Soup s = new Soup();
            s.idx = new int[ni];
            for (int i = 0; i < ni; i++) s.idx[i] = b.getInt();
            int nv = b.getInt();
            if (nv < 0 || (long) nv * 12 > b.remaining()) throw new IOException("bad own vertex count " + nv + ": " + f);
            s.v = new float[3 * nv];
            for (int i = 0; i < s.v.length; i++) s.v[i] = b.getFloat();
            for (int i = 0; i < ni; i++) if (s.idx[i] < 0 || s.idx[i] >= nv) throw new IOException("own index out of range: " + f);
            c.own = s;

        }
        return c;
    }
}
