// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.response.SFResponseBase;

class soi
implements hgd {
    final /* synthetic */ SFObject cyrf;

    soi(sog sog2, SFObject sFObject) {
        this.cyrf = sFObject;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        if (!(this.cyrf instanceof duw) || !(sFResponseBase instanceof mrx)) {
            return;
        }
        mrx mrx2 = (mrx)sFResponseBase;
        if (mrx2.kph() != 0) {
            return;
        }
        duw duw2 = (duw)this.cyrf;
        duw2.setPosition(mrx2.getPosition());
        duw2.setRotation(mrx2.getRotation());
    }
}

