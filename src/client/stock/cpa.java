// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public class cpa {
    private static final boolean qnj = false;
    public SFGUID qnk = null;
    public SFGUID qnl = null;
    private coz[] qnm = null;

    public final void aaa(coz coz2) {
        if (coz2 == null) {
            nhv.aav(5, "SFAttachmentInfoHandler", "addAttachmentInfo() AttachmentInfo is null.");
            return;
        }
        assert (coz2.AttachPointName != null);
        assert (coz2.hdo != null);
        if (this.aab(coz2.AttachPointName, coz2.hdo) >= 0) {
            nhv.aav(5, "SFAttachmentInfoHandler", "addAttachmentInfo() " + String.valueOf(coz2) + " already exists.");
            return;
        }
        if (this.qnm == null) {
            this.qnm = new coz[]{coz2};
            return;
        }
        assert (this.qnm.length > 0);
        coz[] cozArray = new coz[this.qnm.length + 1];
        for (coz cozArray[var3_3] : this.qnm) {
        }
        cozArray[this.qnm.length] = coz2;
        this.qnm = cozArray;
    }

    public final boolean gqu() {
        return this.qnm != null;
    }

    public final void wxr() {
        this.qnm = null;
        this.qnk = null;
        this.qnl = null;
    }

    public final coz aaa(String string, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        if (string == null) {
            nhv.aav(5, "SFAttachmentInfoHandler", "getAttachmentInfo() AttachPointName is null.");
            return null;
        }
        if (sFPaperdollConstants$LayerTypes == null) {
            nhv.aav(5, "SFAttachmentInfoHandler", "getAttachmentInfo() LayerType is null.");
            return null;
        }
        int n = this.aab(string, sFPaperdollConstants$LayerTypes);
        if (n < 0) {
            return null;
        }
        return this.qnm[n];
    }

    public final void aab(coz coz2) {
        if (coz2 == null) {
            nhv.aav(5, "SFAttachmentInfoHandler", "removeAttachmentInfo() AttachmentInfo is null.");
            return;
        }
        assert (coz2.AttachPointName != null);
        assert (coz2.hdo != null);
        int n = this.aab(coz2.AttachPointName, coz2.hdo);
        if (n < 0) {
            nhv.aav(5, "SFAttachmentInfoHandler", "removeAttachmentInfo() " + String.valueOf(coz2) + " was not found.");
            return;
        }
        if (this.qnm.length == 1) {
            this.qnm = null;
            return;
        }
        this.qnm[n] = null;
        coz[] cozArray = new coz[this.qnm.length - 1];
        n = 0;
        int n2 = this.qnm.length;
        for (int i = 0; i < n2; ++i) {
            if (this.qnm[i] == null) continue;
            cozArray[n] = this.qnm[i];
            ++n;
        }
        this.qnm = cozArray;
    }

    private int aab(String string, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (string != null);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (this.qnm != null) {
            int n = this.qnm.length;
            for (int i = 0; i < n; ++i) {
                if (!this.qnm[i].AttachPointName.equals(string) || this.qnm[i].hdo != sFPaperdollConstants$LayerTypes) continue;
                return i;
            }
        }
        return -1;
    }
}

