package dfhost.net;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;




























public final class Handshake {


    public enum Order {

        OBSERVED,

        SWAPPED
    }


    public static final class SessionKeys {

        public final byte[] clientRecvKey;

        public final byte[] clientSendKey;

        public SessionKeys(byte[] clientRecvKey, byte[] clientSendKey) {
            this.clientRecvKey = clientRecvKey;
            this.clientSendKey = clientSendKey;
        }
    }

    private Handshake() {
    }

    static MessageDigest sha1() {
        try {
            return MessageDigest.getInstance("SHA-1");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    public static byte[] sha1(byte[] data) {
        return sha1().digest(data);
    }


    public static String hexUpper(byte[] b) {
        StringBuilder sb = new StringBuilder(b.length * 2);
        for (byte x : b) {
            int v = x & 0xff;
            sb.append(Character.toUpperCase(Character.forDigit(v >> 4, 16)));
            sb.append(Character.toUpperCase(Character.forDigit(v & 15, 16)));
        }
        return sb.toString();
    }


    public static String secretFromPassword(String password) {
        return hexUpper(sha1(TransportPackets.bytes(password)));
    }

    public static byte[] authDigest(byte[] nonce, String secret, String name, Order order) {
        String a = order == Order.OBSERVED ? secret : name;
        String b = order == Order.OBSERVED ? name : secret;
        MessageDigest md = sha1();
        md.update(nonce, 0, 16);
        md.update(TransportPackets.bytes(a));
        md.update(nonce, 0, 16);
        md.update(TransportPackets.bytes(b));



        md.update(nonce, 0, 16);
        return md.digest();
    }

    public static SessionKeys deriveKeys(byte[] response60or16, String name, String secret, byte[] nonce, byte[] digest,
            Order order) {
        String first = order == Order.OBSERVED ? name : secret;
        String second = order == Order.OBSERVED ? secret : name;
        byte[] recv = key(response60or16, first, nonce, second, digest);
        byte[] send = key(response60or16, second, nonce, first, digest);
        return new SessionKeys(recv, send);
    }

    private static byte[] key(byte[] r, String s1, byte[] nonce, String s2, byte[] digest) {
        MessageDigest md = sha1();
        md.update(r, 0, 16);
        md.update(TransportPackets.bytes(s1));
        md.update(nonce, 0, 16);
        md.update(TransportPackets.bytes(s2));
        md.update(digest, 0, 20);
        return md.digest();
    }


    public static Mangler.Cipher newCipher(boolean rabbit, byte[] key20) {
        return rabbit ? Rabbit.sfmiddleware(key20) : new RC4(key20);
    }

    public static void main(String[] args) throws Exception {
        SelfTest.main(new String[] {"handshake"});
    }
}
