// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class cya
extends hbe {
    private final SFVector3 egB;

    protected cya() {
        this.egB = null;
    }

    public cya(SFVector3 sFVector3) {
        this.egB = sFVector3;
    }

    @Override
    public String h() {
        o o2 = hip.cd(this.egB);
        String string = null;
        if (o2.getX() < 0) {
            string = "W";
            o2.a(-o2.getX());
        } else {
            string = o2.getX() > 0 ? "E" : "";
        }
        int n2 = o2.getX() / 60;
        int n3 = o2.getX() % 60;
        String string2 = null;
        if (o2.getY() < 0) {
            string2 = "N";
            o2.b(-o2.getY());
        } else {
            string2 = o2.getY() > 0 ? "S" : "";
        }
        int n4 = o2.getY() / 60;
        int n5 = o2.getY() % 60;
        hbe hbe2 = eab.eXo.a(new vv(n2), new vv(n3), new lns(string), new vv(n4), new vv(n5), new lns(string2));
        return hbe2.h();
    }

    public boolean a(cya cya2) {
        return this.egB.equals(cya2.egB);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof cya) {
            return this.a((cya)object);
        }
        return super.equals(object);
    }

    public final int b(cya cya2) {
        int n2 = (int)(this.egB.x - cya2.egB.x);
        if (n2 != 0) {
            return n2;
        }
        n2 = (int)(this.egB.z - cya2.egB.z);
        if (n2 != 0) {
            return n2;
        }
        n2 = (int)(this.egB.y - cya2.egB.y);
        return n2;
    }

    @Override
    protected int b(hbe hbe2) {
        if (hbe2 instanceof cya) {
            return this.b((cya)hbe2);
        }
        return this.h().compareTo(hbe2.h());
    }
}

