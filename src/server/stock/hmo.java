// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.util.SFGUID;

public class hmo {
    public final SFObjectSpaceInfoManager$SFObjectSpaceConfigType ipr;
    public final kjs ips;
    public final cyl gYp;
    private int ipt;

    hmo(kjs kjs2, cyl cyl2, SFObjectSpaceInfoManager$SFObjectSpaceConfigType sFObjectSpaceInfoManager$SFObjectSpaceConfigType) {
        this.ipr = sFObjectSpaceInfoManager$SFObjectSpaceConfigType;
        this.ips = kjs2;
        this.gYp = cyl2;
        this.ipt = 0;
    }

    public final int je(SFGUID sFGUID) {
        ++this.ips.ipt;
        ++this.ipt;
        return this.ipt;
    }

    public final int jf(SFGUID sFGUID) {
        --this.ipt;
        --this.ips.ipt;
        if (this.ipt == 0) {
            this.ips.qZ.a(this);
        }
        return this.ipt;
    }

    public final boolean isIgnore() {
        return this.ipr == SFObjectSpaceInfoManager$SFObjectSpaceConfigType.IGNORE;
    }

    public final boolean bsz() {
        return this.ipr == SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE;
    }

    public String toString() {
        return "[ConfigType=" + (Object)((Object)this.ipr) + ", Subscriber=" + this.gYp.GUID + ", RefCount=" + this.ipt + ", SharedInfo=" + this.ips + "]";
    }
}

