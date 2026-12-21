// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dwt
extends cgf {
    private List aabb = ner.rzj();
    private String aabc = "";
    private String aabd = "";
    private String aabe = "";
    private String aabf = "";
    private float aabg = 10.0f;
    private float aabh = 10.0f;
    private boolean aabi = false;
    private boolean aabj = false;
    private boolean aabk = false;
    private SFGUID aabl = null;
    private boolean aabm = false;
    private List aabn = ner.rzj();
    private boolean aabo = false;

    public dwt() {
        this.ObjectType = 141;
        this.ObjectDescriptionFilename = "Untitled Road";
    }

    @Override
    public void initialize() {
        super.initialize();
        for (SFVector3 sFVector3 : this.aabn) {
            this.aac(sFVector3, -1);
        }
        this.aabn.clear();
        this.jyo();
    }

    public void aac(SFVector3 sFVector3, int n) {
        dws dws2 = new dws(this);
        dws2.setGUID(this.MessageDelegator.kbu());
        dws2.setPosition(sFVector3);
        if (n != -1) {
            this.aabb.add(n, dws2);
        } else {
            this.aabb.add(dws2);
        }
        this.MessageDelegator.aaa(dws2);
    }

    public void cfn(int n) {
        this.MessageDelegator.aoi(((dws)this.aabb.get(n)).getGUID());
        this.aabb.remove(n);
    }

    public void jyo() {
        if (this.aabb.size() < 2) {
            return;
        }
        mjg mjg2 = (mjg)this.MessageDelegator.aae(1043);
        mjg2.blbs = this.jyt();
        mjg2.afs = this.GUID;
        mjg2.aabm = this.aabm;
        if (this.aabl == null) {
            if (this.aabo) {
                return;
            }
            mjg2.ajnu = true;
            mjg2.eer = this.GUID;
            mjg2.blbq = 1;
            this.aabo = true;
        } else {
            mjg2.eer = this.aabl;
            mjg2.ajnu = false;
            mjg2.blbq = 2;
        }
        mjg2.blbr = new SFVector3[this.jzc().size()];
        int n = 0;
        for (dws dws2 : this.jzc()) {
            if (n == 0) {
                mjg2.Position = dws2.getPosition().createCopy();
            }
            mjg2.blbr[n] = dws2.getPosition().createCopy();
            mjg2.blbr[n].subtract(mjg2.Position);
            mjg2.blbr[n].add(new SFVector3(0.0f, 1.0f, 0.0f));
            ++n;
        }
        this.MessageDelegator.aaa(mjg2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.agn != -1) {
            this.aabl = sFResponseBase.gau();
            this.aabo = false;
        }
    }

    public String jyp() {
        return this.aabc;
    }

    public void ask(String string) {
        this.aabc = string;
    }

    public String jyq() {
        return this.aabd;
    }

    public void asl(String string) {
        this.aabd = string;
    }

    public String jyr() {
        return this.aabe;
    }

    public void asm(String string) {
        this.aabe = string;
    }

    public String jys() {
        return this.aabf;
    }

    public void asn(String string) {
        this.aabf = string;
    }

    public float jyt() {
        return this.aabg;
    }

    public void are(float f) {
        this.aabg = f;
    }

    public float jyu() {
        return this.aabh;
    }

    public void arf(float f) {
        this.aabh = f;
    }

    public boolean jyv() {
        return this.aabi;
    }

    public void aue(boolean bl) {
        this.aabi = bl;
    }

    public boolean jyw() {
        return this.aabj;
    }

    public void auf(boolean bl) {
        this.aabj = bl;
    }

    public boolean jyx() {
        return this.aabk;
    }

    public void aug(boolean bl) {
        this.aabk = bl;
    }

    public String jyy() {
        return this.ObjectDescriptionFilename;
    }

    public void aso(String string) {
        this.ObjectDescriptionFilename = string;
    }

    public boolean jyz() {
        return this.aabm;
    }

    public void auh(boolean bl) {
        this.aabm = bl;
    }

    public List jza() {
        return this.aabn;
    }

    public SFGUID jzb() {
        return this.aabl;
    }

    public List jzc() {
        return this.aabb;
    }
}

