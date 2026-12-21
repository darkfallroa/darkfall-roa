package dfhost.frontend;





public final class Guid {
    private Guid() {
    }


    public static final int CLIENT_MIN = 1024, CLIENT_MAX = 65500;

    public static final int NATIVE_OS = 1800;

    public static long make(int node, int os, int obj) {
        return ((long) (node & 0xffff) << 48) | ((long) (os & 0xfffffff) << 20) | (obj & 0xfffffL);
    }

    public static int node(long g) {
        return (int) ((g >>> 48) & 0xffff);
    }

    public static int os(long g) {
        return (int) ((g >>> 20) & 0xfffffff);
    }

    public static int obj(long g) {
        return (int) (g & 0xfffff);
    }

    public static boolean isClientNode(int n) {
        return n >= CLIENT_MIN && n <= CLIENT_MAX;
    }


    public static boolean isPseudoNode(int n) {
        return n >= 65529 && n <= 65534;
    }


    public static int homeNode(int characterId) {
        if (characterId < 50000 || characterId >= 0x100000) {
            return -1;
        }
        return 300 + (characterId - 50000) / 10000;
    }


    public static int osOffset(int node) {
        return node >= 300 && node <= 399 ? 15000 + (node - 300) * 100 : 0;
    }


    public static long parse(String s) {
        String[] p = s.replace("(", "").replace(")", "").split(",");
        if (p.length != 3) {
            throw new IllegalArgumentException("GUID must be node,os,obj: " + s);
        }
        return make(Integer.parseInt(p[0].trim()), Integer.parseInt(p[1].trim()), Integer.parseInt(p[2].trim()));
    }

    public static String str(long g) {
        if (g == 0) {
            return "(0)";
        }
        if (g == -1L) {
            return "(RESERVED)";
        }
        return "(" + node(g) + "," + os(g) + "," + obj(g) + ")";
    }
}
