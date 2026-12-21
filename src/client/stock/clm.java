// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class clm
extends cgf
implements cgj {
    private String Name;
    private SFVector3 Position;
    private float Radius;
    private clq pzy;
    private cln pzz;

    public clm(String string, SFVector3 sFVector3, float f, clq clq2) {
        this.Name = string;
        this.Position = sFVector3;
        this.Radius = f;
        this.pzy = clq2;
        this.pzz = new cln(this);
    }

    @Override
    public void initialize() {
        this.pzz.setGUID(this.pzy.getMessageDelegator().kbu());
        this.pzy.getMessageDelegator().aaa(this.pzz);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.pzz.doTick(sFGameTime);
    }

    public String getName() {
        return this.Name;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public float getRadius() {
        return this.Radius;
    }
}

