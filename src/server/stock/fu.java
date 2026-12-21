// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.util.SFGUID;

public class fu
extends jnc
implements hbm {
    private int bu = -1;
    private SFGUID kb = null;
    private SFGUID kc = null;
    private SFGUID[] kd = null;
    private int[] ke = null;
    private String kf = null;
    private int kg = SFClanAccessLevelType.NoMember.ordinal();

    fu() {
        super(13904);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID eg() {
        return this.kc;
    }

    public void q(SFGUID sFGUID) {
        this.kc = sFGUID;
    }

    public SFGUID[] eh() {
        return this.kd;
    }

    public void b(SFGUID[] sFGUIDArray) {
        this.kd = sFGUIDArray;
    }

    public String ei() {
        return this.kf;
    }

    public void C(String string) {
        this.kf = string;
    }

    public int ej() {
        return this.kg;
    }

    public void Z(int n2) {
        this.kg = n2;
    }

    public int[] ek() {
        return this.ke;
    }

    public void a(int[] nArray) {
        this.ke = nArray;
    }

    public SFGUID el() {
        return this.kb;
    }

    public void r(SFGUID sFGUID) {
        this.kb = sFGUID;
    }
}

