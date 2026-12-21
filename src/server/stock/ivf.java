// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TimeStepListTypes;
import spenefett.util.SFOutSocket$OutSocketTypes;
import spenefett.util.jni.SFJNIUtils;

public class ivf {
    public static final String jiD = "[BEGIN: NAME=";
    public static final String jiE = "[END]";
    public static final String jiF = "PARAM";
    private int jiG = 1;
    protected int jiH = 0;
    protected static String jiI = null;
    protected static String jiJ = null;
    protected static String jiK = null;
    protected static String jiL = null;
    protected static boolean jiM = false;
    protected static boolean jiN = false;
    protected Map jiO = kvs.cgz();
    protected dux Xl = hsj.bvK();

    protected static final void y(String[] stringArray) {
        if (stringArray != null && stringArray.length > 0) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                if (stringArray[i2].equals("--help")) {
                    ivf.bKB();
                    System.exit(0);
                    continue;
                }
                if (stringArray[i2].equals("-rf")) {
                    jiK = stringArray[i2 + 1];
                    continue;
                }
                if (stringArray[i2].equals("-wf")) {
                    jiL = stringArray[i2 + 1];
                    continue;
                }
                if (stringArray[i2].equals("-write")) {
                    if (stringArray[i2 + 1].equals("true")) {
                        jiM = true;
                        continue;
                    }
                    if (stringArray[i2 + 1].equals("false")) {
                        jiM = false;
                        continue;
                    }
                    ivf.bKB();
                    System.exit(0);
                    continue;
                }
                if (!stringArray[i2].equals("-uselogview")) continue;
                if (stringArray[i2 + 1].equals("true")) {
                    jiN = true;
                    continue;
                }
                if (stringArray[i2 + 1].equals("false")) {
                    jiN = false;
                    continue;
                }
                ivf.bKB();
                System.exit(0);
            }
        }
        System.out.println("   ReadFilePath: '" + jiK + "'");
        if (jiM) {
            System.out.println("   WriteFilePath: '" + jiL + "'");
            System.out.println("   WriteToFile: " + jiM);
        }
        System.out.println("\n");
        if (jiN) {
            dkh.aqz().a(SFOutSocket$OutSocketTypes.FUNCTIONGENERATOR);
        }
    }

    protected final void bKz() {
        gwt gwt2 = new gwt();
        gwt2.ld("xml-files/gamelogicinfo/effecttree.xml");
        gwt2.lg("xml-files/gamelogicinfo/resourcetree.xml");
        gwt2.lh("xml-files/gamelogicinfo/skilltree.xml");
    }

    public static final void bKA() {
        hip.ieO = 20;
        String string = SFJNIUtils.getBasePath();
        if (!string.endsWith("\\")) {
            string = string + "/";
        }
        hip.igT = string + "dfdata" + "/";
        hip.igT = string + "dfdata" + "/";
        System.out.println(hip.igT);
    }

    private static final void bKB() {
        System.out.println(" Usage: java " + jiI);
        System.out.println("     -rf <filename of file to read>");
        System.out.println("     -wf <filename of file to write>");
        System.out.println("     -write [true | false] (whether to only read or both read and write)");
        System.out.println("     -uselogview [true | false] (whether to show the debugoutput in SFLogView)");
    }

    public final void g(String string, String string2, boolean bl2) {
        try {
            int n2;
            Document document = jqv.al(new jtz(string));
            jqv.c(document, new hhc(0, 1, 0));
            NodeList nodeList = document.getElementsByTagName(jiJ);
            if (nodeList.getLength() == 0) {
                dkh.c(5, "SFFunctionGenerator", "generateCode() No '" + jiJ + "' nodes found.");
                return;
            }
            List list = dzg.axY();
            ArrayList arrayList = kvs.Il(50);
            boolean bl3 = false;
            int n3 = nodeList.getLength();
            for (n2 = 0; n2 < n3; ++n2) {
                try {
                    fnb fnb2 = this.o(nodeList.item(n2));
                    if (fnb2 == null) {
                        dkh.c(5, "SFFunctionGenerator", "generateCode() FunctionCode is null for function " + n2);
                        bl3 = true;
                        continue;
                    }
                    if (arrayList.contains(fnb2)) {
                        dkh.c(5, "SFFunctionGenerator", "generateCode() Function " + n2 + " with name '" + fnb2.getFunctionName() + "' has already been added.");
                        continue;
                    }
                    arrayList.add(fnb2);
                    list.remove(fnb2.getFunctionName().toLowerCase());
                    continue;
                }
                catch (iyg iyg2) {
                    dkh.log("SFFunctionGenerator", iyg2);
                    bl3 = true;
                    if (!bl2) {
                        dkh.c(5, "SFFunctionGenerator", "generateCode() ......................");
                        continue;
                    }
                    return;
                }
            }
            if (this instanceof jin && !list.isEmpty()) {
                n3 = list.size();
                for (n2 = 0; n2 < n3; ++n2) {
                    dkh.c(5, "SFFunctionGenerator", "generateCode() Unused skillfunction: '" + (String)list.get(n2) + "'");
                }
            }
            if (bl3) {
                return;
            }
            Collections.sort(arrayList);
            dkh.c(2, "SFFunctionGenerator", "generateCode() Code generated successfully.");
            if (bl2) {
                this.g(arrayList, string2);
            }
        }
        catch (Exception exception) {
            dkh.log("SFFunctionGenerator", exception);
        }
    }

    protected fnb o(Node node) {
        dkh.c(5, "SFFunctionGenerator", "parseFunctionNode() Method not implemented.");
        return null;
    }

    protected final void a(String string, fnb fnb2) {
        StringTokenizer stringTokenizer = new StringTokenizer(string, "[]+-*/()", true);
        String string2 = null;
        int n2 = 0;
        block0: while (stringTokenizer.hasMoreTokens()) {
            String string3;
            string2 = stringTokenizer.nextToken().trim();
            if (string2.equals("")) continue;
            if (string2.equals("[")) {
                string3 = "";
                int n3 = 0;
                while (true) {
                    if ((string2 = stringTokenizer.nextToken().trim()).equals("")) {
                        continue;
                    }
                    if (string2.equals("[")) {
                        ++n3;
                    } else if (string2.equals("]")) {
                        if (n3 == 0) {
                            String string4 = this.b(string3, fnb2);
                            fnb2.jl(" " + string4);
                            fnb2.jm(" \" + " + string4 + " + \"");
                            continue block0;
                        }
                        --n3;
                    }
                    string3 = string3 + string2;
                    if (!stringTokenizer.hasMoreTokens()) break;
                }
                throw new fuc("Bracket is not closed.");
            }
            if (string2.equals("]")) {
                throw new fuc("Bracket is not opened.");
            }
            if (string2.equals("(")) {
                ++n2;
                fnb2.jl(" " + string2);
                fnb2.jm(" " + string2);
                continue;
            }
            if (string2.equals(")")) {
                if (--n2 < 0) {
                    throw new fuc("Too many closing parenthesis found.");
                }
                fnb2.jl(" " + string2);
                fnb2.jm(" " + string2);
                continue;
            }
            if (this.h(string2.charAt(0))) {
                string3 = this.oq(string2);
                if (string3 == null) {
                    throw new fuc("Invalid numbertoken found: '" + string2 + "'");
                }
                fnb2.jl(" " + string3);
                fnb2.jm(" " + string3);
                continue;
            }
            if (this.i(string2.charAt(0))) {
                fnb2.jl(" " + string2);
                fnb2.jm(" " + string2);
                continue;
            }
            fnb2.jl(" " + string2);
            fnb2.jm(" \" + " + string2 + " + \"");
        }
        if (n2 > 0) {
            throw new fuc("Too many opening parenthesis found.");
        }
        fnb2.jk(fnb2.aRh().trim());
        fnb2.gY(fnb2.auj().trim());
    }

    private String b(String string, fnb fnb2) {
        Object object;
        StringTokenizer stringTokenizer = new StringTokenizer(string, "[]+-*/()", true);
        String string2 = null;
        String string3 = "";
        block0: while (stringTokenizer.hasMoreTokens()) {
            string2 = stringTokenizer.nextToken().trim();
            if (string2.equals("")) continue;
            if (string2.equals("[")) {
                object = "";
                int n2 = 0;
                while (true) {
                    if ((string2 = stringTokenizer.nextToken().trim()).equals("")) {
                        continue;
                    }
                    if (string2.equals("[")) {
                        ++n2;
                    } else if (string2.equals("]")) {
                        if (n2 == 0) {
                            String string4 = this.os(string);
                            if (!agx.bW(string4)) {
                                throw new fuc("Keyword '" + string4 + "' does not permit subexpressions.");
                            }
                            String string5 = this.b((String)object, fnb2);
                            string3 = string3 + string5;
                            continue block0;
                        }
                        --n2;
                    }
                    object = (String)object + string2;
                    if (!stringTokenizer.hasMoreTokens()) break;
                }
                throw new fuc("Bracket is not closed.");
            }
            if (string2.equals("]")) {
                throw new fuc("Bracket is not opened.");
            }
            if (this.h(string2.charAt(0))) {
                object = this.oq(string2);
                if (object == null) {
                    throw new fuc("Invalid numbertoken found: '" + string2 + "'");
                }
                string3 = string3 + string2;
                continue;
            }
            string3 = string3 + string2;
        }
        object = this.a(string3, this.bKC(), fnb2);
        if (object == null) {
            throw new fuc("Special token could not be parsed.");
        }
        fnb2.b((boo)object);
        return ((boo)object).Uc();
    }

    protected final String oq(String string) {
        if (string.indexOf(46) == -1) {
            if (string.endsWith("f")) {
                return string.replaceAll("f", ".0f");
            }
            return string + ".0f";
        }
        if (string.endsWith(".f")) {
            return string.replaceAll(".f", ".0f");
        }
        if (!string.endsWith("f")) {
            if (string.indexOf(46) == string.length() - 1) {
                return string + "0f";
            }
            return string + "f";
        }
        return string;
    }

    private final void or(String string) {
        int n2 = 0;
        int n3 = 0;
        StringTokenizer stringTokenizer = new StringTokenizer(string, "()[]", true);
        String string2 = null;
        while (stringTokenizer.hasMoreTokens()) {
            string2 = stringTokenizer.nextToken().trim();
            if (string2.equals("")) continue;
            if (string2.equals("(")) {
                ++n2;
                continue;
            }
            if (string2.equals(")")) {
                --n2;
                continue;
            }
            if (string2.equals("[")) {
                ++n3;
                continue;
            }
            if (!string2.equals("]")) continue;
            --n3;
        }
        if (n2 > 0) {
            throw new fwd("There is " + n2 + " too many open parenthesis.");
        }
        if (n2 < 0) {
            throw new fwd("There is " + -1 * n2 + " too many closed parenthesis.");
        }
        if (n3 > 0) {
            throw new fwd("There is " + n3 + " too many open brackets.");
        }
        if (n3 < 0) {
            throw new fwd("There is " + -1 * n3 + " too many closed brackets.");
        }
    }

    private final int bKC() {
        int n2 = this.jiG++;
        return n2;
    }

    private final String os(String string) {
        int n2 = string.indexOf(58);
        if (n2 < 0) {
            return string.trim();
        }
        String string2 = string.substring(0, n2);
        return string2.trim();
    }

    protected final boolean h(char c2) {
        return Character.isDigit(c2);
    }

    protected final boolean i(char c2) {
        switch (c2) {
            case '*': 
            case '+': 
            case '-': 
            case '/': {
                return true;
            }
        }
        return false;
    }

    protected final boo a(String string, int n2, fnb fnb2) {
        StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
        String string2 = null;
        if (stringTokenizer.countTokens() == 1) {
            string2 = stringTokenizer.nextToken().trim();
            if (string2.equals("GSL")) {
                return this.DV(n2);
            }
            if (string2.equals("PG")) {
                return this.DW(n2);
            }
            if (string2.equals("PGV")) {
                return this.DX(n2);
            }
            if (string2.equals("STP")) {
                return this.bS(n2);
            }
            dkh.c(5, "SFFunctionGenerator", "parseSpecialToken(1 token) Invalid reserved word found: '" + string2 + "'");
            return null;
        }
        if (stringTokenizer.countTokens() == 2) {
            string2 = stringTokenizer.nextToken().trim();
            if (string2.equals("A")) {
                return this.b(n2, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("CRAFTING")) {
                return this.I(n2, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("EXT")) {
                return this.J(n2, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("GRSE")) {
                return this.K(n2, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("GRSL")) {
                return this.L(n2, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("GSF")) {
                return this.M(n2, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("GSP")) {
                return this.N(n2, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("GC")) {
                return this.O(n2, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("IF")) {
                return this.a(n2, stringTokenizer.nextToken().trim(), fnb2);
            }
            if (string2.equals("SE")) {
                return this.P(n2, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("SL")) {
                return this.c(n2, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("SC")) {
                return this.d(n2, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("WI")) {
                return this.e(n2, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("WIC")) {
                return this.Q(n2, stringTokenizer.nextToken().trim());
            }
            dkh.c(5, "SFFunctionGenerator", "parseSpecialToken(2 tokens) Invalid reserved word found: '" + string2 + "'");
            return null;
        }
        if (stringTokenizer.countTokens() == 3) {
            string2 = stringTokenizer.nextToken().trim();
            if (string2.equals("CSC")) {
                return this.a(n2, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim(), fnb2);
            }
            if (string2.equals("GRSP")) {
                return this.g(n2, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim());
            }
            if (string2.equals("MAX")) {
                return this.b(n2, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim(), fnb2);
            }
            if (string2.equals("MIN")) {
                return this.c(n2, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim(), fnb2);
            }
            if (string2.equals("SF")) {
                return this.a(n2, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim());
            }
            if (string2.equals("SP")) {
                return this.b(n2, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim());
            }
            if (string2.equals("TS")) {
                return this.d(n2, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim(), fnb2);
            }
            dkh.c(5, "SFFunctionGenerator", "parseSpecialToken(3 tokens) Invalid reserved word found: '" + string2 + "'");
            return null;
        }
        dkh.c(5, "SFFunctionGenerator", "parseSpecialToken() Specialtoken could not be parsed. Invalid number of subtokens.");
        return null;
    }

    protected final void bKD() {
        this.jiG = 1;
    }

    protected boo b(int n2, String string) {
        dkh.c(5, "SFFunctionGenerator", "createAttributeTerm() Method not implemented.");
        return null;
    }

    protected boo a(int n2, String string, String string2, fnb fnb2) {
        dkh.c(5, "SFFunctionGenerator", "createConditionalSkillCheckTerm() Method not implemented.");
        return null;
    }

    protected boo I(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFFunctionGenerator", "createCraftingTerm() CraftingPropertyName is null.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        if (string.equalsIgnoreCase("CraftingSkillLevel")) {
            stringBuilder.append(" = getCraftingSkillLevel(Skill); // '");
            stringBuilder.append("CraftingSkillLevel");
            stringBuilder.append("'\n");
        } else if (string.equalsIgnoreCase("RecipeDifficulty")) {
            stringBuilder.append(" = getCraftingRecipeDifficulty(Skill); // '");
            stringBuilder.append("RecipeDifficulty");
            stringBuilder.append("'\n");
        } else if (string.equalsIgnoreCase("RecipeDurationMultiplier")) {
            stringBuilder.append(" = getCraftingRecipeDurationMultiplier(Skill); // '");
            stringBuilder.append("RecipeDurationMultiplier");
            stringBuilder.append("'\n");
        } else {
            dkh.c(5, "SFFunctionGenerator", "createCraftingTerm() Invalid CraftingPropertyName provided: '" + string + "'");
            return null;
        }
        boo2.eh(stringBuilder.toString());
        boo boo3 = new boo();
        boo3.iJ(1);
        boo3.eg("Term" + n2);
        stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo3.Uc());
        if (string.equalsIgnoreCase("CraftingSkillLevel")) {
            stringBuilder.append(" = getCraftingSkillLevel(Skill, Recipe); // '");
            stringBuilder.append("CraftingSkillLevel");
            stringBuilder.append("'\n");
        } else if (string.equalsIgnoreCase("RecipeDifficulty")) {
            stringBuilder.append(" = Recipe.getDifficulty(); // '");
            stringBuilder.append("RecipeDifficulty");
            stringBuilder.append("'\n");
        } else if (string.equalsIgnoreCase("RecipeDurationMultiplier")) {
            stringBuilder.append(" = Recipe.getDurationMultiplier(); // '");
            stringBuilder.append("RecipeDurationMultiplier");
            stringBuilder.append("'\n");
        } else {
            dkh.c(5, "SFFunctionGenerator", "createCraftingTerm() Invalid CraftingPropertyName provided: '" + string + "'");
            return null;
        }
        boo3.eh(stringBuilder.toString());
        boo2.a(boo3);
        return boo2;
    }

    protected boo J(int n2, String string) {
        dkh.c(5, "SFFunctionGenerator", "createExtensionTerm() Method not implemented.");
        return null;
    }

    protected boo K(int n2, String string) {
        dkh.c(5, "SFFunctionGenerator", "createGeneralRelatedSkillExistenceTerm() Method not implemented.");
        return null;
    }

    protected boo L(int n2, String string) {
        dkh.c(5, "SFFunctionGenerator", "createGeneralRelatedSkillLevelTerm() Method not implemented.");
        return null;
    }

    protected boo g(int n2, String string, String string2) {
        dkh.c(5, "SFFunctionGenerator", "createGeneralRelatedSkillPropertyTerm() Method not implemented.");
        return null;
    }

    protected boo M(int n2, String string) {
        dkh.c(5, "SFFunctionGenerator", "createGeneralSkillFunctionTerm() Method not implemented.");
        return null;
    }

    protected boo DV(int n2) {
        dkh.c(5, "SFFunctionGenerator", "createGeneralSkillLevelTerm() Method not implemented.");
        return null;
    }

    protected boo N(int n2, String string) {
        dkh.c(5, "SFFunctionGenerator", "createGeneralSkillPropertyTerm() Method not implemented.");
        return null;
    }

    protected final boo O(int n2, String string) {
        if (string == null) {
            dkh.c(5, "SFFunctionGenerator", "createGlobalConstantTerm() ConstantName is null.");
            return null;
        }
        int n3 = arc.cA(string);
        if (n3 <= 0) {
            dkh.c(5, "SFFunctionGenerator", "createGlobalConstantTerm() ConstantName '" + string + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = SFSkillConstants.getGlobalConstantValue(");
        stringBuilder.append(n3);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    protected final boo a(int n2, String string, fnb fnb2) {
        if (string == null) {
            dkh.c(5, "SFFunctionGenerator", "createInternalFunctionTerm() ExpressionString is null.");
            return null;
        }
        if (fnb2 == null) {
            dkh.c(5, "SFFunctionGenerator", "createInternalFunctionTerm() FunctionCode is null.");
            return null;
        }
        fnb fnb3 = null;
        try {
            fnb3 = new fnb();
            fnb3.pA(fnb2.getFunctionType());
            this.a(string, fnb3);
        }
        catch (iyg iyg2) {
            dkh.c(5, "SFFunctionGenerator", "createInternalFunctionTerm() ExpressionString could not be parsed.");
            dkh.log("SFFunctionGenerator", iyg2);
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(2);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = ");
        stringBuilder.append(fnb3.aRh());
        stringBuilder.append("; // 'Internal function'\n");
        boo2.eh(stringBuilder.toString());
        boo boo3 = new boo();
        boo3.iJ(2);
        boo3.eg(boo2.Uc() + " (IF)");
        boo3.eh(fnb3.auj());
        fnb2.c(boo3);
        return boo2;
    }

    protected final boo b(int n2, String string, String string2, fnb fnb2) {
        if (string == null) {
            dkh.c(5, "SFFunctionGenerator", "createMaxValueTerm() ExpressionString1 is null.");
            return null;
        }
        if (string2 == null) {
            dkh.c(5, "SFFunctionGenerator", "createMaxValueTerm() ExpressionString2 is null.");
            return null;
        }
        if (fnb2 == null) {
            dkh.c(5, "SFFunctionGenerator", "createMaxValueTerm() FunctionCode is null.");
            return null;
        }
        fnb fnb3 = null;
        try {
            fnb3 = new fnb();
            fnb3.pA(fnb2.getFunctionType());
            this.a(string, fnb3);
        }
        catch (iyg iyg2) {
            dkh.c(5, "SFFunctionGenerator", "createMaxValueTerm() ExpressionString1 could not be parsed.");
            dkh.log("SFFunctionGenerator", iyg2);
            return null;
        }
        fnb fnb4 = null;
        try {
            fnb4 = new fnb();
            fnb4.pA(fnb2.getFunctionType());
            this.a(string2, fnb4);
        }
        catch (iyg iyg3) {
            dkh.c(5, "SFFunctionGenerator", "createMaxValueTerm() ExpressionString2 could not be parsed.");
            dkh.log("SFFunctionGenerator", iyg3);
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(2);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = getMaxValue(");
        stringBuilder.append(fnb3.aRh());
        stringBuilder.append(", ");
        stringBuilder.append(fnb4.aRh());
        stringBuilder.append(", showDebug(");
        stringBuilder.append(this.jiH);
        stringBuilder.append(")); // 'Maximum value'\n");
        boo2.eh(stringBuilder.toString());
        boo boo3 = new boo();
        boo3.iJ(2);
        boo3.eg(boo2.Uc() + " (MAX)");
        stringBuilder.setLength(0);
        stringBuilder.append("Maximum(\" + ");
        stringBuilder.append(fnb3.aRh());
        stringBuilder.append(" + \", \" + ");
        stringBuilder.append(fnb4.aRh());
        stringBuilder.append(" + \")");
        boo3.eh(stringBuilder.toString());
        fnb2.c(boo3);
        return boo2;
    }

    protected final boo c(int n2, String string, String string2, fnb fnb2) {
        if (string == null) {
            dkh.c(5, "SFFunctionGenerator", "createMinValueTerm() ExpressionString1 is null.");
            return null;
        }
        if (string2 == null) {
            dkh.c(5, "SFFunctionGenerator", "createMinValueTerm() ExpressionString2 is null.");
            return null;
        }
        if (fnb2 == null) {
            dkh.c(5, "SFFunctionGenerator", "createMinValueTerm() FunctionCode is null.");
            return null;
        }
        fnb fnb3 = null;
        try {
            fnb3 = new fnb();
            fnb3.pA(fnb2.getFunctionType());
            this.a(string, fnb3);
        }
        catch (iyg iyg2) {
            dkh.c(5, "SFFunctionGenerator", "createMinValueTerm() ExpressionString1 could not be parsed.");
            dkh.log("SFFunctionGenerator", iyg2);
            return null;
        }
        fnb fnb4 = null;
        try {
            fnb4 = new fnb();
            fnb4.pA(fnb2.getFunctionType());
            this.a(string2, fnb4);
        }
        catch (iyg iyg3) {
            dkh.c(5, "SFFunctionGenerator", "createMinValueTerm() ExpressionString2 could not be parsed.");
            dkh.log("SFFunctionGenerator", iyg3);
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(2);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = getMinValue(");
        stringBuilder.append(fnb3.aRh());
        stringBuilder.append(", ");
        stringBuilder.append(fnb4.aRh());
        stringBuilder.append(", showDebug(");
        stringBuilder.append(this.jiH);
        stringBuilder.append(")); // 'Minimum value'\n");
        boo2.eh(stringBuilder.toString());
        boo boo3 = new boo();
        boo3.iJ(2);
        boo3.eg(boo2.Uc() + " (MIN)");
        stringBuilder.setLength(0);
        stringBuilder.append("Minimum(\" + ");
        stringBuilder.append(fnb3.aRh());
        stringBuilder.append(" + \", \" + ");
        stringBuilder.append(fnb4.aRh());
        stringBuilder.append(" + \")");
        boo3.eh(stringBuilder.toString());
        fnb2.c(boo3);
        return boo2;
    }

    protected boo DW(int n2) {
        dkh.c(5, "SFFunctionGenerator", "createGeneralSkillLevelTerm() Method not implemented.");
        return null;
    }

    protected boo DX(int n2) {
        dkh.c(5, "SFFunctionGenerator", "createPowerGroupValueTerm() Method not implemented.");
        return null;
    }

    protected boo P(int n2, String string) {
        dkh.c(5, "SFFunctionGenerator", "createSkillExistenceTerm() Method not implemented.");
        return null;
    }

    protected boo a(int n2, String string, String string2) {
        dkh.c(5, "SFFunctionGenerator", "createSkillFunctionTerm() Method not implemented.");
        return null;
    }

    protected boo c(int n2, String string) {
        dkh.c(5, "SFFunctionGenerator", "createSkillLevelTerm() Method not implemented.");
        return null;
    }

    protected boo b(int n2, String string, String string2) {
        dkh.c(5, "SFFunctionGenerator", "createSkillPropertyTerm() Method not implemented.");
        return null;
    }

    protected boo bS(int n2) {
        dkh.c(5, "SFFunctionGenerator", "createSkillTreeProperty() Method not implemented.");
        return null;
    }

    protected final boo d(int n2, String string, String string2, fnb fnb2) {
        if (string == null) {
            dkh.c(5, "SFFunctionGenerator", "createTimeStepTerm() TimeStepListName is null.");
            return null;
        }
        if (string2 == null) {
            dkh.c(5, "SFFunctionGenerator", "createTimeStepTerm() SkillFunctionName is null.");
            return null;
        }
        SFSkillConstants$TimeStepListTypes sFSkillConstants$TimeStepListTypes = SFSkillConstants$TimeStepListTypes.getTimeStepListType(string);
        if (sFSkillConstants$TimeStepListTypes == null) {
            dkh.c(5, "SFFunctionGenerator", "createTimeStepTerm() TimeStepListName '" + string + "' is invalid.");
            return null;
        }
        int n3 = dzg.hG(string2);
        if (n3 <= 0) {
            dkh.c(5, "SFFunctionGenerator", "createTimeStepTerm() SkillFunctionName '" + string2 + "' is invalid.");
            return null;
        }
        boo boo2 = new boo();
        boo2.iJ(1);
        boo2.eg("Term" + n2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(boo2.Uc());
        stringBuilder.append(" = getTimeStepValue(Skill, ");
        stringBuilder.append(n3);
        stringBuilder.append(", TimeStepListTypes.");
        stringBuilder.append((Object)sFSkillConstants$TimeStepListTypes);
        stringBuilder.append(", showDebug(");
        stringBuilder.append(this.jiH);
        stringBuilder.append(")); // '");
        stringBuilder.append(string2);
        stringBuilder.append("', '");
        stringBuilder.append(sFSkillConstants$TimeStepListTypes.name());
        stringBuilder.append("'\n");
        boo2.eh(stringBuilder.toString());
        return boo2;
    }

    protected boo d(int n2, String string) {
        dkh.c(5, "SFFunctionGenerator", "createSpecialCheckTerm() Method not implemented.");
        return null;
    }

    protected boo e(int n2, String string) {
        dkh.c(5, "SFFunctionGenerator", "createWeaponInfoTerm() Method not implemented.");
        return null;
    }

    protected boo Q(int n2, String string) {
        dkh.c(5, "SFFunctionGenerator", "createWeaponInfoCacheTerm() Method not implemented.");
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected final void ot(String string) {
        InputStreamReader inputStreamReader = null;
        BufferedReader bufferedReader = null;
        try {
            jtz jtz2 = new jtz(string);
            inputStreamReader = new FileReader(jtz2);
            bufferedReader = new BufferedReader(inputStreamReader);
            String string2 = bufferedReader.readLine();
            if (string2 == null) {
                dkh.c(5, "SFFunctionGenerator", "loadCodeBlocks() CodeLine is null");
                assert (false);
                return;
            }
            int n2 = 1;
            int n3 = 2;
            int n4 = n2;
            boolean bl2 = false;
            String string3 = null;
            List list = null;
            while (!bl2) {
                if (!string2.startsWith("#")) {
                    if (n4 == n2) {
                        if (string2.startsWith(jiD)) {
                            n4 = n3;
                            string3 = string2.substring(13, string2.length() - 1);
                            list = kvs.Il(10);
                        }
                    } else if (n4 == n3) {
                        if (string2.startsWith(jiE)) {
                            n4 = n2;
                            this.jiO.put(string3, list);
                        } else {
                            list.add(string2);
                        }
                    }
                }
                if ((string2 = bufferedReader.readLine()) != null) continue;
                bl2 = true;
                assert (n4 == n2);
            }
            bufferedReader.close();
        }
        catch (Exception exception) {
            dkh.log("SFFunctionGenerator", exception);
        }
        finally {
            if (inputStreamReader != null) {
                try {
                    inputStreamReader.close();
                }
                catch (IOException iOException) {}
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                }
                catch (IOException iOException) {}
            }
        }
    }

    private PrintWriter ou(String string) {
        PrintWriter printWriter = new PrintWriter(new FileWriter(new jtz(string)));
        return printWriter;
    }

    private void g(List list, String string) {
        try {
            PrintWriter printWriter = this.ou(string);
            this.a(list, printWriter);
            printWriter.close();
            dkh.c(2, "SFFunctionGenerator", "writeToFile() Code was successfully written to file.");
        }
        catch (IOException iOException) {
            dkh.log("SFFunctionGenerator", iOException);
        }
    }

    protected void a(List list, PrintWriter printWriter) {
        dkh.c(5, "SFFunctionGenerator", "writeToFile() Method not implemented.");
    }

    protected final String ov(String string) {
        if (string == null) {
            dkh.c(5, "SFFunctionGenerator", "getCodeBlock() CodeBlockName is null.");
            return null;
        }
        List list = (List)this.jiO.get(string);
        if (list == null) {
            dkh.c(5, "SFFunctionGenerator", "getCodeBlock() CodeBlockName '" + string + "' is invalid.");
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            stringBuilder.append((String)list.get(i2));
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }

    protected final String a(String string, int[] nArray, int[] nArray2) {
        if (string == null) {
            dkh.c(5, "SFFunctionGenerator", "getCodeBlock() CodeBlockName is null.");
            return null;
        }
        List list = (List)this.jiO.get(string);
        if (list == null) {
            dkh.c(5, "SFFunctionGenerator", "getCodeBlock() CodeBlockName '" + string + "' is invalid.");
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = 0;
        String string2 = jiF + n2;
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            String string3 = (String)list.get(i2);
            if (i2 == nArray[n2]) {
                string3 = string3.replaceAll(string2, new Integer(nArray2[n2]).toString());
                if (n2 < nArray.length - 1) {
                    string2 = jiF + ++n2;
                }
            }
            stringBuilder.append(string3);
            if (i2 >= list.size() - 1) continue;
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }
}

