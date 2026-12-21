// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class aem
extends fhc
implements hbm {
    private String kV = null;
    private String kW = null;
    private String K = null;
    private SFGUID L = null;
    private int ani = SFClanAccessLevelType.NoMember.ordinal();
    private String anj = null;
    private String ank = null;
    private int kS = 0;
    private int kX = 0;
    private int anl = 0;
    private int kY = 0;
    private SFGUID UY = null;
    private int anm = 0;
    private boolean ann = false;
    private int ano = -1;
    private SFGUID gQ = null;
    private int anp = SFPlayerAccessLevelType.PLAYER.ordinal();
    private boolean anq = false;
    private SFVector3 Position = null;
    private boolean cJz = false;
    private int bu = -1;

    public final boolean ur() {
        return this.anq;
    }

    public final void aL(boolean bl2) {
        this.anq = bl2;
    }

    aem() {
        super(12812);
    }

    public String us() {
        return this.kV;
    }

    public void bK(String string) {
        this.kV = string;
    }

    public String ut() {
        return this.kW;
    }

    public void bL(String string) {
        this.kW = string;
    }

    public String oP() {
        return this.K;
    }

    public void bM(String string) {
        this.K = string;
    }

    public String uu() {
        return this.anj;
    }

    public void bN(String string) {
        this.anj = string;
    }

    public String uv() {
        return this.ank;
    }

    public void bO(String string) {
        this.ank = string;
    }

    public int getAlignment() {
        return this.kS;
    }

    public void setAlignment(int n2) {
        this.kS = n2;
    }

    public int uw() {
        return this.kX;
    }

    public void dp(int n2) {
        this.kX = n2;
    }

    public int ux() {
        return this.anl;
    }

    public void dq(int n2) {
        this.anl = n2;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    public int uy() {
        return this.kY;
    }

    public void dr(int n2) {
        this.kY = n2;
    }

    public SFGUID nu() {
        return this.L;
    }

    public void ai(SFGUID sFGUID) {
        this.L = sFGUID;
    }

    public SFGUID uz() {
        return this.UY;
    }

    public void aZ(SFGUID sFGUID) {
        this.UY = sFGUID;
    }

    public int uA() {
        return this.anm;
    }

    public void ds(int n2) {
        this.anm = n2;
    }

    public int uB() {
        return this.ani;
    }

    public void dt(int n2) {
        this.ani = n2;
    }

    public boolean uC() {
        return this.ann;
    }

    public void aM(boolean bl2) {
        this.ann = bl2;
    }

    public int uD() {
        return this.ano;
    }

    public void du(int n2) {
        this.ano = n2;
    }

    public SFGUID cD() {
        return this.gQ;
    }

    public void m(SFGUID sFGUID) {
        this.gQ = sFGUID;
    }

    public int uE() {
        return this.anp;
    }

    public void dv(int n2) {
        this.anp = n2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public boolean IM() {
        return this.cJz;
    }

    public void pX(boolean bl2) {
        this.cJz = bl2;
    }
}

