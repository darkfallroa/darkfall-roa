// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ixv
extends esw {
    private SFGUID jlO = null;
    private SFVector3 Position = new SFVector3();

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.bLC();
    }

    public void bLC() {
    }

    public void bLD() {
        this.jlO = this.MessageDelegator.bk(this.GUID);
        aci aci2 = (aci)this.MessageDelegator.eh(8);
        aci2.c(this.jlO);
        aci2.bt("3DAudioSpellStart.xml");
        this.MessageDelegator.a(aci2);
    }
}

