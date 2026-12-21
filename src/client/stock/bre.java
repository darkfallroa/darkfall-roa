// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import spenefett.util.SFGUID;

public class bre {
    public static final String mju = bre.class.getSimpleName();
    private final int mjv;
    private brb mjw = null;
    private String amo;
    private int goi = 0;
    private final Map mjx = ner.rzk();

    public bre(int n) {
        this.mjv = n;
        this.amo = n == 1 ? "Sidelines" : "Empty Team";
    }

    public boolean isActive() {
        if (this.evu()) {
            return false;
        }
        for (brb brb2 : this.mjx.values()) {
            if (!brb2.chd()) continue;
            return true;
        }
        return false;
    }

    public boolean aag(brb brb2) {
        boolean bl = false;
        if (this.mjx.containsKey(brb2.eut())) {
            nhv.acz(mju, String.format("addMember(): Member with pso guid %s already existed! ", brb2.eut()));
        }
        this.mjx.put(brb2.eut(), brb2);
        brb2.alt(this.mjv);
        if (!this.evv()) {
            this.evs();
            bl = true;
        }
        String string = this.amo;
        this.amo = this.evr();
        if (!string.equals(this.amo)) {
            bl = true;
        }
        return bl;
    }

    private String evr() {
        if (this.mjv == 1) {
            return "Sidelines";
        }
        int n = this.mjx.size();
        switch (n) {
            case 0: {
                return "Empty Team";
            }
            case 1: {
                return this.mjw != null ? this.mjw.euy() : "Team";
            }
        }
        return this.mjw != null ? String.format("Team %s", this.mjw.getFirstName()) : "Team";
    }

    public boolean aah(brb brb2) {
        boolean bl = false;
        if (this.mjx.remove(brb2.eut()) == null) {
            nhv.acz(mju, String.format("removeMember(): Member with id %s not found! ", brb2.eut()));
        }
        brb2.alt(-1);
        if (this.mjw == brb2) {
            this.evs();
            bl = true;
        }
        String string = this.amo;
        this.amo = this.evr();
        if (!string.equals(this.amo)) {
            bl = true;
        }
        return bl;
    }

    private void evs() {
        this.mjw = this.mjx.isEmpty() ? null : (brb)this.mjx.values().iterator().next();
    }

    public Collection dhn() {
        return this.mjx.values();
    }

    public boolean aop(SFGUID sFGUID) {
        return this.mjx.containsKey(sFGUID);
    }

    public brb aoq(SFGUID sFGUID) {
        return (brb)this.mjx.get(sFGUID);
    }

    public boolean isEmpty() {
        return this.mjx.isEmpty();
    }

    public Set evt() {
        return this.mjx.keySet();
    }

    public boolean evu() {
        return bqx.axg(this.mjv);
    }

    public brb aor(SFGUID sFGUID) {
        return (brb)this.mjx.get(sFGUID);
    }

    public boolean cqx() {
        for (brb brb2 : this.mjx.values()) {
            if (brb2.cqx()) continue;
            return false;
        }
        return true;
    }

    public int cav() {
        return this.mjv;
    }

    public int cax() {
        if (this.mjw == null) {
            return -1;
        }
        return this.mjw.cau();
    }

    public String getName() {
        return this.amo;
    }

    public void setName(String string) {
        this.amo = string;
    }

    public int getScore() {
        return this.goi;
    }

    public void alx(int n) {
        this.goi = n;
    }

    private boolean evv() {
        return this.mjw != null;
    }

    public void evw() {
        ++this.goi;
    }
}

