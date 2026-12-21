// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants$SpecialCheckTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFDarkfallConfig;

public class mus
extends mum {
    public mus() {
        this.rqw();
    }

    public static void main(String[] stringArray) {
        SFDarkfallConfig.bpmh = 20;
        mus.rqm();
        bnii = "SFSkillFunction";
        bnih = "spenefett.tools.generator.SFSkillFunctionGenerator";
        bnij = SFDarkfallConfig.bprh + "xml-files/server/gamelogicinfo/SkillFunctions.xml";
        bnik = SFDarkfallConfig.bprh + "xml-files/server/gamelogicinfo/SkillFunctionsOut.java";
        mus.abv(stringArray);
        nhv.aav(2, "SFSkillFunctionGenerator", "main() Starting skillfunctiongenerator..");
        mus mus2 = new mus();
        mus2.aah(bnij, bnik, bnil);
        try {
            Thread.sleep(500L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (bnim) {
            nhv.sgx().sgw();
        }
    }

    protected void rqw() {
        this.rql();
        String string = "skillfunction_code_blocks.txt";
        this.bnf(SFDarkfallConfig.bprh + "xml-files/server/gamelogicinfo/" + string);
    }

    @Override
    protected mul amo(Node node) {
        Node node2 = lrq.aad("SFSkillName", node);
        int n = lyt.alm(node2);
        if (n < 0) {
            throw new aci("SkillType is invalid.");
        }
        node2 = lrq.aad("SFSkillFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("SkillFunctionName is invalid.");
        }
        int n2 = SFSkillFunctionConstants.aqz(string);
        if (n2 <= 0) {
            throw new aci("SkillFunctionName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFSkillFunctionContent", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("SkillFunctionContent is invalid for skillfunction '" + string + "'");
        }
        try {
            return this.aah(n, n2, string2);
        }
        catch (acf acf2) {
            throw new aci("Code for skillfunction '" + string + "' could not be generated.", acf2);
        }
    }

    private mul aah(int n, int n2, String string) {
        mur mur2 = new mur();
        mur2.aep(n);
        mur2.aor(n2);
        this.rqp();
        this.bnig = n2;
        this.aaa(string, mur2);
        return mur2;
    }

    @Override
    protected muo abj(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createAttributeTerm() AttributeName is null.");
            return null;
        }
        int n2 = SFAttributeTypes.ace(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createAttributeTerm() AttributeName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = Skill.getSkillManager().getSkillOwner().getAttributeManager().getFloatAttributeValue(");
        stringBuilder.append(n2);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo aaa(int n, String string, String string2, mul mul2) {
        if (string == null) {
            nhv.aav(5, "SFFunctionGenerator", "createConditionalSkillCheckTerm() SkillName is null.");
            return null;
        }
        if (string2 == null) {
            nhv.aav(5, "SFFunctionGenerator", "createConditionalSkillCheckTerm() ExpressionString is null.");
            return null;
        }
        if (mul2 == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createConditionalSkillCheckTerm() FunctionCode is null.");
            return null;
        }
        int n2 = this.kps.arm(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createConditionalSkillCheckTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        mul mul3 = null;
        try {
            mul3 = new mul();
            mul3.aor(mul2.chz());
            this.aaa(string2, mul3);
        }
        catch (acf acf2) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createConditionalSkillCheckTerm() ExpressionString could not be parsed.");
            nhv.aad("SFFunctionGenerator", acf2);
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(2);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = performConditionalSkillCheck(Skill, ");
        stringBuilder.append(n2);
        stringBuilder.append(", ");
        stringBuilder.append(mul3.rqi());
        stringBuilder.append(", showDebug(");
        stringBuilder.append(this.bnig);
        stringBuilder.append(")); // 'Conditional skill check', '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        muo2.bnk(stringBuilder.toString());
        muo muo3 = new muo();
        muo3.dvd(2);
        muo3.bnj(muo2.rqr());
        stringBuilder.setLength(0);
        stringBuilder.append("ConditionalSkillCheck('");
        stringBuilder.append(string);
        stringBuilder.append("', '\" + ");
        stringBuilder.append("Skill.getSkillName()");
        stringBuilder.append(" + \"', \" + ");
        stringBuilder.append(mul3.rqi());
        stringBuilder.append(" + \")");
        muo3.bnk(stringBuilder.toString());
        mul2.aab(muo3);
        return muo2;
    }

    @Override
    protected muo abl(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createExtensionTerm() ExtensionName is null.");
            return null;
        }
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.getExtensionType(string);
        if (sFSkillExtension$ExtensionType == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createExtensionTerm() ExtensionName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = getExtensionValue(Skill, ExtensionType.");
        stringBuilder.append((Object)sFSkillExtension$ExtensionType);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo abm(int n, String string) {
        SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes = SFSkillConstants$RelationTypes.getRelationType(string);
        if (sFSkillConstants$RelationTypes == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createGeneralRelatedSkillExistenceTerm() RelationName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = checkRelatedSkillExistence(Skill, RelationTypes.");
        stringBuilder.append((Object)sFSkillConstants$RelationTypes);
        stringBuilder.append(");\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo abn(int n, String string) {
        SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes = SFSkillConstants$RelationTypes.getRelationType(string);
        if (sFSkillConstants$RelationTypes == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createGeneralRelatedSkillLevelTerm() RelationName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = getRelatedSkillLevel(Skill, RelationTypes.");
        stringBuilder.append((Object)sFSkillConstants$RelationTypes);
        stringBuilder.append(");\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo aas(int n, String string, String string2) {
        SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes = SFSkillConstants$RelationTypes.getRelationType(string);
        if (sFSkillConstants$RelationTypes == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createGeneralRelatedSkillPropertyTerm() RelationName '" + string + "' is invalid.");
            return null;
        }
        int n2 = SFSkillConstants.aqt(string2);
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createGeneralRelatedSkillPropertyTerm() PropertyName '" + string2 + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = getRelatedSkillProperty(Skill, ");
        stringBuilder.append((Object)sFSkillConstants$RelationTypes);
        stringBuilder.append(", ");
        stringBuilder.append(n2);
        stringBuilder.append("); // '");
        stringBuilder.append(sFSkillConstants$RelationTypes.name());
        stringBuilder.append("', '");
        stringBuilder.append(string2);
        stringBuilder.append("\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo abo(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createGeneralSkillFunctionTerm() SkillFunctionName is null.");
            return null;
        }
        int n2 = SFSkillFunctionConstants.aqz(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createGeneralSkillFunctionTerm() SkillFunctionName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = computeGeneralSkillFunction(Skill, ");
        stringBuilder.append(n2);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo duz(int n) {
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = Skill.getEffectiveSkillLevel();\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo abp(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillPropertyTerm() PropertyName is null.");
            return null;
        }
        int n2 = SFSkillConstants.aqt(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createGeneralSkillPropertyTerm() PropertyName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = Skill.getPropertyValue(");
        stringBuilder.append(n2);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo dva(int n) {
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = SFSkillPowerConstants.getPowerGroup(Skill.getEffectiveSkillLevel());\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo dvb(int n) {
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = getPowerGroupValue(Skill.getEffectiveSkillLevel());\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo abr(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillExistenceTerm() SkillName is null.");
            return null;
        }
        int n2 = this.kps.arm(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillExistenceTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = checkSkillExistence(Skill, ");
        stringBuilder.append(n2);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo aat(int n, String string, String string2) {
        if (string == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillFunctionTerm() SkillName is null.");
            return null;
        }
        if (string2 == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillFunctionTerm() SkillFunctionName is null.");
            return null;
        }
        int n2 = this.kps.arm(string);
        if (n2 < 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillFunctionTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        int n3 = SFSkillFunctionConstants.aqz(string2);
        if (n3 <= 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillFunctionTerm() SkillFunctionName '" + string2 + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        if (n2 > 0) {
            stringBuilder.append(" = computeSkillFunction(Skill.getSkillManager().getSkill(");
            stringBuilder.append(n2);
            stringBuilder.append("), ");
            stringBuilder.append(n3);
            stringBuilder.append("); // '");
            stringBuilder.append(string);
            stringBuilder.append("', '");
            stringBuilder.append(string2);
            stringBuilder.append("'\n");
        } else {
            stringBuilder.append(" = computeGeneralSkillFunction(Skill, ");
            stringBuilder.append(n3);
            stringBuilder.append("); // '");
            stringBuilder.append(string2);
            stringBuilder.append("'\n");
        }
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo abs(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillLevelTerm() SkillName is null.");
            return null;
        }
        int n2 = this.kps.arm(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillLevelTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = Skill.getSkillManager().getEffectiveSkillLevel(");
        stringBuilder.append(n2);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo aau(int n, String string, String string2) {
        if (string == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillPropertyTerm() SkillName is null.");
            return null;
        }
        if (string2 == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillPropertyTerm() PropertyName is null.");
            return null;
        }
        int n2 = this.kps.arm(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillPropertyTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        int n3 = SFSkillConstants.aqt(string2);
        if (n3 <= 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSkillPropertyTerm() PropertyName '" + string2 + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = Skill.getSkillManager().getSkillProperty(");
        stringBuilder.append(n2);
        stringBuilder.append(", ");
        stringBuilder.append(n3);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("', '");
        stringBuilder.append(string2);
        stringBuilder.append("'\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo abt(int n, String string) {
        SFSkillFunctionConstants$SpecialCheckTypes sFSkillFunctionConstants$SpecialCheckTypes = SFSkillFunctionConstants$SpecialCheckTypes.getSpecialCheckType(string);
        if (sFSkillFunctionConstants$SpecialCheckTypes == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createSpecialCheckTerm() SpecialCheckName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = ");
        stringBuilder.append("getSpecialCheckValue(Skill, SpecialCheckTypes.");
        stringBuilder.append(sFSkillFunctionConstants$SpecialCheckTypes.name());
        stringBuilder.append(");\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo abv(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createWeaponInfoCacheTerm() PropertyName is null.");
            return null;
        }
        int n2 = SFAttributeTypes.ace(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createWeaponInfoCacheTerm() PropertyName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = ");
        stringBuilder.append("getWeaponInfoCachePropertyValue(Skill, ");
        stringBuilder.append(n2);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo abu(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createWeaponInfoTerm() PropertyName is null.");
            return null;
        }
        int n2 = SFAttributeTypes.ace(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillFunctionGenerator", "createWeaponInfoTerm() PropertyName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = ");
        stringBuilder.append("getWeaponInfoPropertyValue(Skill, ");
        stringBuilder.append(n2);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected void aaa(List list, PrintWriter printWriter) {
        int n;
        printWriter.print(this.bnh("Class_Start"));
        printWriter.print(this.bnh("Class_Compute_SF"));
        int n2 = list.size();
        mur mur2 = null;
        int n3 = -1;
        boolean bl = true;
        int n4 = list.size();
        for (n = 0; n < n4; ++n) {
            mur2 = (mur)list.get(n);
            if (mur2.aod() == 0) continue;
            if (n3 != mur2.aod()) {
                if (n3 != -1) {
                    printWriter.print(this.bnh("Skill_Case_End"));
                }
                printWriter.println(this.aaa("Skill_Case_Start", new int[]{0}, new int[]{mur2.aod()}));
                printWriter.println(this.aaa("Function_Case_SF", new int[]{0, 2}, new int[]{mur2.chz(), n}));
                n3 = mur2.aod();
            } else {
                printWriter.println(this.aaa("Function_Case_SF", new int[]{0, 2}, new int[]{mur2.chz(), n}));
            }
            if (n == n4 - 1) {
                printWriter.print(this.bnh("Skill_Case_End"));
                printWriter.print(this.bnh("Class_Compute_GSF"));
            }
            bl = false;
        }
        if (bl) {
            printWriter.print(this.bnh("Class_Compute_GSF"));
        }
        bl = true;
        n = 0;
        n4 = list.size();
        while (n < n4 && (mur2 = (mur)list.get(n)).aod() <= 0) {
            printWriter.println(this.aaa("Function_Case_GSF", new int[]{0, 2}, new int[]{mur2.chz(), n++}));
            bl = false;
        }
        printWriter.print(this.bnh("Class_Compute_CSF"));
        ArrayList arrayList = ner.rzj();
        for (n4 = 0; n4 < list.size(); ++n4) {
            mur2 = (mur)list.get(n4);
            if (!SFSkillFunctionConstants.bxx(mur2.chz())) continue;
            arrayList.add(mur2);
        }
        bl = true;
        int n5 = arrayList.size();
        for (n4 = 0; n4 < n5 && (mur2 = (mur)arrayList.get(n4)).aod() <= 0; ++n4) {
            printWriter.println(this.aaa("Function_Case_ACSF", new int[]{0, 2}, new int[]{mur2.chz(), n2 + n4}));
            bl = false;
        }
        printWriter.print(this.bnh("Class_Contains_SF"));
        n3 = -1;
        n5 = list.size();
        for (n4 = 0; n4 < n5; ++n4) {
            mur2 = (mur)list.get(n4);
            if (n3 != mur2.aod()) {
                if (n3 != -1) {
                    printWriter.print(this.bnh("Skill_Case_End"));
                }
                printWriter.println(this.aaa("Skill_Case_Start", new int[]{0}, new int[]{mur2.aod()}));
                printWriter.println(this.aaa("Function_Case_Contains", new int[]{0}, new int[]{mur2.chz()}));
                n3 = mur2.aod();
            } else {
                printWriter.println(this.aaa("Function_Case_Contains", new int[]{0}, new int[]{mur2.chz()}));
            }
            if (n4 != n5 - 1) continue;
            printWriter.print(this.bnh("Skill_Case_End"));
            printWriter.print(this.bnh("Class_Contains_ASF"));
        }
        n3 = -1;
        n5 = arrayList.size();
        for (n4 = 0; n4 < n5; ++n4) {
            mur2 = (mur)arrayList.get(n4);
            if (n3 != mur2.aod()) {
                if (n3 != -1) {
                    printWriter.print(this.bnh("Skill_Case_End"));
                }
                printWriter.println(this.aaa("Skill_Case_Start", new int[]{0}, new int[]{mur2.aod()}));
                printWriter.println(this.aaa("Function_Case_Contains", new int[]{0}, new int[]{mur2.chz()}));
                n3 = mur2.aod();
            } else {
                printWriter.println(this.aaa("Function_Case_Contains", new int[]{0}, new int[]{mur2.chz()}));
            }
            if (n4 != n5 - 1) continue;
            printWriter.print(this.bnh("Skill_Case_End"));
            printWriter.print(this.bnh("Class_Contains_ASF_End"));
        }
        if (arrayList.isEmpty()) {
            printWriter.print(this.bnh("Class_Contains_ASF_End"));
        }
        n5 = list.size();
        for (n4 = 0; n4 < n5; ++n4) {
            mur2 = (mur)list.get(n4);
            if (mur2.aod() == 0) {
                printWriter.println(this.aab(mur2, n4));
                continue;
            }
            printWriter.println(this.aac(mur2, n4));
        }
        for (n4 = 0; n4 < arrayList.size(); ++n4) {
            mur2 = (mur)arrayList.get(n4);
            printWriter.println(this.aaa(mur2, n2 + n4));
        }
        printWriter.print(this.bnh("Function_Validate"));
        n5 = list.size();
        for (n4 = 0; n4 < n5; ++n4) {
            mur2 = (mur)list.get(n4);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("        validateSkillFunction(\"");
            stringBuilder.append(mur2.cia());
            stringBuilder.append("\", ");
            stringBuilder.append(mur2.hig);
            stringBuilder.append(");");
            printWriter.println(stringBuilder.toString());
        }
        printWriter.println("    }");
        printWriter.print(this.bnh("Class_End"));
    }

    private String aaa(mur mur2, int n) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n    /**\n     * Computes alternative crafting skillfunction '");
        stringBuilder.append(mur2.cia());
        stringBuilder.append("'.\n     */\n    private static float computeAlternativeCraftingSkillFunction");
        stringBuilder.append(n);
        stringBuilder.append("(SFSkillBase Skill, SFRecipeCrafting Recipe)\n    {\n");
        if (mur2.hig == 1538) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (SFGamelogicConstants.OVERRIDE_CRAFTING_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_CRAFTING_TIMER;\n\n");
        }
        List list = mur2.rqj();
        muo muo2 = null;
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            muo2 = (muo)list.get(i);
            if (muo2.rqu() != null) {
                stringBuilder.append(muo2.rqu().rqs());
                continue;
            }
            stringBuilder.append(muo2.rqs());
        }
        stringBuilder.append("        float Result = ");
        stringBuilder.append(mur2.rqi());
        stringBuilder.append(";\n");
        stringBuilder.append("        if (SFSpeneConfig.DEBUG && showDebug(");
        stringBuilder.append(mur2.chz());
        stringBuilder.append("))\n        {\n");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("SFOut.print(SFOut.DEBUG, \"SFSkillFunction\", \"computeAlternativeCraftingSkillFunction");
        stringBuilder2.append(n);
        stringBuilder2.append("(");
        stringBuilder2.append(mur2.cia());
        stringBuilder2.append(") ");
        String string = stringBuilder2.toString();
        stringBuilder.append("            ");
        stringBuilder.append(string);
        stringBuilder.append(mur2.lot());
        stringBuilder.append("\");\n");
        stringBuilder.append("            ");
        stringBuilder.append(string);
        stringBuilder.append("Result = \" + Result);\n");
        stringBuilder.append("        }\n");
        stringBuilder.append("        return Result;\n    }");
        return stringBuilder.toString();
    }

    private String aab(mur mur2, int n) {
        muo muo2;
        int n2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n    /**\n     * Computes general skillfunction '");
        stringBuilder.append(mur2.cia());
        stringBuilder.append("'.\n     */\n    private static float computeGeneralSkillFunction");
        stringBuilder.append(n);
        stringBuilder.append("(SFSkillBase Skill)\n    {\n");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("            SFOut.print(SFOut.DEBUG, \"SFSkillFunction\", \"computeGeneralSkillFunction");
        stringBuilder2.append(n);
        stringBuilder2.append("(");
        String string = stringBuilder2.toString();
        if (mur2.hig == 1538) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (SFGamelogicConstants.OVERRIDE_CRAFTING_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_CRAFTING_TIMER;\n\n");
        } else if (mur2.hig == 2054) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillType() == SFSkillConstants.ST_ENCHANTMENT && SFGamelogicConstants.OVERRIDE_ENCHANTMENT_TIMER)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_ENCHANTMENT_TIMER;\n\n");
        } else if (mur2.hig == 1292) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillManager().getSkillOwner().isMonster())\n");
            stringBuilder.append("        {\n");
            stringBuilder.append("            float MonsterTimerCharging = Skill.getSkillManager().getSkillOwner().getAttributeManager().getFloatAttributeValue(SFAttributeTypes.MONSTER_TIMER_CHARGING);\n");
            stringBuilder.append("            if (MonsterTimerCharging > 0.0f)\n");
            stringBuilder.append("            {\n");
            stringBuilder.append("                if (SFSpeneConfig.DEBUG && showDebug(");
            stringBuilder.append(mur2.chz());
            stringBuilder.append("))\n");
            stringBuilder.append("        ");
            stringBuilder.append(string);
            stringBuilder.append(mur2.cia());
            stringBuilder.append(") MonsterTimerCharging=\" + ");
            stringBuilder.append("MonsterTimerCharging");
            stringBuilder.append(");\n");
            stringBuilder.append("                return MonsterTimerCharging;\n");
            stringBuilder.append("            }\n");
            stringBuilder.append("        }\n\n");
        } else if (mur2.hig == 1290) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillManager().getSkillOwner().isMonster())\n");
            stringBuilder.append("        {\n");
            stringBuilder.append("            float MonsterTimerCooldown = Skill.getSkillManager().getSkillOwner().getAttributeManager().getFloatAttributeValue(SFAttributeTypes.MONSTER_TIMER_COOLDOWN);\n");
            stringBuilder.append("            if (MonsterTimerCooldown > 0.0f)\n");
            stringBuilder.append("            {\n");
            stringBuilder.append("                if (SFSpeneConfig.DEBUG && showDebug(");
            stringBuilder.append(mur2.chz());
            stringBuilder.append("))\n");
            stringBuilder.append("        ");
            stringBuilder.append(string);
            stringBuilder.append(mur2.cia());
            stringBuilder.append(") MonsterTimerCooldown=\" + ");
            stringBuilder.append("MonsterTimerCooldown");
            stringBuilder.append(");\n");
            stringBuilder.append("                return MonsterTimerCooldown;\n");
            stringBuilder.append("            }\n");
            stringBuilder.append("        }\n\n");
        } else if (mur2.hig == 2063) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillType() == SFSkillConstants.ST_TELEPORT_ANCHOR && SFGamelogicConstants.OVERRIDE_TELEPORT_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_TELEPORT_TIMER;\n\n");
        } else if (mur2.hig == 2064) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillType() == SFSkillConstants.ST_TELEPORT && SFGamelogicConstants.OVERRIDE_TELEPORT_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_TELEPORT_TIMER;\n\n");
        } else if (mur2.hig == 2049) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillType() == SFSkillConstants.ST_BINDSTONE_RECALL && SFGamelogicConstants.OVERRIDE_RECALL_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_RECALL_TIMER;\n\n");
        } else if (mur2.hig == 2055) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillType() == SFSkillConstants.ST_HOUSE_RECALL && SFGamelogicConstants.OVERRIDE_RECALL_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_RECALL_TIMER;\n\n");
        } else if (mur2.hig == 2072) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillType() == SFSkillConstants.ST_CAPITAL_RECALL && SFGamelogicConstants.OVERRIDE_RECALL_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_RECALL_TIMER;\n\n");
        }
        List list = mur2.rqj();
        int n3 = list.size();
        for (n2 = 0; n2 < n3; ++n2) {
            muo2 = (muo)list.get(n2);
            stringBuilder.append(muo2.rqs());
        }
        stringBuilder.append("        float Result = ");
        stringBuilder.append(mur2.rqi());
        stringBuilder.append(";\n");
        stringBuilder.append("        if (SFSpeneConfig.DEBUG && showDebug(");
        stringBuilder.append(mur2.chz());
        stringBuilder.append("))\n        {\n");
        if (mur2.rqk() != null) {
            n3 = mur2.rqk().size();
            for (n2 = 0; n2 < n3; ++n2) {
                muo2 = (muo)mur2.rqk().get(n2);
                if (muo2.rqq() != 2) continue;
                stringBuilder.append(string);
                stringBuilder.append(muo2.rqr());
                stringBuilder.append(") ");
                stringBuilder.append(muo2.rqs());
                stringBuilder.append("\");\n");
            }
        }
        stringBuilder.append(string);
        stringBuilder.append(mur2.cia());
        stringBuilder.append(") ");
        stringBuilder.append(mur2.lot());
        stringBuilder.append("\");\n");
        stringBuilder.append(string);
        stringBuilder.append(mur2.cia());
        stringBuilder.append(") ");
        stringBuilder.append("Result = \" + Result);\n");
        stringBuilder.append("        }\n");
        stringBuilder.append("        return Result;\n    }");
        return stringBuilder.toString();
    }

    private String aac(mur mur2, int n) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n    /**\n     * Computes skillfunction '");
        stringBuilder.append(mur2.cia());
        stringBuilder.append("' in skill '");
        stringBuilder.append(mur2.getSkillName());
        stringBuilder.append("'.\n     */\n    private static float computeSkillFunction");
        stringBuilder.append(n);
        stringBuilder.append("(SFSkillBase Skill)\n    {\n");
        List list = mur2.rqj();
        muo muo2 = null;
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            muo2 = (muo)list.get(i);
            stringBuilder.append(muo2.rqs());
        }
        stringBuilder.append("        float Result = ");
        stringBuilder.append(mur2.rqi());
        stringBuilder.append(";\n");
        stringBuilder.append("        if (SFSpeneConfig.DEBUG && showDebug(");
        stringBuilder.append(mur2.aod());
        stringBuilder.append(", ");
        stringBuilder.append(mur2.chz());
        stringBuilder.append("))\n        {\n");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("            SFOut.print(SFOut.DEBUG, \"SFSkillFunction\", \"computeSkillFunction");
        stringBuilder2.append(n);
        stringBuilder2.append("(");
        String string = stringBuilder2.toString();
        if (mur2.rqk() != null) {
            int n3 = mur2.rqk().size();
            for (int i = 0; i < n3; ++i) {
                muo2 = (muo)mur2.rqk().get(i);
                if (muo2.rqq() != 2) continue;
                stringBuilder.append(string);
                stringBuilder.append(muo2.rqr());
                stringBuilder.append(") ");
                stringBuilder.append(muo2.rqs());
                stringBuilder.append("\");\n");
            }
        }
        stringBuilder.append(string);
        stringBuilder.append(mur2.cia());
        stringBuilder.append(") ");
        stringBuilder.append(mur2.lot());
        stringBuilder.append("\");\n");
        stringBuilder.append(string);
        stringBuilder.append(mur2.cia());
        stringBuilder.append(") ");
        stringBuilder.append("Result = \" + Result);\n");
        stringBuilder.append("        }\n");
        stringBuilder.append("        return Result;\n    }");
        return stringBuilder.toString();
    }
}

