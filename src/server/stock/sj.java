// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.PrintWriter;
import java.util.List;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants$SpecialCheckTypes;

public class sj
extends ivf {
    public sj() {
        this.ne();
    }

    public static void main(String[] stringArray) {
        hip.ieO = 20;
        sj.bKA();
        jiJ = "SFGamelogicFunction";
        jiI = "spenefett.tools.generator.SFGamelogicFunctionGenerator";
        jiK = hip.igT + "xml-files/server/gamelogicinfo/" + "GamelogicFunctions.xml";
        jiL = hip.igT + "xml-files/server/gamelogicinfo/" + "GamelogicFunctionsOut.java";
        sj.y(stringArray);
        dkh.c(2, "SFGamelogicFunctionGenerator", "main() Starting gamelogicfunctiongenerator..");
        sj sj2 = new sj();
        sj2.g(jiK, jiL, jiM);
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
        String string = "gamelogicfunction_code_blocks.txt";
        this.ot(hip.igT + "xml-files/server/gamelogicinfo/" + string);
    }

    @Override
    protected fnb o(Node node) {
        Node node2 = jqv.i("SFFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("FunctionName is invalid.");
        }
        int n2 = kjo.qn(string);
        if (n2 <= 0) {
            throw new fwd("FunctionName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFFunctionContent", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("FunctionContent is invalid.");
        }
        node2 = jqv.i("SFSimpleFunction", node);
        boolean bl2 = jqv.dQ(node2);
        try {
            return this.a(n2, string2, bl2);
        }
        catch (iyg iyg2) {
            throw new fwd("Code for gamelogicfunction '" + string + "' could not be generated.", iyg2);
        }
    }

    protected fnb a(int n2, String string, boolean bl2) {
        lry lry2 = new lry();
        lry2.pA(n2);
        lry2.pn(bl2);
        this.bKD();
        this.jiH = n2;
        this.a(string, lry2);
        return lry2;
    }

    @Override
    protected boo b(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createAttributeTerm() AttributeName is null.");
            return null;
        }
        int n3 = nc.ai(string);
        if (n3 <= 0) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createAttributeTerm() AttributeName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = CreatureObject.getAttributeManager().getFloatAttributeValue(");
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
            dkh.c(5, "SFGamelogicFunctionGenerator", "createSkillFunctionTerm() SkillName is null.");
            return null;
        }
        if (string2 == null) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createSkillFunctionTerm() SkillFunctionName is null.");
            return null;
        }
        int n3 = this.Xl.getType(string);
        if (n3 <= 0) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createSkillFunctionTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        int n4 = kjo.qn(string2);
        if (n4 <= 0) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createSkillFunctionTerm() SkillFunctionName '" + string2 + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = computeFunction(CreatureObject.getSkillManager().getSkill(");
        stringBuilder.append(n3);
        stringBuilder.append("), ");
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
    protected boo c(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createSkillLevelTerm() SkillName is null.");
            return null;
        }
        int n3 = this.Xl.getType(string);
        if (n3 <= 0) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createSkillLevelTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = CreatureObject.getSkillManager().getEffectiveSkillLevel(");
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
            dkh.c(5, "SFGamelogicFunctionGenerator", "createSkillPropertyTerm() SkillName is null.");
            return null;
        }
        if (string2 == null) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createSkillPropertyTerm() PropertyName is null.");
            return null;
        }
        int n3 = this.Xl.getType(string);
        if (n3 <= 0) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createSkillPropertyTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        int n4 = arc.cz(string2);
        if (n4 <= 0) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createSkillPropertyTerm() PropertyName '" + string2 + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = CreatureObject.getSkillManager().getSkillProperty(");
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
    protected boo bS(int n2) {
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = getSkillTreeProperty(SkillType);\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo d(int n2, String string) {
        SFSkillFunctionConstants$SpecialCheckTypes sFSkillFunctionConstants$SpecialCheckTypes = SFSkillFunctionConstants$SpecialCheckTypes.getSpecialCheckType(string);
        if (sFSkillFunctionConstants$SpecialCheckTypes == null) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createSpecialCheckTerm() SpecialCheckName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = ");
        stringBuilder.append("getSpecialCheckValue(CreatureObject, SpecialCheckTypes.");
        stringBuilder.append(sFSkillFunctionConstants$SpecialCheckTypes.name());
        stringBuilder.append(");\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    @Override
    protected boo e(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createWeaponInfoTerm() PropertyName is null.");
            return null;
        }
        int n3 = nc.ai(string);
        if (n3 <= 0) {
            dkh.c(5, "SFGamelogicFunctionGenerator", "createWeaponInfoTerm() PropertyName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = ");
        stringBuilder.append("getWeaponInfoPropertyValue(CreatureObject, ");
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
        printWriter.print(this.ov("Class_Compute_1"));
        lry lry2 = null;
        int n3 = list.size();
        for (n2 = 0; n2 < n3; ++n2) {
            lry2 = (lry)list.get(n2);
            if (!lry2.cqD()) continue;
            printWriter.println(this.a("Function_Case_Compute_1", new int[]{0, 2}, new int[]{lry2.getFunctionType(), n2}));
        }
        printWriter.print(this.ov("Class_Compute_2"));
        n3 = list.size();
        for (n2 = 0; n2 < n3; ++n2) {
            lry2 = (lry)list.get(n2);
            if (lry2.cqD()) continue;
            printWriter.println(this.a("Function_Case_Compute_2", new int[]{0, 2}, new int[]{lry2.getFunctionType(), n2}));
        }
        printWriter.print(this.ov("Class_Compute_2_End"));
        n3 = list.size();
        for (n2 = 0; n2 < n3; ++n2) {
            lry2 = (lry)list.get(n2);
            printWriter.println(this.a(lry2, n2));
        }
        printWriter.print(this.ov("Class_End"));
    }

    protected String a(lry lry2, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n    /**\n     * Computes function '");
        stringBuilder.append(lry2.getFunctionName());
        stringBuilder.append("'.\n     */\n    private static float computeFunction");
        stringBuilder.append(n2);
        if (lry2.cqD()) {
            stringBuilder.append("()\n    {\n");
        } else {
            stringBuilder.append("(SFCreatureObject CreatureObject, int SkillType)\n    {\n");
        }
        boo boo2 = null;
        int n3 = lry2.aRi().size();
        for (int i2 = 0; i2 < n3; ++i2) {
            boo2 = (boo)lry2.aRi().get(i2);
            stringBuilder.append(boo2.Ud());
        }
        stringBuilder.append("        float Result = ");
        stringBuilder.append(lry2.aRh());
        stringBuilder.append(";\n");
        stringBuilder.append("        if (SFSpeneConfig.DEBUG && showDebug(");
        stringBuilder.append(lry2.getFunctionType());
        stringBuilder.append("))\n        {\n");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("            SFOut.print(SFOut.DEBUG, \"SFGamelogicFunction\", \"computeFunction");
        stringBuilder2.append(n2);
        stringBuilder2.append("(");
        String string = stringBuilder2.toString();
        if (lry2.aRj() != null) {
            int n4 = lry2.aRj().size();
            for (int i3 = 0; i3 < n4; ++i3) {
                boo2 = (boo)lry2.aRj().get(i3);
                if (boo2.Ub() != 2) continue;
                stringBuilder.append(string);
                stringBuilder.append(boo2.Uc());
                stringBuilder.append(") ");
                stringBuilder.append(boo2.Ud());
                stringBuilder.append("\");\n");
            }
        }
        stringBuilder.append(string);
        stringBuilder.append(lry2.getFunctionName());
        stringBuilder.append(") ");
        stringBuilder.append(lry2.auj());
        stringBuilder.append("\");\n");
        stringBuilder.append(string);
        stringBuilder.append(lry2.getFunctionName());
        stringBuilder.append(") ");
        stringBuilder.append("Result = \" + Result);\n");
        stringBuilder.append("        }\n");
        stringBuilder.append("        return Result;\n    }");
        return stringBuilder.toString();
    }
}

