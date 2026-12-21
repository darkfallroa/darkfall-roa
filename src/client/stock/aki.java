// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.util.SFGUID;

public class aki {
    public final SFObjectSpaceInfoManager$SFObjectSpaceConfigType ejp;
    public final ajw ejq;
    public final akh ejr;
    private int dcd;

    public aki(ajw ajw2, akh akh2, SFObjectSpaceInfoManager$SFObjectSpaceConfigType sFObjectSpaceInfoManager$SFObjectSpaceConfigType) {
        this.ejp = sFObjectSpaceInfoManager$SFObjectSpaceConfigType;
        this.ejq = ajw2;
        this.ejr = akh2;
        this.dcd = 0;
    }

    public final int afn(SFGUID sFGUID) {
        ++this.ejq.dcd;
        ++this.dcd;
        return this.dcd;
    }

    public final int afo(SFGUID sFGUID) {
        --this.dcd;
        --this.ejq.dcd;
        if (this.dcd == 0) {
            this.ejq.ehi.aaa(this);
        }
        return this.dcd;
    }

    public final boolean bgj() {
        return this.ejp == SFObjectSpaceInfoManager$SFObjectSpaceConfigType.IGNORE;
    }

    public final boolean bgk() {
        return this.ejp == SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE;
    }

    public String toString() {
        return "[ConfigType=" + String.valueOf((Object)this.ejp) + ", Subscriber=" + String.valueOf(this.ejr.eja) + ", RefCount=" + this.dcd + ", SharedInfo=" + String.valueOf(this.ejq) + "]";
    }
}

