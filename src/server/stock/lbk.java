// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lbk {
    public lbk() {
        this.zy();
    }

    private void test() {
        StringBuilder stringBuilder = new StringBuilder();
        String[] stringArray = byg.Zp();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            int n2 = byg.eL(stringArray[i2]);
            int n3 = byg.ks(n2);
            if (n3 != 0x5000000) continue;
            stringBuilder.append("<emote>\n<command value=\"");
            stringBuilder.append(stringArray[i2]);
            stringBuilder.append("\" />\n<animationstate value=\"");
            stringBuilder.append(stringArray[i2]);
            stringBuilder.append("\" />\n</emote>\n");
        }
        System.out.println(stringBuilder.toString());
    }

    private void zy() {
        try {
            gwt gwt2 = new gwt();
            gwt2.lg("xml-files/gamelogicinfo/resourcetree.xml");
            gwt2.lh("xml-files/gamelogicinfo/skilltree.xml");
            String string = "xml-files/gamelogicinfo/TimeStepLists.xml";
            gjl gjl2 = new gjl();
            gjl2.kz(string);
            string = "xml-files/gamelogicinfo/SkillRelationSets.xml";
            tl tl2 = new tl();
            tl2.aW(string);
        }
        catch (iyg iyg2) {
            dkh.log("SFCommonTester", iyg2);
        }
    }
}

