package dfhost.net;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;




















public final class Mangler {


    public interface Cipher {
        void process(byte[] b, int off, int len);

        String name();
    }

    private Mangler() {
    }


    public static final class Send {
        private QuickLZ.Compressor qlz;
        private Cipher cipher;


        public synchronized void install(QuickLZ.Compressor compressor, Cipher c) {
            this.qlz = compressor;
            this.cipher = c;
        }

        public synchronized boolean isActive() {
            return qlz != null || cipher != null;
        }


        public synchronized byte[] mangle(byte[] batch) {
            byte[] out = batch;
            if (qlz != null) {
                out = qlz.compress(batch, 0, batch.length);
            } else {
                out = Arrays.copyOf(batch, batch.length);
            }
            if (cipher != null) {
                cipher.process(out, 0, out.length);
            }
            return out;
        }
    }


    public static final class Recv {
        private QuickLZ.Decompressor qlz;
        private Cipher cipher;
        private byte[] pending = new byte[0];
        private int pendingLen;

        public synchronized void install(QuickLZ.Decompressor decompressor, Cipher c) {
            this.qlz = decompressor;
            this.cipher = c;
        }

        public synchronized boolean isActive() {
            return qlz != null || cipher != null;
        }


        public synchronized int pendingCompressedBytes() {
            return pendingLen;
        }





        public synchronized byte[] mangle(byte[] chunk, int off, int len) throws QuickLZ.CorruptDataException {
            byte[] data = Arrays.copyOfRange(chunk, off, off + len);
            if (cipher != null) {
                cipher.process(data, 0, data.length);
            }
            if (qlz == null) {
                return data;
            }
            append(data);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            int pos = 0;
            while (pendingLen - pos >= 9) {
                long dsize = QuickLZ.sizeDecompressed(pending, pos);
                if (dsize == 0) {
                    throw new QuickLZ.CorruptDataException("block announces 0 decompressed bytes");
                }
                long csize = QuickLZ.sizeCompressed(pending, pos);
                if (csize == 0) {
                    throw new QuickLZ.CorruptDataException("block announces 0 compressed bytes");
                }
                if (csize > QuickLZ.MAX_BLOCK + 409L || dsize > QuickLZ.MAX_BLOCK) {
                    throw new QuickLZ.CorruptDataException("block header announces " + csize + "/" + dsize + " bytes");
                }
                if (pendingLen - pos < csize) {
                    break;
                }
                byte[] plain = qlz.decompress(pending, pos, (int) csize);
                out.write(plain, 0, plain.length);
                pos += (int) csize;
            }
            if (pos > 0) {
                System.arraycopy(pending, pos, pending, 0, pendingLen - pos);
                pendingLen -= pos;
            }
            return out.toByteArray();
        }

        private void append(byte[] data) {
            if (pendingLen + data.length > pending.length) {
                pending = Arrays.copyOf(pending, Math.max(pending.length * 2, pendingLen + data.length));
            }
            System.arraycopy(data, 0, pending, pendingLen, data.length);
            pendingLen += data.length;
        }
    }

    public static void main(String[] args) throws Exception {
        SelfTest.main(new String[] {"mangler"});
    }
}
