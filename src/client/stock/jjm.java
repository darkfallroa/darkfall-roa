// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.util.SFGUID;

public class jjm
implements Comparable {
    public SFGUID agnr;
    public int auhf;
    public int auhg;
    public EnumSet fyj;
    public int auhh;
    public int auhi;
    public String auhj;
    public String edl;
    public String edm;
    public int auhk;
    public int afsj;
    public int mjb;
    public int auhl;
    public boolean auhm;
    public long auhn;
    public long cfqt;
    public String cfqu;
    public boolean cfqv;

    public SFGUID kul() {
        return this.agnr;
    }

    public int nyi() {
        return this.auhg;
    }

    public SFClanAccessLevelType ayj() {
        return SFClanAccessLevelType.getValueByOrdinal(this.auhg);
    }

    public EnumSet ayk() {
        return this.fyj;
    }

    public String euy() {
        return this.auhj;
    }

    public String getFirstName() {
        return this.edl;
    }

    public String getLastName() {
        return this.edm;
    }

    public int aqf() {
        return this.auhk;
    }

    public int getRace() {
        return this.mjb;
    }

    public int getGender() {
        return this.auhl;
    }

    public boolean bla() {
        return this.auhm;
    }

    public long nyj() {
        return this.auhn;
    }

    public long vbk() {
        return this.cfqt;
    }

    public String vbl() {
        return this.cfqu;
    }

    public boolean vbm() {
        return this.cfqv;
    }

    public int compareTo(Object object) {
        if (!(object instanceof jjm)) {
            return 1;
        }
        return ((jjm)object).auhg - this.auhg;
    }
}

