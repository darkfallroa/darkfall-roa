// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class keb {
    private static final boolean kmy = true;
    private int aLh = 0;
    private int aLi = 0;
    private int aLj = 0;
    private int Ys = 0;
    private int Yr = 0;
    private int aLk = 0;
    private int aLl = 0;

    public keb() {
        this.setDefaultValues();
    }

    public int bXH() {
        return this.aLh;
    }

    public void GK(int n2) {
        this.aLh = n2;
    }

    public int bXI() {
        return this.aLi;
    }

    public void GL(int n2) {
        this.aLi = n2;
    }

    public int bBF() {
        return this.aLj;
    }

    public void GM(int n2) {
        this.aLj = n2;
    }

    public int aYG() {
        return this.Ys;
    }

    public void GN(int n2) {
        this.Ys = n2;
    }

    public int aYH() {
        return this.Yr;
    }

    public void GO(int n2) {
        this.Yr = n2;
    }

    public int bXJ() {
        return this.aLk;
    }

    public void GP(int n2) {
        this.aLk = n2;
    }

    public int bXK() {
        return this.aLl;
    }

    public void GQ(int n2) {
        this.aLl = n2;
    }

    public keb bXL() {
        keb keb2 = new keb();
        keb2.GK(this.aLh);
        keb2.GL(this.aLi);
        keb2.GM(this.aLj);
        keb2.GN(this.Ys);
        keb2.GO(this.Yr);
        keb2.GP(this.aLk);
        keb2.GQ(this.aLl);
        return keb2;
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (object instanceof keb) {
            keb keb2 = (keb)object;
            if (this.aLh != keb2.bXH()) {
                return false;
            }
            if (this.aLi != keb2.bXI()) {
                return false;
            }
            if (this.aLj != keb2.bBF()) {
                return false;
            }
            if (this.Ys != keb2.aYG()) {
                return false;
            }
            if (this.Yr != keb2.aYH()) {
                return false;
            }
            if (this.aLk != keb2.bXJ()) {
                return false;
            }
            return this.aLl == keb2.bXK();
        }
        assert (false) : object.getClass().getName();
        return false;
    }

    public String bXM() {
        return bwm.jM(this.aLh);
    }

    public String bXN() {
        return bwm.jN(this.aLi);
    }

    public String bXO() {
        return bwm.jO(this.aLj);
    }

    public int GR(int n2) {
        switch (n2) {
            case 1: {
                return this.aLh;
            }
            case 2: {
                return this.aLi;
            }
            case 3: {
                return this.aLj;
            }
            case 4: {
                return this.Ys;
            }
            case 5: {
                return this.Yr;
            }
            case 6: {
                return this.aLk;
            }
            case 7: {
                return this.aLl;
            }
        }
        dkh.c(5, "SFObjectState", "getModeValue() Invalid modetype provided: " + n2);
        return -1;
    }

    public String bXP() {
        return bwm.jP(this.Ys);
    }

    public String bXQ() {
        return bwm.jQ(this.Yr);
    }

    public String bXR() {
        return bwm.jR(this.aLk);
    }

    public String bXS() {
        return bwm.jU(this.aLl);
    }

    public boolean bXT() {
        return bwm.jS(this.aLk);
    }

    public boolean isAlive() {
        return this.aLj == 1;
    }

    public boolean Xa() {
        return this.Yr == 1;
    }

    public boolean bXU() {
        return this.Yr == 2;
    }

    public boolean QI() {
        return this.Xa() || this.bXY();
    }

    public boolean bXV() {
        return this.aLh == 2;
    }

    public boolean bXW() {
        switch (this.aLj) {
            case 3: 
            case 4: 
            case 5: {
                return true;
            }
        }
        return false;
    }

    public boolean Hi() {
        return bwm.jT(this.aLk);
    }

    public boolean bXX() {
        return this.aLh == 5;
    }

    public boolean bXY() {
        return this.Yr == 4;
    }

    public boolean abG() {
        return this.Ys != 1;
    }

    public boolean bXZ() {
        return this.Ys == 4;
    }

    public boolean bYa() {
        return this.Ys == 1;
    }

    public boolean bYb() {
        return this.Yr == 5;
    }

    public boolean bYc() {
        switch (this.aLk) {
            case 1: 
            case 2: 
            case 3: {
                return false;
            }
            case 4: {
                return true;
            }
        }
        dkh.c(5, "SFObjectState", "isSubmergedInWater() Invalid watercontactmode found: '" + this.bXR() + "'");
        return false;
    }

    public boolean bYd() {
        switch (this.aLk) {
            case 1: 
            case 2: {
                return true;
            }
            case 3: 
            case 4: {
                return false;
            }
        }
        dkh.c(5, "SFObjectState", "isTouchingOrOutOfWater() Invalid watercontactmode found: '" + this.bXR() + "'");
        return false;
    }

    public boolean bYe() {
        return this.aLl == 1;
    }

    public void bYf() {
        this.aLh = 3;
        this.aLi = 3;
        this.aLj = 1;
        this.Ys = 1;
        if (!bwm.jT(this.aLk)) {
            this.Yr = 6;
            this.aLk = 1;
        }
        this.aLl = 1;
    }

    public void setDefaultValues() {
        this.nz(true);
    }

    public void nz(boolean bl2) {
        this.aLh = 3;
        this.aLi = 3;
        if (bl2) {
            this.aLj = 1;
        }
        this.Ys = 1;
        this.Yr = 6;
        this.aLk = 1;
        this.aLl = 1;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectState: ");
        stringBuilder.append(" FlyingMode='");
        stringBuilder.append(this.bXM());
        stringBuilder.append("' LeaningMode='");
        stringBuilder.append(this.bXN());
        stringBuilder.append("' LifeMode='");
        stringBuilder.append(this.bXO());
        stringBuilder.append("' MovementMode='");
        stringBuilder.append(this.bXP());
        stringBuilder.append("' PostureMode='");
        stringBuilder.append(this.bXQ());
        stringBuilder.append("' WaterContactMode='");
        stringBuilder.append(this.bXR());
        stringBuilder.append("' WeaponMode='");
        stringBuilder.append(this.bXS());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

