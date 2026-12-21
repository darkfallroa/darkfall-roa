// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.worldbuilder.managers.SFWorldbuilderActionManager;

public class pyv
implements nvi {
    final /* synthetic */ SFWorldbuilderActionManager cbzk;

    public pyv(SFWorldbuilderActionManager sFWorldbuilderActionManager) {
        this.cbzk = sFWorldbuilderActionManager;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        if (!(object instanceof hgc)) {
            nhv.aav(5, this.getClass().getName(), "handleResponse() : data received is not SFWorldbuilderEngineRequestMessage");
            return;
        }
        hgc hgc2 = (hgc)object;
        hgc2.aad(sFResponseBase);
        this.cbzk.aaz(hgc2);
    }
}

