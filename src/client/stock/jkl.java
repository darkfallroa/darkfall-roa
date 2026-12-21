// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkl
implements ndf {
    final /* synthetic */ SFManagerForCharacter aurz;

    public jkl(SFManagerForCharacter sFManagerForCharacter) {
        this.aurz = sFManagerForCharacter;
    }

    public void aab(gqv gqv2) {
        if (gqv2.ajre == 1) {
            if (this.aurz.auof == null) {
                this.aurz.auof = ner.rzk();
            } else {
                this.aurz.auof.clear();
            }
            if (gqv2.ajrf != null) {
                for (SFSkillExtension sFSkillExtension : gqv2.ajrf) {
                    this.aurz.auof.put(sFSkillExtension.xqv, sFSkillExtension);
                }
            }
            this.aurz.aunk.say();
        } else if (gqv2.ajre == 2) {
            ArrayList<hsf> arrayList = new ArrayList<hsf>();
            for (dhf dhf2 : gqv2.ajqd) {
                hsf hsf2 = this.aurz.auml.avfe.bkb(dhf2.getGUID());
                if (hsf2 == null) {
                    hsa hsa2 = hsa.cxo(dhf2.aod());
                    hsf2 = new hsf(this.aurz.auml.avfe, dhf2.getGUID(), hsa2);
                }
                hsf2.aaa(dhf2);
                arrayList.add(hsf2);
            }
            Collection collection = this.aurz.aumq.mmo();
            Collection collection2 = nle.aab(collection, hsf.class);
            ArrayList<hsf> arrayList2 = new ArrayList<hsf>(collection2);
            arrayList2.addAll(arrayList);
            this.aurz.aumq.aau(arrayList2);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((gqv)object);
    }
}

