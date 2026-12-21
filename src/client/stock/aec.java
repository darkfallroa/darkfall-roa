// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class aec
extends cgf {
    private SFGUID ava = null;
    private SFVector3 Position = new SFVector3();

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.ahs();
    }

    public void ahs() {
    }

    public void aht() {
        this.ava = this.MessageDelegator.azx(this.GUID);
        mpt mpt2 = (mpt)this.MessageDelegator.aag(8);
        mpt2.ahm(this.ava);
        mpt2.bmk("3DAudioSpellStart.xml");
        this.MessageDelegator.aaa(mpt2);
    }
}

