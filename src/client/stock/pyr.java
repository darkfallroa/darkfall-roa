// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class pyr {
    List cbyi = ner.rzj();
    SFVector3 Position = null;
    SFVector3 Rotation = null;
    final /* synthetic */ pyq cbyj;

    pyr(pyq pyq2) {
        this.cbyj = pyq2;
    }

    public void uid() {
        if (this.cbyi.size() > 0) {
            this.cbyi.clear();
        }
        bps bps2 = this.cbyj.cbyh.bxkw.ajy();
        for (bpt bpt2 : bps2.esg()) {
            this.cbyi.add(bpt2);
        }
        this.Position = bps2.getPosition();
        this.Rotation = bps2.getRotation().shq();
    }

    public void uie() {
        SFObject sFObject;
        SFObjectSpaceManager sFObjectSpaceManager = this.cbyj.cbyh.kbs();
        bps bps2 = this.cbyj.cbyh.bxkw.ajy();
        this.cbyj.cbyh.bxkw.aaa(bps2.getGUID(), "shaderdefault.xml", true);
        ArrayList arrayList = ner.rzj();
        while (bps2.esm().size() > 0) {
            Iterator iterator = (SFObject)bps2.esm().get(0);
            arrayList.add(iterator);
            bps2.aoi(((SFObject)((Object)iterator)).getGUID());
        }
        bps2.esr();
        for (Object object : this.cbyi) {
            sFObject = sFObjectSpaceManager.aad(((bpt)object).ess());
            bps2.aaa(sFObject, false);
            bps2.aaa(((bpt)object).ess(), ((bpt)object).est(), ((bpt)object).esu());
            arrayList.remove(sFObject);
        }
        if (bps2.getGUID().equals(SFWorldbuilderGlobals.syg())) {
            this.cbyj.cbyh.bxkw.aaa(bps2.getGUID(), "ShaderSelected.xml", false);
        }
        bps2.aam(this.Position, this.Rotation);
        for (Object object : arrayList) {
            if (!(object instanceof duw)) continue;
            sFObject = (duw)object;
            ((duw)sFObject).aam(((duw)sFObject).getPosition(), ((duw)sFObject).getRotation().shq());
        }
    }
}

