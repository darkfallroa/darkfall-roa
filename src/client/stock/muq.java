// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.PrintWriter;
import java.util.List;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants$SpecialCheckTypes;
import spenefett.util.SFDarkfallConfig;

public class muq
extends mum {
    public muq() {
        this.rqw();
    }

    public static void main(String[] stringArray) {
        SFDarkfallConfig.bpmh = 20;
        muq.rqm();
        bnii = "SFGamelogicFunction";
        bnih = "spenefett.tools.generator.SFGamelogicFunctionGenerator";
        bnij = SFDarkfallConfig.bprh + "xml-files/server/gamelogicinfo/GamelogicFunctions.xml";
        bnik = SFDarkfallConfig.bprh + "xml-files/server/gamelogicinfo/GamelogicFunctionsOut.java";
        muq.abv(stringArray);
        nhv.aav(2, "SFGamelogicFunctionGenerator", "main() Starting gamelogicfunctiongenerator..");
        muq muq2 = new muq();
        muq2.aah(bnij, bnik, bnil);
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
        String string = "gamelogicfunction_code_blocks.txt";
        this.bnf(SFDarkfallConfig.bprh + "xml-files/server/gamelogicinfo/" + string);
    }

    @Override
    protected mul amo(Node node) {
        Node node2 = lrq.aad("SFFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("FunctionName is invalid.");
        }
        int n = cqs.aog(string);
        if (n <= 0) {
            throw new aci("FunctionName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFFunctionContent", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("FunctionContent is invalid.");
        }
        node2 = lrq.aad("SFSimpleFunction", node);
        boolean bl = lrq.abf(node2);
        try {
            return this.aac(n, string2, bl);
        }
        catch (acf acf2) {
            throw new aci("Code for gamelogicfunction '" + string + "' could not be generated.", acf2);
        }
    }

    protected mul aac(int n, String string, boolean bl) {
        mup mup2 = new mup();
        mup2.aor(n);
        mup2.bog(bl);
        this.rqp();
        this.bnig = n;
        this.aaa(string, mup2);
        return mup2;
    }

    @Override
    protected muo abj(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createAttributeTerm() AttributeName is null.");
            return null;
        }
        int n2 = SFAttributeTypes.ace(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createAttributeTerm() AttributeName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = CreatureObject.getAttributeManager().getFloatAttributeValue(");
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
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createSkillFunctionTerm() SkillName is null.");
            return null;
        }
        if (string2 == null) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createSkillFunctionTerm() SkillFunctionName is null.");
            return null;
        }
        int n2 = this.kps.arm(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createSkillFunctionTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        int n3 = cqs.aog(string2);
        if (n3 <= 0) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createSkillFunctionTerm() SkillFunctionName '" + string2 + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = computeFunction(CreatureObject.getSkillManager().getSkill(");
        stringBuilder.append(n2);
        stringBuilder.append("), ");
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
    protected muo abs(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createSkillLevelTerm() SkillName is null.");
            return null;
        }
        int n2 = this.kps.arm(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createSkillLevelTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = CreatureObject.getSkillManager().getEffectiveSkillLevel(");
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
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createSkillPropertyTerm() SkillName is null.");
            return null;
        }
        if (string2 == null) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createSkillPropertyTerm() PropertyName is null.");
            return null;
        }
        int n2 = this.kps.arm(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createSkillPropertyTerm() SkillName '" + string + "' is invalid.");
            return null;
        }
        int n3 = SFSkillConstants.aqt(string2);
        if (n3 <= 0) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createSkillPropertyTerm() PropertyName '" + string2 + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = CreatureObject.getSkillManager().getSkillProperty(");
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
    protected muo dvc(int n) {
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = getSkillTreeProperty(SkillType);\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo abt(int n, String string) {
        SFSkillFunctionConstants$SpecialCheckTypes sFSkillFunctionConstants$SpecialCheckTypes = SFSkillFunctionConstants$SpecialCheckTypes.getSpecialCheckType(string);
        if (sFSkillFunctionConstants$SpecialCheckTypes == null) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createSpecialCheckTerm() SpecialCheckName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = ");
        stringBuilder.append("getSpecialCheckValue(CreatureObject, SpecialCheckTypes.");
        stringBuilder.append(sFSkillFunctionConstants$SpecialCheckTypes.name());
        stringBuilder.append(");\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    @Override
    protected muo abu(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createWeaponInfoTerm() PropertyName is null.");
            return null;
        }
        int n2 = SFAttributeTypes.ace(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFGamelogicFunctionGenerator", "createWeaponInfoTerm() PropertyName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = ");
        stringBuilder.append("getWeaponInfoPropertyValue(CreatureObject, ");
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
        printWriter.print(this.bnh("Class_Compute_1"));
        mup mup2 = null;
        int n2 = list.size();
        for (n = 0; n < n2; ++n) {
            mup2 = (mup)list.get(n);
            if (!mup2.rqv()) continue;
            printWriter.println(this.aaa("Function_Case_Compute_1", new int[]{0, 2}, new int[]{mup2.chz(), n}));
        }
        printWriter.print(this.bnh("Class_Compute_2"));
        n2 = list.size();
        for (n = 0; n < n2; ++n) {
            mup2 = (mup)list.get(n);
            if (mup2.rqv()) continue;
            printWriter.println(this.aaa("Function_Case_Compute_2", new int[]{0, 2}, new int[]{mup2.chz(), n}));
        }
        printWriter.print(this.bnh("Class_Compute_2_End"));
        n2 = list.size();
        for (n = 0; n < n2; ++n) {
            mup2 = (mup)list.get(n);
            printWriter.println(this.aaa(mup2, n));
        }
        printWriter.print(this.bnh("Class_End"));
    }

    protected String aaa(mup mup2, int n) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n    /**\n     * Computes function '");
        stringBuilder.append(mup2.cia());
        stringBuilder.append("'.\n     */\n    private static float computeFunction");
        stringBuilder.append(n);
        if (mup2.rqv()) {
            stringBuilder.append("()\n    {\n");
        } else {
            stringBuilder.append("(SFCreatureObject CreatureObject, int SkillType)\n    {\n");
        }
        muo muo2 = null;
        int n2 = mup2.rqj().size();
        for (int i = 0; i < n2; ++i) {
            muo2 = (muo)mup2.rqj().get(i);
            stringBuilder.append(muo2.rqs());
        }
        stringBuilder.append("        float Result = ");
        stringBuilder.append(mup2.rqi());
        stringBuilder.append(";\n");
        stringBuilder.append("        if (SFSpeneConfig.DEBUG && showDebug(");
        stringBuilder.append(mup2.chz());
        stringBuilder.append("))\n        {\n");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("            SFOut.print(SFOut.DEBUG, \"SFGamelogicFunction\", \"computeFunction");
        stringBuilder2.append(n);
        stringBuilder2.append("(");
        String string = stringBuilder2.toString();
        if (mup2.rqk() != null) {
            int n3 = mup2.rqk().size();
            for (int i = 0; i < n3; ++i) {
                muo2 = (muo)mup2.rqk().get(i);
                if (muo2.rqq() != 2) continue;
                stringBuilder.append(string);
                stringBuilder.append(muo2.rqr());
                stringBuilder.append(") ");
                stringBuilder.append(muo2.rqs());
                stringBuilder.append("\");\n");
            }
        }
        stringBuilder.append(string);
        stringBuilder.append(mup2.cia());
        stringBuilder.append(") ");
        stringBuilder.append(mup2.lot());
        stringBuilder.append("\");\n");
        stringBuilder.append(string);
        stringBuilder.append(mup2.cia());
        stringBuilder.append(") ");
        stringBuilder.append("Result = \" + Result);\n");
        stringBuilder.append("        }\n");
        stringBuilder.append("        return Result;\n    }");
        return stringBuilder.toString();
    }
}

