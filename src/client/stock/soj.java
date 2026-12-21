// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.SwingUtilities;
import spenefett.response.SFResponseBase;

class soj
implements hgd {
    final /* synthetic */ hgd cyrg;

    soj(sog sog2, hgd hgd2) {
        this.cyrg = hgd2;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        SwingUtilities.invokeLater(new sok(this, sFResponseBase, object));
    }
}

