// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ahb {
    private int aol = 0;
    private SFGUID del;
    private String aai;
    private SFGUID dgh;
    private SFGUID dgi;
    private SFGUID dgj;
    private SFGUID dgk;
    private int ResourceType;
    private SFVector3 Position;
    private nir Rotation;
    private boolean dgl;
    private SFPlayerAccessLevelType dep;

    public ahb() {
    }

    public ahb(aiq aiq2, SFGUID sFGUID) {
        this.dgj = aiq2.getGUID().getOSGUID();
        this.dep = aiq2.azx();
        this.del = sFGUID;
        this.dgk = new SFGUID(this.del.getNodeID(), this.dgj.getObjectSpaceGUID(), 0);
        this.dgh = aiq2.getGUID();
        this.dgi = aiq2.ask();
        this.ResourceType = aiq2.axs();
        this.Position = aiq2.axr();
        this.Rotation = new nir();
        this.aai = aiq2.awb();
    }

    public SFGUID asi() {
        return this.del;
    }

    public void acs(SFGUID sFGUID) {
        this.del = sFGUID;
    }

    public String asj() {
        return this.aai;
    }

    public void acp(String string) {
        this.aai = string;
    }

    public SFGUID ari() {
        return this.dgh;
    }

    public void act(SFGUID sFGUID) {
        this.dgh = sFGUID;
    }

    public SFGUID ask() {
        return this.dgi;
    }

    public void acu(SFGUID sFGUID) {
        this.dgi = sFGUID;
    }

    public SFGUID asl() {
        return this.dgj;
    }

    public void acv(SFGUID sFGUID) {
        this.dgj = sFGUID;
    }

    public SFGUID asm() {
        return this.dgk;
    }

    public void acw(SFGUID sFGUID) {
        this.dgk = sFGUID;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public boolean asn() {
        return this.dgl;
    }

    public void acu(boolean bl) {
        this.dgl = bl;
    }

    public SFPlayerAccessLevelType asc() {
        return this.dep;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFClientObject: CharacterName=");
        stringBuilder.append(this.aai);
        stringBuilder.append(" AccessLevel=");
        stringBuilder.append((Object)this.dep);
        stringBuilder.append(" AccountID=");
        stringBuilder.append(this.aol);
        stringBuilder.append(" PersistentSessionObjectGUID=");
        stringBuilder.append(this.dgh);
        stringBuilder.append(" SessionObjectGUID=");
        stringBuilder.append(this.dgi);
        stringBuilder.append("\n  ServerOSGUID=");
        stringBuilder.append(this.dgj);
        stringBuilder.append(" ClientOSGUID=");
        stringBuilder.append(this.dgk);
        stringBuilder.append(" ResourceType=");
        stringBuilder.append(this.ResourceType);
        stringBuilder.append("\n Position=");
        stringBuilder.append(this.Position);
        stringBuilder.append(" Rotation=");
        stringBuilder.append(this.Rotation);
        return stringBuilder.toString();
    }

    public int aei() {
        return this.aol;
    }

    public void abk(int n) {
        this.aol = n;
    }

    public void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        this.dep = sFPlayerAccessLevelType;
    }
}

