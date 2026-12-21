// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfo$ConfigTypes;
import spenefett.util.SFGUID;

public class SFObjectSpaceInfo {
    public final SFGUID dpj;
    public final SFObjectSpaceInfo$ConfigTypes dpk;
    public final boolean dpl;
    public final boolean dpm;

    public SFObjectSpaceInfo(SFGUID sFGUID, SFObjectSpaceInfo$ConfigTypes configTypes, boolean bl) {
        this(sFGUID, configTypes, bl, false);
    }

    public SFObjectSpaceInfo(SFGUID sFGUID, SFObjectSpaceInfo$ConfigTypes configTypes, boolean bl, boolean bl2) {
        assert (sFGUID != null);
        assert (configTypes != null);
        this.dpj = sFGUID;
        this.dpk = configTypes;
        this.dpl = bl;
        this.dpm = bl2;
    }

    public final boolean auq() {
        return this.dpk == SFObjectSpaceInfo$ConfigTypes.IGNORE;
    }

    public final boolean aur() {
        return this.dpk == SFObjectSpaceInfo$ConfigTypes.SUBSCRIBE;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectSpaceInfo: GUID=");
        stringBuilder.append(this.dpj);
        stringBuilder.append(" ConfigType=");
        stringBuilder.append((Object)this.dpk);
        stringBuilder.append(" PlayerOS=");
        stringBuilder.append(this.dpl);
        return stringBuilder.toString();
    }
}

