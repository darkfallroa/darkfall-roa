// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;

public class cnz
extends col {
    private int hdp = 0;
    private int hdt = 0;

    public int cfp() {
        return this.hdp;
    }

    public void anu(int n) {
        this.hdp = n;
    }

    public int cfr() {
        return this.hdt;
    }

    public void any(int n) {
        this.hdt = n;
    }

    public boolean equals(Object object) {
        if (object instanceof cnz) {
            cnz cnz2 = (cnz)object;
            if (this.qjv != cnz2.gpy()) {
                return false;
            }
            if (this.hdp != cnz2.cfp()) {
                return false;
            }
            return this.hdt == cnz2.cfr();
        }
        return false;
    }

    @Override
    public boolean aaa(cnx cnx2) {
        assert (this.hdp > 0);
        assert (this.hdt > 0);
        cnw cnw2 = cnx2.goy();
        switch (this.hdp) {
            case 1: {
                if (this.qjv) {
                    return this.hdt != cnw2.gni();
                }
                return this.hdt == cnw2.gni();
            }
            case 2: {
                if (this.qjv) {
                    return this.hdt != cnw2.gnj();
                }
                return this.hdt == cnw2.gnj();
            }
            case 3: {
                if (this.qjv) {
                    return this.hdt != cnw2.gnk();
                }
                return this.hdt == cnw2.gnk();
            }
            case 4: {
                if (this.qjv) {
                    return this.hdt != cnw2.gnl();
                }
                return this.hdt == cnw2.gnl();
            }
            case 5: {
                if (this.qjv) {
                    return this.hdt != cnw2.gnm();
                }
                return this.hdt == cnw2.gnm();
            }
            case 6: {
                if (this.qjv) {
                    return this.hdt != cnw2.gnn();
                }
                return this.hdt == cnw2.gnn();
            }
            case 7: {
                if (this.qjv) {
                    return this.hdt != cnw2.gno();
                }
                return this.hdt == cnw2.gno();
            }
        }
        return false;
    }

    @Override
    public String toString() {
        assert (this.hdp > 0);
        assert (this.hdt > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectStateRequirement: ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" Mode='");
        stringBuilder.append(SFObjectStateConstants.bfx(this.hdp));
        stringBuilder.append("' ModeValue='");
        stringBuilder.append(SFObjectStateConstants.add(this.hdp, this.hdt));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected void aaa(col col2) {
        super.aaa(col2);
        cnz cnz2 = (cnz)col2;
        cnz2.anu(this.hdp);
        cnz2.any(this.hdt);
    }
}

