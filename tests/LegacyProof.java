class LegacyProof {
    public static void main(String[] args) throws Exception {
        if (jnv.avca.W!=10 || jnv.avca.H!=10 || ihr.aqhp.W!=16 || ihr.aqhp.H!=16 ||
                ihr.aqhq.W!=32 || ihr.aqhq.H!=32) throw new AssertionError("Native hotbar constants");
        for (boolean rotated : new boolean[]{false,true}) {
            var grid = new sex(rotated,10,10,ihr.aqhp,ihr.aqhq);
            for (int row=0; row<10; row++) for (int col=0; col<10; col++) {
                var pt = grid.arp(col,row);
                int x = rotated ? 16+32*row : 16+32*col;
                int y = rotated ? 32*(9-col) : 16+32*row;
                if (pt.X!=x || pt.Y!=y) throw new AssertionError("Unexpected tile origin");
            }
        }
        System.out.println("Checked 200 native tile origins");
        var loader = LegacyProof.class.getClassLoader();
        for (String name : new String[]{"spenefett.gui.darkfall.SFWindowHotbar","ihr","ihv"}) {
            Class<?> type = Class.forName(name,false,loader);
            type.getDeclaredMethods();
            System.out.println("Linked "+name);
        }
    }
}
