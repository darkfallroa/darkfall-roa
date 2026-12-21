package dfhost.tools;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;



















public final class AccessGatePatch {
    static final String ENTRY = "spenefett/gamelogic/framework/clientcontrol/SFPlayerAccessLevelType.class";
    static final String TARGET_CLASS = "DfAccessGate";
    static final String[][] METHODS = {
        {"hasCommandGameMasterAccess", "(Lgnw;)Z", "gnw", "(Ljava/lang/Enum;Lgnw;)Z"},
        {"hasCommandActionAccess", "(Llgn;)Z", "action", "(Ljava/lang/Enum;Llgn;)Z"}};

    public static void main(String[] args) throws Exception {
        if (args.length == 2 && args[0].equals("--check")) {
            String s = state(GankPatch.readFile(new File(args[1])));
            System.out.println("AccessGatePatch check " + args[1] + ": " + s);
            System.exit(s.equals("patched") ? 0 : 1);
        }
        if (args.length != 2) {
            System.err.println("usage: AccessGatePatch <test1048.jar> <out dir> | --check <class file>");
            System.exit(2);
        }
        byte[] orig = GankPatch.readFromJar(new File(args[0]), ENTRY);
        byte[] out = patch(orig);
        File f = new File(new File(args[1]), ENTRY);
        f.getParentFile().mkdirs();
        FileOutputStream fo = new FileOutputStream(f);
        try {
            fo.write(out);
        } finally {
            fo.close();
        }
        String s = state(out);
        System.out.println("AccessGatePatch: wrote " + f + " (" + out.length + " bytes, was " + orig.length + "), " + s);
        if (!s.equals("patched")) System.exit(1);
    }


    static String state(byte[] b) {
        int orig = 0, patched = 0;
        StringBuilder why = new StringBuilder();
        for (int i = 0; i < METHODS.length; i++) {
            int[] loc = find(b, METHODS[i][0], METHODS[i][1]);
            if (loc == null) {
                why.append(" no ").append(METHODS[i][0]);
                continue;
            }
            if (callsTarget(b, loc, METHODS[i][2], METHODS[i][3])) patched++;
            else orig++;
        }
        if (why.length() > 0) return "unknown (" + why.toString().trim() + ")";
        if (patched == METHODS.length) return "patched";
        if (orig == METHODS.length) return "original";
        return "unknown (" + patched + " of " + METHODS.length + " patched)";
    }


    static int[] find(byte[] b, String name, String desc) {
        GankPatch.Result base = GankPatch.analyse(b);
        Object[] cp = base.cp;
        int p = base.cpEnd + 6;
        p += 2 + 2 * GankPatch.u2(b, p);
        int fields = GankPatch.u2(b, p);
        p += 2;
        for (int i = 0; i < fields; i++) p = GankPatch.skipMember(b, p);
        int methods = GankPatch.u2(b, p);
        p += 2;
        for (int i = 0; i < methods; i++) {
            String n = (String) cp[GankPatch.u2(b, p + 2)], d = (String) cp[GankPatch.u2(b, p + 4)];
            int ac = GankPatch.u2(b, p + 6);
            int q = p + 8;
            for (int a = 0; a < ac; a++) {
                String an = (String) cp[GankPatch.u2(b, q)];
                int len = (int) GankPatch.u4(b, q + 2);
                if ("Code".equals(an) && name.equals(n) && desc.equals(d)) {
                    return new int[] {q, q + 6 + len, q + 14, (int) GankPatch.u4(b, q + 10), base.cpEnd, base.cpCount};
                }
                q += 6 + len;
            }
            p = q;
        }
        return null;
    }

    static boolean callsTarget(byte[] b, int[] loc, String tName, String tDesc) {
        Object[] cp = GankPatch.analyse(b).cp;
        for (int i = loc[2]; i + 2 < loc[2] + loc[3]; i++) {
            if ((b[i] & 0xff) == 0xB8 && CityRightsPatch.isRef(cp, GankPatch.u2(b, i + 1), 10, TARGET_CLASS, tName, tDesc)) return true;
        }
        return false;
    }

    static byte[] patch(byte[] in) throws IOException {
        String s = state(in);
        if (s.equals("patched")) return in;
        if (!s.equals("original")) throw new IllegalStateException("SFPlayerAccessLevelType is not the expected code: " + s);
        byte[] b = in;
        for (int i = 0; i < METHODS.length; i++) b = replace(b, METHODS[i][0], METHODS[i][1], METHODS[i][2], METHODS[i][3]);
        return b;
    }

    static byte[] replace(byte[] b, String mName, String mDesc, String tName, String tDesc) throws IOException {
        int[] loc = find(b, mName, mDesc);
        int n = loc[5];
        int iClassName = n, iClass = n + 1, iName = n + 2, iDesc = n + 3, iNat = n + 4, iRef = n + 5;
        ByteArrayOutputStream extra = new ByteArrayOutputStream();
        DataOutputStream d = new DataOutputStream(extra);
        d.writeByte(1); d.writeUTF(TARGET_CLASS);
        d.writeByte(7); d.writeShort(iClassName);
        d.writeByte(1); d.writeUTF(tName);
        d.writeByte(1); d.writeUTF(tDesc);
        d.writeByte(12); d.writeShort(iName); d.writeShort(iDesc);
        d.writeByte(10); d.writeShort(iClass); d.writeShort(iNat);
        d.flush();
        byte[] add = extra.toByteArray();
        byte[] code = {0x2A, 0x2B, (byte) 0xB8, (byte) (iRef >> 8), (byte) iRef, (byte) 0xAC};
        ByteArrayOutputStream ca = new ByteArrayOutputStream();
        DataOutputStream c = new DataOutputStream(ca);
        c.writeShort(GankPatch.u2(b, loc[0]));
        c.writeInt(2 + 2 + 4 + code.length + 2 + 2);
        c.writeShort(2);
        c.writeShort(2);
        c.writeInt(code.length);
        c.write(code);
        c.writeShort(0);
        c.writeShort(0);
        c.flush();
        byte[] newAttr = ca.toByteArray();
        ByteArrayOutputStream out = new ByteArrayOutputStream(b.length + add.length + newAttr.length);
        out.write(b, 0, loc[4]);
        out.write(add);
        out.write(b, loc[4], loc[0] - loc[4]);
        out.write(newAttr);
        out.write(b, loc[1], b.length - loc[1]);
        byte[] o = out.toByteArray();
        int newCount = n + 6;
        o[8] = (byte) (newCount >> 8);
        o[9] = (byte) newCount;
        return o;
    }
}
