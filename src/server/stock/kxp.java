// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public class kxp {
    private static final boolean Xi = false;
    public SFGUID kPj = null;
    public SFGUID kPk = null;
    private av[] kPl = null;

    public final void a(av av2) {
        if (av2 == null) {
            dkh.c(5, "SFAttachmentInfoHandler", "addAttachmentInfo() AttachmentInfo is null.");
            return;
        }
        assert (av2.AttachPointName != null);
        assert (av2.br != null);
        if (this.b(av2.AttachPointName, av2.br) >= 0) {
            dkh.c(5, "SFAttachmentInfoHandler", "addAttachmentInfo() " + av2 + " already exists.");
            return;
        }
        if (this.kPl == null) {
            this.kPl = new av[]{av2};
            return;
        }
        assert (this.kPl.length > 0);
        av[] avArray = new av[this.kPl.length + 1];
        for (av avArray[var3_3] : this.kPl) {
        }
        avArray[this.kPl.length] = av2;
        this.kPl = avArray;
    }

    public final boolean cip() {
        return this.kPl != null;
    }

    public final av a(String string, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        if (string == null) {
            dkh.c(5, "SFAttachmentInfoHandler", "getAttachmentInfo() AttachPointName is null.");
            return null;
        }
        if (sFPaperdollConstants$LayerTypes == null) {
            dkh.c(5, "SFAttachmentInfoHandler", "getAttachmentInfo() LayerType is null.");
            return null;
        }
        int n2 = this.b(string, sFPaperdollConstants$LayerTypes);
        if (n2 < 0) {
            return null;
        }
        return this.kPl[n2];
    }

    public final void b(av av2) {
        if (av2 == null) {
            dkh.c(5, "SFAttachmentInfoHandler", "removeAttachmentInfo() AttachmentInfo is null.");
            return;
        }
        assert (av2.AttachPointName != null);
        assert (av2.br != null);
        int n2 = this.b(av2.AttachPointName, av2.br);
        if (n2 < 0) {
            dkh.c(5, "SFAttachmentInfoHandler", "removeAttachmentInfo() " + av2 + " was not found.");
            return;
        }
        if (this.kPl.length == 1) {
            this.kPl = null;
            return;
        }
        this.kPl[n2] = null;
        av[] avArray = new av[this.kPl.length - 1];
        n2 = 0;
        int n3 = this.kPl.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.kPl[i2] == null) continue;
            avArray[n2] = this.kPl[i2];
            ++n2;
        }
        this.kPl = avArray;
    }

    private int b(String string, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (string != null);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (this.kPl != null) {
            int n2 = this.kPl.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!this.kPl[i2].AttachPointName.equals(string) || this.kPl[i2].br != sFPaperdollConstants$LayerTypes) continue;
                return i2;
            }
        }
        return -1;
    }
}

