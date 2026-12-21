// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfo$ConfigTypes;
import spenefett.util.SFGUID;

public class vy {
    public final SFGUID UG;
    public final SFObjectSpaceInfo$ConfigTypes UH;
    public final boolean UI;
    public final boolean UJ;

    public vy(SFGUID sFGUID, SFObjectSpaceInfo$ConfigTypes configTypes, boolean bl2) {
        this(sFGUID, configTypes, bl2, false);
    }

    public vy(SFGUID sFGUID, SFObjectSpaceInfo$ConfigTypes configTypes, boolean bl2, boolean bl3) {
        assert (sFGUID != null);
        assert (configTypes != null);
        this.UG = sFGUID;
        this.UH = configTypes;
        this.UI = bl2;
        this.UJ = bl3;
    }

    public final boolean isIgnore() {
        return this.UH == SFObjectSpaceInfo$ConfigTypes.IGNORE;
    }

    public final boolean oE() {
        return this.UH == SFObjectSpaceInfo$ConfigTypes.SUBSCRIBE;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectSpaceInfo: GUID=");
        stringBuilder.append(this.UG);
        stringBuilder.append(" ConfigType=");
        stringBuilder.append((Object)this.UH);
        stringBuilder.append(" PlayerOS=");
        stringBuilder.append(this.UI);
        return stringBuilder.toString();
    }
}

