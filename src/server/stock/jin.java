// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants$SpecialCheckTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class jin
extends ivf {
    public jin() {
        this.ne();
    }

    public static void main(String[] stringArray) {
        hip.ieO = 20;
        jin.bKA();
        jiJ = "SFSkillFunction";
        jiI = "spenefett.tools.generator.SFSkillFunctionGenerator";
        jiK = hip.igT + "xml-files/server/gamelogicinfo/" + "SkillFunctions.xml";
        jiL = hip.igT + "xml-files/server/gamelogicinfo/" + "SkillFunctionsOut.java";
        jin.y(stringArray);
        dkh.c(2, "SFSkillFunctionGenerator", "main() Starting skillfunctiongenerator..");
        jin jin2 = new jin();
        jin2.g(jiK, jiL, jiM);
        try {
            Thread.sleep(500L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (jiN) {
            dkh.aqz().aqy();
        }
    }

    protected void ne() {
        this.bKz();
        String string = "skillfunction_code_blocks.txt";
        this.ot(hip.igT + "xml-files/server/gamelogicinfo/" + string);
    }

    @Override
    protected fnb o(Node node) {
        Node node2 = jqv.i("SFSkillName", node);
        int n2 = gwn.bJ(node2);
        if (n2 < 0) {
            throw new fwd("SkillType is invalid.");
        }
        node2 = jqv.i("SFSkillFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("SkillFunctionName is invalid.");
        }
        int n3 = dzg.hG(string);
        if (n3 <= 0) {
            throw new fwd("SkillFunctionName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFSkillFunctionContent", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("SkillFunctionContent is invalid for skillfunction '" + string + "'");
        }
        try {
            return this.d(n2, n3, string2);
        }
        catch (iyg iyg2) {
            throw new fwd("Code for skillfunction '" + string + "' could not be generated.", iyg2);
        }
    }

    private fnb d(int n2, int n3, String string) {
        aff aff2 = new aff();
        aff2.au(n2);
        aff2.pA(n3);
        this.bKD();
        this.jiH = n3;
        this.a(string, aff2);
        return aff2;
    }

    @Override
    protected boo b(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createAttributeTerm() AttributeName is null.");
            return null;
        }
        int n3 = nc.ai(string);
        if (n3 <= 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createAttributeTerm() AttributeName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = Skill.getSkillManager().getSkillOwner().getAttributeManager().getFloatAttributeValue(");
        stringBuilder.append(n3);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo a(int n2, String string, String string2, fnb fnb2) {
        if (string == null) {
            dkh.c(5, "SFFunctionGenerator", "createConditionalSkillCheckTerm() SkillName is null.");
            return null;
        }
        if (string2 == null) {
            dkh.c(5, "SFFunctionGenerator", "createConditionalSkillCheckTerm() ExpressionString is null.");
            return null;
        }
        if (fnb2 == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createConditionalSkillCheckTerm() FunctionCode is null.");
            return null;
        }
        int n3 = this.Xl.getType(string);
        if (n3 <= 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createConditionalSkillCheckTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        fnb fnb3 = null;
        try {
            fnb3 = new fnb();
            fnb3.pA(fnb2.getFunctionType());
            this.a(string2, fnb3);
        }
        catch (iyg iyg2) {
            dkh.c(5, "SFSkillFunctionGenerator", "createConditionalSkillCheckTerm() ExpressionString could not be parsed.");
            dkh.log("SFFunctionGenerator", iyg2);
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(2);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = performConditionalSkillCheck(Skill, ");
        stringBuilder.append(n3);
        stringBuilder.append(", ");
        stringBuilder.append(fnb3.aRh());
        stringBuilder.append(", showDebug(");
        stringBuilder.append(this.jiH);
        stringBuilder.append(")); // 'Conditional skill check', '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        boo2.eh(stringBuilder.toString());
        boo boo3 = new boo();
        boo3.iJ(2);
        boo3.eg(boo2.Uc());
        stringBuilder.setLength(0);
        stringBuilder.append("ConditionalSkillCheck('");
        stringBuilder.append(string);
        stringBuilder.append("', '\" + ");
        stringBuilder.append("Skill.getSkillName()");
        stringBuilder.append(" + \"', \" + ");
        stringBuilder.append(fnb3.aRh());
        stringBuilder.append(" + \")");
        boo3.eh(stringBuilder.toString());
        fnb2.c(boo3);
        return boo2;
    }

    @Override
    protected boo J(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createExtensionTerm() ExtensionName is null.");
            return null;
        }
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.getExtensionType(string);
        if (sFSkillExtension$ExtensionType == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createExtensionTerm() ExtensionName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = getExtensionValue(Skill, ExtensionType.");
        stringBuilder.append((Object)sFSkillExtension$ExtensionType);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo K(int n2, String string) {
        SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes = SFSkillConstants$RelationTypes.getRelationType(string);
        if (sFSkillConstants$RelationTypes == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createGeneralRelatedSkillExistenceTerm() RelationName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = checkRelatedSkillExistence(Skill, RelationTypes.");
        stringBuilder.append((Object)sFSkillConstants$RelationTypes);
        stringBuilder.append(");\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo L(int n2, String string) {
        SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes = SFSkillConstants$RelationTypes.getRelationType(string);
        if (sFSkillConstants$RelationTypes == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createGeneralRelatedSkillLevelTerm() RelationName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = getRelatedSkillLevel(Skill, RelationTypes.");
        stringBuilder.append((Object)sFSkillConstants$RelationTypes);
        stringBuilder.append(");\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo g(int n2, String string, String string2) {
        SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes = SFSkillConstants$RelationTypes.getRelationType(string);
        if (sFSkillConstants$RelationTypes == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createGeneralRelatedSkillPropertyTerm() RelationName '" + string + "' is invalid.");
            return null;
        }
        int n3 = arc.cz(string2);
        if (n3 <= 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createGeneralRelatedSkillPropertyTerm() PropertyName '" + string2 + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = getRelatedSkillProperty(Skill, ");
        stringBuilder.append((Object)sFSkillConstants$RelationTypes);
        stringBuilder.append(", ");
        stringBuilder.append(n3);
        stringBuilder.append("); // '");
        stringBuilder.append(sFSkillConstants$RelationTypes.name());
        stringBuilder.append("', '");
        stringBuilder.append(string2);
        stringBuilder.append("\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo M(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createGeneralSkillFunctionTerm() SkillFunctionName is null.");
            return null;
        }
        int n3 = dzg.hG(string);
        if (n3 <= 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createGeneralSkillFunctionTerm() SkillFunctionName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = computeGeneralSkillFunction(Skill, ");
        stringBuilder.append(n3);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo DV(int n2) {
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = Skill.getEffectiveSkillLevel();\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo N(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillPropertyTerm() PropertyName is null.");
            return null;
        }
        int n3 = arc.cz(string);
        if (n3 <= 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createGeneralSkillPropertyTerm() PropertyName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = Skill.getPropertyValue(");
        stringBuilder.append(n3);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo DW(int n2) {
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = SFSkillPowerConstants.getPowerGroup(Skill.getEffectiveSkillLevel());\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo DX(int n2) {
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = getPowerGroupValue(Skill.getEffectiveSkillLevel());\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo P(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillExistenceTerm() SkillName is null.");
            return null;
        }
        int n3 = this.Xl.getType(string);
        if (n3 <= 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillExistenceTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = checkSkillExistence(Skill, ");
        stringBuilder.append(n3);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo a(int n2, String string, String string2) {
        if (string == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillFunctionTerm() SkillName is null.");
            return null;
        }
        if (string2 == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillFunctionTerm() SkillFunctionName is null.");
            return null;
        }
        int n3 = this.Xl.getType(string);
        if (n3 < 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillFunctionTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        int n4 = dzg.hG(string2);
        if (n4 <= 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillFunctionTerm() SkillFunctionName '" + string2 + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        if (n3 > 0) {
            stringBuilder.append(" = computeSkillFunction(Skill.getSkillManager().getSkill(");
            stringBuilder.append(n3);
            stringBuilder.append("), ");
            stringBuilder.append(n4);
            stringBuilder.append("); // '");
            stringBuilder.append(string);
            stringBuilder.append("', '");
            stringBuilder.append(string2);
            stringBuilder.append("'\n");
        } else {
            stringBuilder.append(" = computeGeneralSkillFunction(Skill, ");
            stringBuilder.append(n4);
            stringBuilder.append("); // '");
            stringBuilder.append(string2);
            stringBuilder.append("'\n");
        }
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo c(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillLevelTerm() SkillName is null.");
            return null;
        }
        int n3 = this.Xl.getType(string);
        if (n3 <= 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillLevelTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = Skill.getSkillManager().getEffectiveSkillLevel(");
        stringBuilder.append(n3);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo b(int n2, String string, String string2) {
        if (string == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillPropertyTerm() SkillName is null.");
            return null;
        }
        if (string2 == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillPropertyTerm() PropertyName is null.");
            return null;
        }
        int n3 = this.Xl.getType(string);
        if (n3 <= 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillPropertyTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        int n4 = arc.cz(string2);
        if (n4 <= 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSkillPropertyTerm() PropertyName '" + string2 + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = Skill.getSkillManager().getSkillProperty(");
        stringBuilder.append(n3);
        stringBuilder.append(", ");
        stringBuilder.append(n4);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("', '");
        stringBuilder.append(string2);
        stringBuilder.append("'\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo d(int n2, String string) {
        SFSkillFunctionConstants$SpecialCheckTypes sFSkillFunctionConstants$SpecialCheckTypes = SFSkillFunctionConstants$SpecialCheckTypes.getSpecialCheckType(string);
        if (sFSkillFunctionConstants$SpecialCheckTypes == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createSpecialCheckTerm() SpecialCheckName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = ");
        stringBuilder.append("getSpecialCheckValue(Skill, SpecialCheckTypes.");
        stringBuilder.append(sFSkillFunctionConstants$SpecialCheckTypes.name());
        stringBuilder.append(");\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo Q(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createWeaponInfoCacheTerm() PropertyName is null.");
            return null;
        }
        int n3 = nc.ai(string);
        if (n3 <= 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createWeaponInfoCacheTerm() PropertyName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = ");
        stringBuilder.append("getWeaponInfoCachePropertyValue(Skill, ");
        stringBuilder.append(n3);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo e(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFSkillFunctionGenerator", "createWeaponInfoTerm() PropertyName is null.");
            return null;
        }
        int n3 = nc.ai(string);
        if (n3 <= 0) {
            dkh.c(5, "SFSkillFunctionGenerator", "createWeaponInfoTerm() PropertyName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = ");
        stringBuilder.append("getWeaponInfoPropertyValue(Skill, ");
        stringBuilder.append(n3);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected void a(List list, PrintWriter printWriter) {
        int n2;
        printWriter.print(this.ov("Class_Start"));
        printWriter.print(this.ov("Class_Compute_SF"));
        int n3 = list.size();
        aff aff2 = null;
        int n4 = -1;
        boolean bl2 = true;
        int n5 = list.size();
        for (n2 = 0; n2 < n5; ++n2) {
            aff2 = (aff)list.get(n2);
            if (aff2.gQ() == 0) continue;
            if (n4 != aff2.gQ()) {
                if (n4 != -1) {
                    printWriter.print(this.ov("Skill_Case_End"));
                }
                printWriter.println(this.a("Skill_Case_Start", new int[]{0}, new int[]{aff2.gQ()}));
                printWriter.println(this.a("Function_Case_SF", new int[]{0, 2}, new int[]{aff2.getFunctionType(), n2}));
                n4 = aff2.gQ();
            } else {
                printWriter.println(this.a("Function_Case_SF", new int[]{0, 2}, new int[]{aff2.getFunctionType(), n2}));
            }
            if (n2 == n5 - 1) {
                printWriter.print(this.ov("Skill_Case_End"));
                printWriter.print(this.ov("Class_Compute_GSF"));
            }
            bl2 = false;
        }
        if (bl2) {
            printWriter.print(this.ov("Class_Compute_GSF"));
        }
        bl2 = true;
        n2 = 0;
        n5 = list.size();
        while (n2 < n5 && (aff2 = (aff)list.get(n2)).gQ() <= 0) {
            printWriter.println(this.a("Function_Case_GSF", new int[]{0, 2}, new int[]{aff2.getFunctionType(), n2++}));
            bl2 = false;
        }
        printWriter.print(this.ov("Class_Compute_CSF"));
        ArrayList arrayList = kvs.cgy();
        for (n5 = 0; n5 < list.size(); ++n5) {
            aff2 = (aff)list.get(n5);
            if (!dzg.pC(aff2.getFunctionType())) continue;
            arrayList.add(aff2);
        }
        bl2 = true;
        int n6 = arrayList.size();
        for (n5 = 0; n5 < n6 && (aff2 = (aff)arrayList.get(n5)).gQ() <= 0; ++n5) {
            printWriter.println(this.a("Function_Case_ACSF", new int[]{0, 2}, new int[]{aff2.getFunctionType(), n3 + n5}));
            bl2 = false;
        }
        printWriter.print(this.ov("Class_Contains_SF"));
        n4 = -1;
        n6 = list.size();
        for (n5 = 0; n5 < n6; ++n5) {
            aff2 = (aff)list.get(n5);
            if (n4 != aff2.gQ()) {
                if (n4 != -1) {
                    printWriter.print(this.ov("Skill_Case_End"));
                }
                printWriter.println(this.a("Skill_Case_Start", new int[]{0}, new int[]{aff2.gQ()}));
                printWriter.println(this.a("Function_Case_Contains", new int[]{0}, new int[]{aff2.getFunctionType()}));
                n4 = aff2.gQ();
            } else {
                printWriter.println(this.a("Function_Case_Contains", new int[]{0}, new int[]{aff2.getFunctionType()}));
            }
            if (n5 != n6 - 1) continue;
            printWriter.print(this.ov("Skill_Case_End"));
            printWriter.print(this.ov("Class_Contains_ASF"));
        }
        n4 = -1;
        n6 = arrayList.size();
        for (n5 = 0; n5 < n6; ++n5) {
            aff2 = (aff)arrayList.get(n5);
            if (n4 != aff2.gQ()) {
                if (n4 != -1) {
                    printWriter.print(this.ov("Skill_Case_End"));
                }
                printWriter.println(this.a("Skill_Case_Start", new int[]{0}, new int[]{aff2.gQ()}));
                printWriter.println(this.a("Function_Case_Contains", new int[]{0}, new int[]{aff2.getFunctionType()}));
                n4 = aff2.gQ();
            } else {
                printWriter.println(this.a("Function_Case_Contains", new int[]{0}, new int[]{aff2.getFunctionType()}));
            }
            if (n5 != n6 - 1) continue;
            printWriter.print(this.ov("Skill_Case_End"));
            printWriter.print(this.ov("Class_Contains_ASF_End"));
        }
        if (arrayList.isEmpty()) {
            printWriter.print(this.ov("Class_Contains_ASF_End"));
        }
        n6 = list.size();
        for (n5 = 0; n5 < n6; ++n5) {
            aff2 = (aff)list.get(n5);
            if (aff2.gQ() == 0) {
                printWriter.println(this.b(aff2, n5));
                continue;
            }
            printWriter.println(this.c(aff2, n5));
        }
        for (n5 = 0; n5 < arrayList.size(); ++n5) {
            aff2 = (aff)arrayList.get(n5);
            printWriter.println(this.a(aff2, n3 + n5));
        }
        printWriter.print(this.ov("Function_Validate"));
        n6 = list.size();
        for (n5 = 0; n5 < n6; ++n5) {
            aff2 = (aff)list.get(n5);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("        validateSkillFunction(\"");
            stringBuilder.append(aff2.getFunctionName());
            stringBuilder.append("\", ");
            stringBuilder.append(aff2.bt);
            stringBuilder.append(");");
            printWriter.println(stringBuilder.toString());
        }
        printWriter.println("    }");
        printWriter.print(this.ov("Class_End"));
    }

    private String a(aff aff2, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n    /**\n     * Computes alternative crafting skillfunction '");
        stringBuilder.append(aff2.getFunctionName());
        stringBuilder.append("'.\n     */\n    private static float computeAlternativeCraftingSkillFunction");
        stringBuilder.append(n2);
        stringBuilder.append("(SFSkillBase Skill, SFRecipeCrafting Recipe)\n    {\n");
        if (aff2.bt == 1538) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (SFGamelogicConstants.OVERRIDE_CRAFTING_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_CRAFTING_TIMER;\n\n");
        }
        List list = aff2.aRi();
        boo boo2 = null;
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            boo2 = (boo)list.get(i2);
            if (boo2.Uf() != null) {
                stringBuilder.append(boo2.Uf().Ud());
                continue;
            }
            stringBuilder.append(boo2.Ud());
        }
        stringBuilder.append("        float Result = ");
        stringBuilder.append(aff2.aRh());
        stringBuilder.append(";\n");
        stringBuilder.append("        if (SFSpeneConfig.DEBUG && showDebug(");
        stringBuilder.append(aff2.getFunctionType());
        stringBuilder.append("))\n        {\n");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("SFOut.print(SFOut.DEBUG, \"SFSkillFunction\", \"computeAlternativeCraftingSkillFunction");
        stringBuilder2.append(n2);
        stringBuilder2.append("(");
        stringBuilder2.append(aff2.getFunctionName());
        stringBuilder2.append(") ");
        String string = stringBuilder2.toString();
        stringBuilder.append("            ");
        stringBuilder.append(string);
        stringBuilder.append(aff2.auj());
        stringBuilder.append("\");\n");
        stringBuilder.append("            ");
        stringBuilder.append(string);
        stringBuilder.append("Result = \" + Result);\n");
        stringBuilder.append("        }\n");
        stringBuilder.append("        return Result;\n    }");
        return stringBuilder.toString();
    }

    private String b(aff aff2, int n2) {
        boo boo2;
        int n3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n    /**\n     * Computes general skillfunction '");
        stringBuilder.append(aff2.getFunctionName());
        stringBuilder.append("'.\n     */\n    private static float computeGeneralSkillFunction");
        stringBuilder.append(n2);
        stringBuilder.append("(SFSkillBase Skill)\n    {\n");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("            SFOut.print(SFOut.DEBUG, \"SFSkillFunction\", \"computeGeneralSkillFunction");
        stringBuilder2.append(n2);
        stringBuilder2.append("(");
        String string = stringBuilder2.toString();
        if (aff2.bt == 1538) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (SFGamelogicConstants.OVERRIDE_CRAFTING_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_CRAFTING_TIMER;\n\n");
        } else if (aff2.bt == 2054) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillType() == SFSkillConstants.ST_ENCHANTMENT && SFGamelogicConstants.OVERRIDE_ENCHANTMENT_TIMER)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_ENCHANTMENT_TIMER;\n\n");
        } else if (aff2.bt == 1292) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillManager().getSkillOwner().isMonster())\n");
            stringBuilder.append("        {\n");
            stringBuilder.append("            float MonsterTimerCharging = Skill.getSkillManager().getSkillOwner().getAttributeManager().getFloatAttributeValue(SFAttributeTypes.MONSTER_TIMER_CHARGING);\n");
            stringBuilder.append("            if (MonsterTimerCharging > 0.0f)\n");
            stringBuilder.append("            {\n");
            stringBuilder.append("                if (SFSpeneConfig.DEBUG && showDebug(");
            stringBuilder.append(aff2.getFunctionType());
            stringBuilder.append("))\n");
            stringBuilder.append("        ");
            stringBuilder.append(string);
            stringBuilder.append(aff2.getFunctionName());
            stringBuilder.append(") MonsterTimerCharging=\" + ");
            stringBuilder.append("MonsterTimerCharging");
            stringBuilder.append(");\n");
            stringBuilder.append("                return MonsterTimerCharging;\n");
            stringBuilder.append("            }\n");
            stringBuilder.append("        }\n\n");
        } else if (aff2.bt == 1290) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillManager().getSkillOwner().isMonster())\n");
            stringBuilder.append("        {\n");
            stringBuilder.append("            float MonsterTimerCooldown = Skill.getSkillManager().getSkillOwner().getAttributeManager().getFloatAttributeValue(SFAttributeTypes.MONSTER_TIMER_COOLDOWN);\n");
            stringBuilder.append("            if (MonsterTimerCooldown > 0.0f)\n");
            stringBuilder.append("            {\n");
            stringBuilder.append("                if (SFSpeneConfig.DEBUG && showDebug(");
            stringBuilder.append(aff2.getFunctionType());
            stringBuilder.append("))\n");
            stringBuilder.append("        ");
            stringBuilder.append(string);
            stringBuilder.append(aff2.getFunctionName());
            stringBuilder.append(") MonsterTimerCooldown=\" + ");
            stringBuilder.append("MonsterTimerCooldown");
            stringBuilder.append(");\n");
            stringBuilder.append("                return MonsterTimerCooldown;\n");
            stringBuilder.append("            }\n");
            stringBuilder.append("        }\n\n");
        } else if (aff2.bt == 2063) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillType() == SFSkillConstants.ST_TELEPORT_ANCHOR && SFGamelogicConstants.OVERRIDE_TELEPORT_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_TELEPORT_TIMER;\n\n");
        } else if (aff2.bt == 2064) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillType() == SFSkillConstants.ST_TELEPORT && SFGamelogicConstants.OVERRIDE_TELEPORT_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_TELEPORT_TIMER;\n\n");
        } else if (aff2.bt == 2049) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillType() == SFSkillConstants.ST_BINDSTONE_RECALL && SFGamelogicConstants.OVERRIDE_RECALL_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_RECALL_TIMER;\n\n");
        } else if (aff2.bt == 2055) {
            stringBuilder.append("        // FIXME FOR TESTING\n");
            stringBuilder.append("        if (Skill.getSkillType() == SFSkillConstants.ST_HOUSE_RECALL && SFGamelogicConstants.OVERRIDE_RECALL_TIMERS)\n");
            stringBuilder.append("            return (float) SFGamelogicConstants.SHORT_RECALL_TIMER;\n\n");
        }
        List list = aff2.aRi();
        int n4 = list.size();
        for (n3 = 0; n3 < n4; ++n3) {
            boo2 = (boo)list.get(n3);
            stringBuilder.append(boo2.Ud());
        }
        stringBuilder.append("        float Result = ");
        stringBuilder.append(aff2.aRh());
        stringBuilder.append(";\n");
        stringBuilder.append("        if (SFSpeneConfig.DEBUG && showDebug(");
        stringBuilder.append(aff2.getFunctionType());
        stringBuilder.append("))\n        {\n");
        if (aff2.aRj() != null) {
            n4 = aff2.aRj().size();
            for (n3 = 0; n3 < n4; ++n3) {
                boo2 = (boo)aff2.aRj().get(n3);
                if (boo2.Ub() != 2) continue;
                stringBuilder.append(string);
                stringBuilder.append(boo2.Uc());
                stringBuilder.append(") ");
                stringBuilder.append(boo2.Ud());
                stringBuilder.append("\");\n");
            }
        }
        stringBuilder.append(string);
        stringBuilder.append(aff2.getFunctionName());
        stringBuilder.append(") ");
        stringBuilder.append(aff2.auj());
        stringBuilder.append("\");\n");
        stringBuilder.append(string);
        stringBuilder.append(aff2.getFunctionName());
        stringBuilder.append(") ");
        stringBuilder.append("Result = \" + Result);\n");
        stringBuilder.append("        }\n");
        stringBuilder.append("        return Result;\n    }");
        return stringBuilder.toString();
    }

    private String c(aff aff2, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n    /**\n     * Computes skillfunction '");
        stringBuilder.append(aff2.getFunctionName());
        stringBuilder.append("' in skill '");
        stringBuilder.append(aff2.getSkillName());
        stringBuilder.append("'.\n     */\n    private static float computeSkillFunction");
        stringBuilder.append(n2);
        stringBuilder.append("(SFSkillBase Skill)\n    {\n");
        List list = aff2.aRi();
        boo boo2 = null;
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            boo2 = (boo)list.get(i2);
            stringBuilder.append(boo2.Ud());
        }
        stringBuilder.append("        float Result = ");
        stringBuilder.append(aff2.aRh());
        stringBuilder.append(";\n");
        stringBuilder.append("        if (SFSpeneConfig.DEBUG && showDebug(");
        stringBuilder.append(aff2.gQ());
        stringBuilder.append(", ");
        stringBuilder.append(aff2.getFunctionType());
        stringBuilder.append("))\n        {\n");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("            SFOut.print(SFOut.DEBUG, \"SFSkillFunction\", \"computeSkillFunction");
        stringBuilder2.append(n2);
        stringBuilder2.append("(");
        String string = stringBuilder2.toString();
        if (aff2.aRj() != null) {
            int n4 = aff2.aRj().size();
            for (int i3 = 0; i3 < n4; ++i3) {
                boo2 = (boo)aff2.aRj().get(i3);
                if (boo2.Ub() != 2) continue;
                stringBuilder.append(string);
                stringBuilder.append(boo2.Uc());
                stringBuilder.append(") ");
                stringBuilder.append(boo2.Ud());
                stringBuilder.append("\");\n");
            }
        }
        stringBuilder.append(string);
        stringBuilder.append(aff2.getFunctionName());
        stringBuilder.append(") ");
        stringBuilder.append(aff2.auj());
        stringBuilder.append("\");\n");
        stringBuilder.append(string);
        stringBuilder.append(aff2.getFunctionName());
        stringBuilder.append(") ");
        stringBuilder.append("Result = \" + Result);\n");
        stringBuilder.append("        }\n");
        stringBuilder.append("        return Result;\n    }");
        return stringBuilder.toString();
    }
}

