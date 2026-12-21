// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;

public class cnw {
    private static final boolean qgs = true;
    private int pxb = 0;
    private int pxc = 0;
    private int haw = 0;
    private int pxd = 0;
    private int pxe = 0;
    private int pxf = 0;
    private int pxg = 0;

    public cnw() {
        this.setDefaultValues();
    }

    public int gni() {
        return this.pxb;
    }

    public void bfp(int n) {
        this.pxb = n;
    }

    public int gnj() {
        return this.pxc;
    }

    public void bfq(int n) {
        this.pxc = n;
    }

    public int gnk() {
        return this.haw;
    }

    public void bfr(int n) {
        this.haw = n;
    }

    public int gnl() {
        return this.pxd;
    }

    public void bfs(int n) {
        this.pxd = n;
    }

    public int gnm() {
        return this.pxe;
    }

    public void bft(int n) {
        this.pxe = n;
    }

    public int gnn() {
        return this.pxf;
    }

    public void bfu(int n) {
        this.pxf = n;
    }

    public int gno() {
        return this.pxg;
    }

    public void bfv(int n) {
        this.pxg = n;
    }

    public cnw gnp() {
        cnw cnw2 = new cnw();
        cnw2.bfp(this.pxb);
        cnw2.bfq(this.pxc);
        cnw2.bfr(this.haw);
        cnw2.bfs(this.pxd);
        cnw2.bft(this.pxe);
        cnw2.bfu(this.pxf);
        cnw2.bfv(this.pxg);
        return cnw2;
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (object instanceof cnw) {
            cnw cnw2 = (cnw)object;
            if (this.pxb != cnw2.gni()) {
                return false;
            }
            if (this.pxc != cnw2.gnj()) {
                return false;
            }
            if (this.haw != cnw2.gnk()) {
                return false;
            }
            if (this.pxd != cnw2.gnl()) {
                return false;
            }
            if (this.pxe != cnw2.gnm()) {
                return false;
            }
            if (this.pxf != cnw2.gnn()) {
                return false;
            }
            return this.pxg == cnw2.gno();
        }
        assert (false) : object.getClass().getName();
        return false;
    }

    public String gnq() {
        return SFObjectStateConstants.bfy(this.pxb);
    }

    public String gnr() {
        return SFObjectStateConstants.bfz(this.pxc);
    }

    public String gns() {
        return SFObjectStateConstants.bga(this.haw);
    }

    public int bfw(int n) {
        switch (n) {
            case 1: {
                return this.pxb;
            }
            case 2: {
                return this.pxc;
            }
            case 3: {
                return this.haw;
            }
            case 4: {
                return this.pxd;
            }
            case 5: {
                return this.pxe;
            }
            case 6: {
                return this.pxf;
            }
            case 7: {
                return this.pxg;
            }
        }
        nhv.aav(5, "SFObjectState", "getModeValue() Invalid modetype provided: " + n);
        return -1;
    }

    public String gnt() {
        return SFObjectStateConstants.bgb(this.pxd);
    }

    public String gnu() {
        return SFObjectStateConstants.bgc(this.pxe);
    }

    public String gnv() {
        return SFObjectStateConstants.bgd(this.pxf);
    }

    public String gnw() {
        return SFObjectStateConstants.bgg(this.pxg);
    }

    public boolean gnx() {
        return SFObjectStateConstants.bge(this.pxf);
    }

    public boolean fnf() {
        return this.haw == 1;
    }

    public boolean dpb() {
        return this.pxe == 1;
    }

    public boolean gny() {
        return this.pxe == 2;
    }

    public boolean gnz() {
        return this.dpb() || this.goe();
    }

    public boolean goa() {
        return this.pxb == 2;
    }

    public boolean gob() {
        switch (this.haw) {
            case 3: 
            case 4: 
            case 5: {
                return true;
            }
        }
        return false;
    }

    public boolean goc() {
        return SFObjectStateConstants.bgf(this.pxf);
    }

    public boolean god() {
        return this.pxb == 5;
    }

    public boolean goe() {
        return this.pxe == 4;
    }

    public boolean dca() {
        return this.pxd != 1;
    }

    public boolean gof() {
        return this.pxd == 4;
    }

    public boolean gog() {
        return this.pxd == 1;
    }

    public boolean goh() {
        return this.pxe == 5;
    }

    public boolean goi() {
        switch (this.pxf) {
            case 1: 
            case 2: 
            case 3: {
                return false;
            }
            case 4: {
                return true;
            }
        }
        nhv.aav(5, "SFObjectState", "isSubmergedInWater() Invalid watercontactmode found: '" + this.gnv() + "'");
        return false;
    }

    public boolean goj() {
        switch (this.pxf) {
            case 1: 
            case 2: {
                return true;
            }
            case 3: 
            case 4: {
                return false;
            }
        }
        nhv.aav(5, "SFObjectState", "isTouchingOrOutOfWater() Invalid watercontactmode found: '" + this.gnv() + "'");
        return false;
    }

    public boolean gok() {
        return this.pxg == 1;
    }

    public void gol() {
        this.pxb = 3;
        this.pxc = 3;
        this.haw = 1;
        this.pxd = 1;
        if (!SFObjectStateConstants.bgf(this.pxf)) {
            this.pxe = 6;
            this.pxf = 1;
        }
        this.pxg = 1;
    }

    public void setDefaultValues() {
        this.anr(true);
    }

    public void anr(boolean bl) {
        this.pxb = 3;
        this.pxc = 3;
        if (bl) {
            this.haw = 1;
        }
        this.pxd = 1;
        this.pxe = 6;
        this.pxf = 1;
        this.pxg = 1;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectState: ");
        stringBuilder.append(" FlyingMode='");
        stringBuilder.append(this.gnq());
        stringBuilder.append("' LeaningMode='");
        stringBuilder.append(this.gnr());
        stringBuilder.append("' LifeMode='");
        stringBuilder.append(this.gns());
        stringBuilder.append("' MovementMode='");
        stringBuilder.append(this.gnt());
        stringBuilder.append("' PostureMode='");
        stringBuilder.append(this.gnu());
        stringBuilder.append("' WaterContactMode='");
        stringBuilder.append(this.gnv());
        stringBuilder.append("' WeaponMode='");
        stringBuilder.append(this.gnw());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

