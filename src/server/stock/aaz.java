// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class aaz {
    private int gP = 0;
    private SFGUID HV;
    private String rH;
    private SFGUID my;
    private SFGUID acH;
    private SFGUID acI;
    private SFGUID acJ;
    private int ResourceType;
    private SFVector3 Position;
    private jei Rotation;
    private boolean acK;
    private SFPlayerAccessLevelType acL;

    public aaz() {
    }

    public aaz(jis jis2, SFGUID sFGUID) {
        this.acI = jis2.getGUID().getOSGUID();
        this.acL = jis2.bRw();
        this.HV = sFGUID;
        this.acJ = new SFGUID(this.HV.getNodeID(), this.acI.getObjectSpaceGUID(), 0);
        this.my = jis2.getGUID();
        this.acH = jis2.rz();
        this.ResourceType = jis2.bQU();
        this.Position = jis2.bQT();
        this.Rotation = new jei();
        this.rH = jis2.kQ();
    }

    public SFGUID kP() {
        return this.HV;
    }

    public void V(SFGUID sFGUID) {
        this.HV = sFGUID;
    }

    public String rx() {
        return this.rH;
    }

    public void br(String string) {
        this.rH = string;
    }

    public SFGUID ry() {
        return this.my;
    }

    public void aD(SFGUID sFGUID) {
        this.my = sFGUID;
    }

    public SFGUID rz() {
        return this.acH;
    }

    public void aE(SFGUID sFGUID) {
        this.acH = sFGUID;
    }

    public SFGUID rA() {
        return this.acI;
    }

    public void aF(SFGUID sFGUID) {
        this.acI = sFGUID;
    }

    public SFGUID rB() {
        return this.acJ;
    }

    public void aG(SFGUID sFGUID) {
        this.acJ = sFGUID;
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public boolean rC() {
        return this.acK;
    }

    public void ax(boolean bl2) {
        this.acK = bl2;
    }

    public SFPlayerAccessLevelType rD() {
        return this.acL;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFClientObject: CharacterName=");
        stringBuilder.append(this.rH);
        stringBuilder.append(" AccessLevel=");
        stringBuilder.append((Object)this.acL);
        stringBuilder.append(" AccountID=");
        stringBuilder.append(this.gP);
        stringBuilder.append(" PersistentSessionObjectGUID=");
        stringBuilder.append(this.my);
        stringBuilder.append(" SessionObjectGUID=");
        stringBuilder.append(this.acH);
        stringBuilder.append("\n  ServerOSGUID=");
        stringBuilder.append(this.acI);
        stringBuilder.append(" ClientOSGUID=");
        stringBuilder.append(this.acJ);
        stringBuilder.append(" ResourceType=");
        stringBuilder.append(this.ResourceType);
        stringBuilder.append("\n Position=");
        stringBuilder.append(this.Position);
        stringBuilder.append(" Rotation=");
        stringBuilder.append(this.Rotation);
        return stringBuilder.toString();
    }

    public int cB() {
        return this.gP;
    }

    public void L(int n2) {
        this.gP = n2;
    }

    public void a(SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        this.acL = sFPlayerAccessLevelType;
    }
}

