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
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TimeStepListTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFOutSocket$OutSocketTypes;
import spenefett.util.jni.SFJNIUtils;

public class mum {
    public static final String bnic = "[BEGIN: NAME=";
    public static final String bnid = "[END]";
    public static final String bnie = "PARAM";
    private int bnif = 1;
    protected int bnig = 0;
    protected static String bnih = null;
    protected static String bnii = null;
    protected static String bnij = null;
    protected static String bnik = null;
    protected static boolean bnil = false;
    protected static boolean bnim = false;
    protected Map bnin = ner.rzk();
    protected SFListItemTree kps = SFGamelogicInfo.sbz();

    protected static final void abv(String[] stringArray) {
        if (stringArray != null && stringArray.length > 0) {
            for (int i = 0; i < stringArray.length; ++i) {
                if (stringArray[i].equals("--help")) {
                    mum.rqn();
                    System.exit(0);
                    continue;
                }
                if (stringArray[i].equals("-rf")) {
                    bnij = stringArray[i + 1];
                    continue;
                }
                if (stringArray[i].equals("-wf")) {
                    bnik = stringArray[i + 1];
                    continue;
                }
                if (stringArray[i].equals("-write")) {
                    if (stringArray[i + 1].equals("true")) {
                        bnil = true;
                        continue;
                    }
                    if (stringArray[i + 1].equals("false")) {
                        bnil = false;
                        continue;
                    }
                    mum.rqn();
                    System.exit(0);
                    continue;
                }
                if (!stringArray[i].equals("-uselogview")) continue;
                if (stringArray[i + 1].equals("true")) {
                    bnim = true;
                    continue;
                }
                if (stringArray[i + 1].equals("false")) {
                    bnim = false;
                    continue;
                }
                mum.rqn();
                System.exit(0);
            }
        }
        System.out.println("   ReadFilePath: '" + bnij + "'");
        if (bnil) {
            System.out.println("   WriteFilePath: '" + bnik + "'");
            System.out.println("   WriteToFile: " + bnil);
        }
        System.out.println("\n");
        if (bnim) {
            nhv.sgx().aaa(SFOutSocket$OutSocketTypes.FUNCTIONGENERATOR);
        }
    }

    protected final void rql() {
        lsm lsm2 = new lsm();
        lsm2.bgm("xml-files/gamelogicinfo/effecttree.xml");
        lsm2.bgp("xml-files/gamelogicinfo/resourcetree.xml");
        lsm2.bgq("xml-files/gamelogicinfo/skilltree.xml");
    }

    public static final void rqm() {
        SFDarkfallConfig.bpmh = 20;
        Object object = SFJNIUtils.getBasePath();
        if (!((String)object).endsWith("\\")) {
            object = (String)object + "/";
        }
        SFDarkfallConfig.bprh = (String)object + "dfdata/";
        SFDarkfallConfig.bprh = (String)object + "dfdata/";
        System.out.println(SFDarkfallConfig.bprh);
    }

    private static final void rqn() {
        System.out.println(" Usage: java " + bnih);
        System.out.println("     -rf <filename of file to read>");
        System.out.println("     -wf <filename of file to write>");
        System.out.println("     -write [true | false] (whether to only read or both read and write)");
        System.out.println("     -uselogview [true | false] (whether to show the debugoutput in SFLogView)");
    }

    public final void aah(String string, String string2, boolean bl) {
        try {
            int n;
            Document document = lrq.aan(new lqo(string));
            lrq.aaa(document, new nmk(0, 1, 0));
            NodeList nodeList = document.getElementsByTagName(bnii);
            if (nodeList.getLength() == 0) {
                nhv.aav(5, "SFFunctionGenerator", "generateCode() No '" + bnii + "' nodes found.");
                return;
            }
            List list = SFSkillFunctionConstants.iqh();
            ArrayList arrayList = ner.dwb(50);
            boolean bl2 = false;
            int n2 = nodeList.getLength();
            for (n = 0; n < n2; ++n) {
                try {
                    mul mul2 = this.amo(nodeList.item(n));
                    if (mul2 == null) {
                        nhv.aav(5, "SFFunctionGenerator", "generateCode() FunctionCode is null for function " + n);
                        bl2 = true;
                        continue;
                    }
                    if (arrayList.contains(mul2)) {
                        nhv.aav(5, "SFFunctionGenerator", "generateCode() Function " + n + " with name '" + mul2.cia() + "' has already been added.");
                        continue;
                    }
                    arrayList.add(mul2);
                    list.remove(mul2.cia().toLowerCase());
                    continue;
                }
                catch (acf acf2) {
                    nhv.aad("SFFunctionGenerator", acf2);
                    bl2 = true;
                    if (!bl) {
                        nhv.aav(5, "SFFunctionGenerator", "generateCode() ......................");
                        continue;
                    }
                    return;
                }
            }
            if (this instanceof mus && !list.isEmpty()) {
                n2 = list.size();
                for (n = 0; n < n2; ++n) {
                    nhv.aav(5, "SFFunctionGenerator", "generateCode() Unused skillfunction: '" + (String)list.get(n) + "'");
                }
            }
            if (bl2) {
                return;
            }
            Collections.sort(arrayList);
            nhv.aav(2, "SFFunctionGenerator", "generateCode() Code generated successfully.");
            if (bl) {
                this.aae(arrayList, string2);
            }
        }
        catch (Exception exception) {
            nhv.aad("SFFunctionGenerator", exception);
        }
    }

    protected mul amo(Node node) {
        nhv.aav(5, "SFFunctionGenerator", "parseFunctionNode() Method not implemented.");
        return null;
    }

    protected final void aaa(String string, mul mul2) {
        StringTokenizer stringTokenizer = new StringTokenizer(string, "[]+-*/()", true);
        String string2 = null;
        int n = 0;
        block0: while (stringTokenizer.hasMoreTokens()) {
            Object object;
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
                            String string3 = this.aab((String)object, mul2);
                            mul2.bna(" " + string3);
                            mul2.bnb(" \" + " + string3 + " + \"");
                            continue block0;
                        }
                        --n2;
                    }
                    object = (String)object + string2;
                    if (!stringTokenizer.hasMoreTokens()) break;
                }
                throw new acp("Bracket is not closed.");
            }
            if (string2.equals("]")) {
                throw new acp("Bracket is not opened.");
            }
            if (string2.equals("(")) {
                ++n;
                mul2.bna(" " + string2);
                mul2.bnb(" " + string2);
                continue;
            }
            if (string2.equals(")")) {
                if (--n < 0) {
                    throw new acp("Too many closing parenthesis found.");
                }
                mul2.bna(" " + string2);
                mul2.bnb(" " + string2);
                continue;
            }
            if (this.aah(string2.charAt(0))) {
                object = this.bnc(string2);
                if (object == null) {
                    throw new acp("Invalid numbertoken found: '" + string2 + "'");
                }
                mul2.bna(" " + (String)object);
                mul2.bnb(" " + (String)object);
                continue;
            }
            if (this.aai(string2.charAt(0))) {
                mul2.bna(" " + string2);
                mul2.bnb(" " + string2);
                continue;
            }
            mul2.bna(" " + string2);
            mul2.bnb(" \" + " + string2 + " + \"");
        }
        if (n > 0) {
            throw new acp("Too many opening parenthesis found.");
        }
        mul2.bmz(mul2.rqi().trim());
        mul2.awn(mul2.lot().trim());
    }

    private String aab(String string, mul mul2) {
        Object object;
        StringTokenizer stringTokenizer = new StringTokenizer(string, "[]+-*/()", true);
        String string2 = null;
        Object object2 = "";
        block0: while (stringTokenizer.hasMoreTokens()) {
            string2 = stringTokenizer.nextToken().trim();
            if (string2.equals("")) continue;
            if (string2.equals("[")) {
                object = "";
                int n = 0;
                while (true) {
                    if ((string2 = stringTokenizer.nextToken().trim()).equals("")) {
                        continue;
                    }
                    if (string2.equals("[")) {
                        ++n;
                    } else if (string2.equals("]")) {
                        if (n == 0) {
                            String string3 = this.bne(string);
                            if (!mun.bni(string3)) {
                                throw new acp("Keyword '" + string3 + "' does not permit subexpressions.");
                            }
                            String string4 = this.aab((String)object, mul2);
                            object2 = (String)object2 + string4;
                            continue block0;
                        }
                        --n;
                    }
                    object = (String)object + string2;
                    if (!stringTokenizer.hasMoreTokens()) break;
                }
                throw new acp("Bracket is not closed.");
            }
            if (string2.equals("]")) {
                throw new acp("Bracket is not opened.");
            }
            if (this.aah(string2.charAt(0))) {
                object = this.bnc(string2);
                if (object == null) {
                    throw new acp("Invalid numbertoken found: '" + string2 + "'");
                }
                object2 = (String)object2 + string2;
                continue;
            }
            object2 = (String)object2 + string2;
        }
        object = this.aaa((String)object2, this.rqo(), mul2);
        if (object == null) {
            throw new acp("Special token could not be parsed.");
        }
        mul2.aaa((muo)object);
        return ((muo)object).rqr();
    }

    protected final String bnc(String string) {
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

    private final void bnd(String string) {
        int n = 0;
        int n2 = 0;
        StringTokenizer stringTokenizer = new StringTokenizer(string, "()[]", true);
        String string2 = null;
        while (stringTokenizer.hasMoreTokens()) {
            string2 = stringTokenizer.nextToken().trim();
            if (string2.equals("")) continue;
            if (string2.equals("(")) {
                ++n;
                continue;
            }
            if (string2.equals(")")) {
                --n;
                continue;
            }
            if (string2.equals("[")) {
                ++n2;
                continue;
            }
            if (!string2.equals("]")) continue;
            --n2;
        }
        if (n > 0) {
            throw new aci("There is " + n + " too many open parenthesis.");
        }
        if (n < 0) {
            throw new aci("There is " + -1 * n + " too many closed parenthesis.");
        }
        if (n2 > 0) {
            throw new aci("There is " + n2 + " too many open brackets.");
        }
        if (n2 < 0) {
            throw new aci("There is " + -1 * n2 + " too many closed brackets.");
        }
    }

    private final int rqo() {
        int n = this.bnif++;
        return n;
    }

    private final String bne(String string) {
        int n = string.indexOf(58);
        if (n < 0) {
            return string.trim();
        }
        String string2 = string.substring(0, n);
        return string2.trim();
    }

    protected final boolean aah(char c) {
        return Character.isDigit(c);
    }

    protected final boolean aai(char c) {
        switch (c) {
            case '*': 
            case '+': 
            case '-': 
            case '/': {
                return true;
            }
        }
        return false;
    }

    protected final muo aaa(String string, int n, mul mul2) {
        StringTokenizer stringTokenizer = new StringTokenizer(string, ":", false);
        String string2 = null;
        if (stringTokenizer.countTokens() == 1) {
            string2 = stringTokenizer.nextToken().trim();
            if (string2.equals("GSL")) {
                return this.duz(n);
            }
            if (string2.equals("PG")) {
                return this.dva(n);
            }
            if (string2.equals("PGV")) {
                return this.dvb(n);
            }
            if (string2.equals("STP")) {
                return this.dvc(n);
            }
            nhv.aav(5, "SFFunctionGenerator", "parseSpecialToken(1 token) Invalid reserved word found: '" + string2 + "'");
            return null;
        }
        if (stringTokenizer.countTokens() == 2) {
            string2 = stringTokenizer.nextToken().trim();
            if (string2.equals("A")) {
                return this.abj(n, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("CRAFTING")) {
                return this.abk(n, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("EXT")) {
                return this.abl(n, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("GRSE")) {
                return this.abm(n, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("GRSL")) {
                return this.abn(n, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("GSF")) {
                return this.abo(n, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("GSP")) {
                return this.abp(n, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("GC")) {
                return this.abq(n, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("IF")) {
                return this.aaa(n, stringTokenizer.nextToken().trim(), mul2);
            }
            if (string2.equals("SE")) {
                return this.abr(n, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("SL")) {
                return this.abs(n, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("SC")) {
                return this.abt(n, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("WI")) {
                return this.abu(n, stringTokenizer.nextToken().trim());
            }
            if (string2.equals("WIC")) {
                return this.abv(n, stringTokenizer.nextToken().trim());
            }
            nhv.aav(5, "SFFunctionGenerator", "parseSpecialToken(2 tokens) Invalid reserved word found: '" + string2 + "'");
            return null;
        }
        if (stringTokenizer.countTokens() == 3) {
            string2 = stringTokenizer.nextToken().trim();
            if (string2.equals("CSC")) {
                return this.aaa(n, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim(), mul2);
            }
            if (string2.equals("GRSP")) {
                return this.aas(n, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim());
            }
            if (string2.equals("MAX")) {
                return this.aab(n, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim(), mul2);
            }
            if (string2.equals("MIN")) {
                return this.aac(n, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim(), mul2);
            }
            if (string2.equals("SF")) {
                return this.aat(n, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim());
            }
            if (string2.equals("SP")) {
                return this.aau(n, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim());
            }
            if (string2.equals("TS")) {
                return this.aad(n, stringTokenizer.nextToken().trim(), stringTokenizer.nextToken().trim(), mul2);
            }
            nhv.aav(5, "SFFunctionGenerator", "parseSpecialToken(3 tokens) Invalid reserved word found: '" + string2 + "'");
            return null;
        }
        nhv.aav(5, "SFFunctionGenerator", "parseSpecialToken() Specialtoken could not be parsed. Invalid number of subtokens.");
        return null;
    }

    protected final void rqp() {
        this.bnif = 1;
    }

    protected muo abj(int n, String string) {
        nhv.aav(5, "SFFunctionGenerator", "createAttributeTerm() Method not implemented.");
        return null;
    }

    protected muo aaa(int n, String string, String string2, mul mul2) {
        nhv.aav(5, "SFFunctionGenerator", "createConditionalSkillCheckTerm() Method not implemented.");
        return null;
    }

    protected muo abk(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFFunctionGenerator", "createCraftingTerm() CraftingPropertyName is null.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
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
            nhv.aav(5, "SFFunctionGenerator", "createCraftingTerm() Invalid CraftingPropertyName provided: '" + string + "'");
            return null;
        }
        muo2.bnk(stringBuilder.toString());
        muo muo3 = new muo();
        muo3.dvd(1);
        muo3.bnj("Term" + n);
        stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo3.rqr());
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
            nhv.aav(5, "SFFunctionGenerator", "createCraftingTerm() Invalid CraftingPropertyName provided: '" + string + "'");
            return null;
        }
        muo3.bnk(stringBuilder.toString());
        muo2.aac(muo3);
        return muo2;
    }

    protected muo abl(int n, String string) {
        nhv.aav(5, "SFFunctionGenerator", "createExtensionTerm() Method not implemented.");
        return null;
    }

    protected muo abm(int n, String string) {
        nhv.aav(5, "SFFunctionGenerator", "createGeneralRelatedSkillExistenceTerm() Method not implemented.");
        return null;
    }

    protected muo abn(int n, String string) {
        nhv.aav(5, "SFFunctionGenerator", "createGeneralRelatedSkillLevelTerm() Method not implemented.");
        return null;
    }

    protected muo aas(int n, String string, String string2) {
        nhv.aav(5, "SFFunctionGenerator", "createGeneralRelatedSkillPropertyTerm() Method not implemented.");
        return null;
    }

    protected muo abo(int n, String string) {
        nhv.aav(5, "SFFunctionGenerator", "createGeneralSkillFunctionTerm() Method not implemented.");
        return null;
    }

    protected muo duz(int n) {
        nhv.aav(5, "SFFunctionGenerator", "createGeneralSkillLevelTerm() Method not implemented.");
        return null;
    }

    protected muo abp(int n, String string) {
        nhv.aav(5, "SFFunctionGenerator", "createGeneralSkillPropertyTerm() Method not implemented.");
        return null;
    }

    protected final muo abq(int n, String string) {
        if (string == null) {
            nhv.aav(5, "SFFunctionGenerator", "createGlobalConstantTerm() ConstantName is null.");
            return null;
        }
        int n2 = SFSkillConstants.aqu(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFFunctionGenerator", "createGlobalConstantTerm() ConstantName '" + string + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = SFSkillConstants.getGlobalConstantValue(");
        stringBuilder.append(n2);
        stringBuilder.append("); // '");
        stringBuilder.append(string);
        stringBuilder.append("'\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    protected final muo aaa(int n, String string, mul mul2) {
        if (string == null) {
            nhv.aav(5, "SFFunctionGenerator", "createInternalFunctionTerm() ExpressionString is null.");
            return null;
        }
        if (mul2 == null) {
            nhv.aav(5, "SFFunctionGenerator", "createInternalFunctionTerm() FunctionCode is null.");
            return null;
        }
        mul mul3 = null;
        try {
            mul3 = new mul();
            mul3.aor(mul2.chz());
            this.aaa(string, mul3);
        }
        catch (acf acf2) {
            nhv.aav(5, "SFFunctionGenerator", "createInternalFunctionTerm() ExpressionString could not be parsed.");
            nhv.aad("SFFunctionGenerator", acf2);
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(2);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = ");
        stringBuilder.append(mul3.rqi());
        stringBuilder.append("; // 'Internal function'\n");
        muo2.bnk(stringBuilder.toString());
        muo muo3 = new muo();
        muo3.dvd(2);
        muo3.bnj(muo2.rqr() + " (IF)");
        muo3.bnk(mul3.lot());
        mul2.aab(muo3);
        return muo2;
    }

    protected final muo aab(int n, String string, String string2, mul mul2) {
        if (string == null) {
            nhv.aav(5, "SFFunctionGenerator", "createMaxValueTerm() ExpressionString1 is null.");
            return null;
        }
        if (string2 == null) {
            nhv.aav(5, "SFFunctionGenerator", "createMaxValueTerm() ExpressionString2 is null.");
            return null;
        }
        if (mul2 == null) {
            nhv.aav(5, "SFFunctionGenerator", "createMaxValueTerm() FunctionCode is null.");
            return null;
        }
        mul mul3 = null;
        try {
            mul3 = new mul();
            mul3.aor(mul2.chz());
            this.aaa(string, mul3);
        }
        catch (acf acf2) {
            nhv.aav(5, "SFFunctionGenerator", "createMaxValueTerm() ExpressionString1 could not be parsed.");
            nhv.aad("SFFunctionGenerator", acf2);
            return null;
        }
        mul mul4 = null;
        try {
            mul4 = new mul();
            mul4.aor(mul2.chz());
            this.aaa(string2, mul4);
        }
        catch (acf acf3) {
            nhv.aav(5, "SFFunctionGenerator", "createMaxValueTerm() ExpressionString2 could not be parsed.");
            nhv.aad("SFFunctionGenerator", acf3);
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(2);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = getMaxValue(");
        stringBuilder.append(mul3.rqi());
        stringBuilder.append(", ");
        stringBuilder.append(mul4.rqi());
        stringBuilder.append(", showDebug(");
        stringBuilder.append(this.bnig);
        stringBuilder.append(")); // 'Maximum value'\n");
        muo2.bnk(stringBuilder.toString());
        muo muo3 = new muo();
        muo3.dvd(2);
        muo3.bnj(muo2.rqr() + " (MAX)");
        stringBuilder.setLength(0);
        stringBuilder.append("Maximum(\" + ");
        stringBuilder.append(mul3.rqi());
        stringBuilder.append(" + \", \" + ");
        stringBuilder.append(mul4.rqi());
        stringBuilder.append(" + \")");
        muo3.bnk(stringBuilder.toString());
        mul2.aab(muo3);
        return muo2;
    }

    protected final muo aac(int n, String string, String string2, mul mul2) {
        if (string == null) {
            nhv.aav(5, "SFFunctionGenerator", "createMinValueTerm() ExpressionString1 is null.");
            return null;
        }
        if (string2 == null) {
            nhv.aav(5, "SFFunctionGenerator", "createMinValueTerm() ExpressionString2 is null.");
            return null;
        }
        if (mul2 == null) {
            nhv.aav(5, "SFFunctionGenerator", "createMinValueTerm() FunctionCode is null.");
            return null;
        }
        mul mul3 = null;
        try {
            mul3 = new mul();
            mul3.aor(mul2.chz());
            this.aaa(string, mul3);
        }
        catch (acf acf2) {
            nhv.aav(5, "SFFunctionGenerator", "createMinValueTerm() ExpressionString1 could not be parsed.");
            nhv.aad("SFFunctionGenerator", acf2);
            return null;
        }
        mul mul4 = null;
        try {
            mul4 = new mul();
            mul4.aor(mul2.chz());
            this.aaa(string2, mul4);
        }
        catch (acf acf3) {
            nhv.aav(5, "SFFunctionGenerator", "createMinValueTerm() ExpressionString2 could not be parsed.");
            nhv.aad("SFFunctionGenerator", acf3);
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(2);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = getMinValue(");
        stringBuilder.append(mul3.rqi());
        stringBuilder.append(", ");
        stringBuilder.append(mul4.rqi());
        stringBuilder.append(", showDebug(");
        stringBuilder.append(this.bnig);
        stringBuilder.append(")); // 'Minimum value'\n");
        muo2.bnk(stringBuilder.toString());
        muo muo3 = new muo();
        muo3.dvd(2);
        muo3.bnj(muo2.rqr() + " (MIN)");
        stringBuilder.setLength(0);
        stringBuilder.append("Minimum(\" + ");
        stringBuilder.append(mul3.rqi());
        stringBuilder.append(" + \", \" + ");
        stringBuilder.append(mul4.rqi());
        stringBuilder.append(" + \")");
        muo3.bnk(stringBuilder.toString());
        mul2.aab(muo3);
        return muo2;
    }

    protected muo dva(int n) {
        nhv.aav(5, "SFFunctionGenerator", "createGeneralSkillLevelTerm() Method not implemented.");
        return null;
    }

    protected muo dvb(int n) {
        nhv.aav(5, "SFFunctionGenerator", "createPowerGroupValueTerm() Method not implemented.");
        return null;
    }

    protected muo abr(int n, String string) {
        nhv.aav(5, "SFFunctionGenerator", "createSkillExistenceTerm() Method not implemented.");
        return null;
    }

    protected muo aat(int n, String string, String string2) {
        nhv.aav(5, "SFFunctionGenerator", "createSkillFunctionTerm() Method not implemented.");
        return null;
    }

    protected muo abs(int n, String string) {
        nhv.aav(5, "SFFunctionGenerator", "createSkillLevelTerm() Method not implemented.");
        return null;
    }

    protected muo aau(int n, String string, String string2) {
        nhv.aav(5, "SFFunctionGenerator", "createSkillPropertyTerm() Method not implemented.");
        return null;
    }

    protected muo dvc(int n) {
        nhv.aav(5, "SFFunctionGenerator", "createSkillTreeProperty() Method not implemented.");
        return null;
    }

    protected final muo aad(int n, String string, String string2, mul mul2) {
        if (string == null) {
            nhv.aav(5, "SFFunctionGenerator", "createTimeStepTerm() TimeStepListName is null.");
            return null;
        }
        if (string2 == null) {
            nhv.aav(5, "SFFunctionGenerator", "createTimeStepTerm() SkillFunctionName is null.");
            return null;
        }
        SFSkillConstants$TimeStepListTypes sFSkillConstants$TimeStepListTypes = SFSkillConstants$TimeStepListTypes.getTimeStepListType(string);
        if (sFSkillConstants$TimeStepListTypes == null) {
            nhv.aav(5, "SFFunctionGenerator", "createTimeStepTerm() TimeStepListName '" + string + "' is invalid.");
            return null;
        }
        int n2 = SFSkillFunctionConstants.aqz(string2);
        if (n2 <= 0) {
            nhv.aav(5, "SFFunctionGenerator", "createTimeStepTerm() SkillFunctionName '" + string2 + "' is invalid.");
            return null;
        }
        muo muo2 = new muo();
        muo2.dvd(1);
        muo2.bnj("Term" + n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("        float ");
        stringBuilder.append(muo2.rqr());
        stringBuilder.append(" = getTimeStepValue(Skill, ");
        stringBuilder.append(n2);
        stringBuilder.append(", TimeStepListTypes.");
        stringBuilder.append((Object)sFSkillConstants$TimeStepListTypes);
        stringBuilder.append(", showDebug(");
        stringBuilder.append(this.bnig);
        stringBuilder.append(")); // '");
        stringBuilder.append(string2);
        stringBuilder.append("', '");
        stringBuilder.append(sFSkillConstants$TimeStepListTypes.name());
        stringBuilder.append("'\n");
        muo2.bnk(stringBuilder.toString());
        return muo2;
    }

    protected muo abt(int n, String string) {
        nhv.aav(5, "SFFunctionGenerator", "createSpecialCheckTerm() Method not implemented.");
        return null;
    }

    protected muo abu(int n, String string) {
        nhv.aav(5, "SFFunctionGenerator", "createWeaponInfoTerm() Method not implemented.");
        return null;
    }

    protected muo abv(int n, String string) {
        nhv.aav(5, "SFFunctionGenerator", "createWeaponInfoCacheTerm() Method not implemented.");
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected final void bnf(String string) {
        InputStreamReader inputStreamReader = null;
        BufferedReader bufferedReader = null;
        try {
            lqo lqo2 = new lqo(string);
            inputStreamReader = new FileReader(lqo2);
            bufferedReader = new BufferedReader(inputStreamReader);
            String string2 = bufferedReader.readLine();
            if (string2 == null) {
                nhv.aav(5, "SFFunctionGenerator", "loadCodeBlocks() CodeLine is null");
                assert (false);
                return;
            }
            int n = 1;
            int n2 = 2;
            int n3 = n;
            boolean bl = false;
            String string3 = null;
            List list = null;
            while (!bl) {
                if (!string2.startsWith("#")) {
                    if (n3 == n) {
                        if (string2.startsWith(bnic)) {
                            n3 = n2;
                            string3 = string2.substring(13, string2.length() - 1);
                            list = ner.dwb(10);
                        }
                    } else if (n3 == n2) {
                        if (string2.startsWith(bnid)) {
                            n3 = n;
                            this.bnin.put(string3, list);
                        } else {
                            list.add(string2);
                        }
                    }
                }
                if ((string2 = bufferedReader.readLine()) != null) continue;
                bl = true;
                assert (n3 == n);
            }
            bufferedReader.close();
        }
        catch (Exception exception) {
            nhv.aad("SFFunctionGenerator", exception);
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

    private PrintWriter bng(String string) {
        PrintWriter printWriter = new PrintWriter(new FileWriter(new lqo(string)));
        return printWriter;
    }

    private void aae(List list, String string) {
        try {
            PrintWriter printWriter = this.bng(string);
            this.aaa(list, printWriter);
            printWriter.close();
            nhv.aav(2, "SFFunctionGenerator", "writeToFile() Code was successfully written to file.");
        }
        catch (IOException iOException) {
            nhv.aad("SFFunctionGenerator", iOException);
        }
    }

    protected void aaa(List list, PrintWriter printWriter) {
        nhv.aav(5, "SFFunctionGenerator", "writeToFile() Method not implemented.");
    }

    protected final String bnh(String string) {
        if (string == null) {
            nhv.aav(5, "SFFunctionGenerator", "getCodeBlock() CodeBlockName is null.");
            return null;
        }
        List list = (List)this.bnin.get(string);
        if (list == null) {
            nhv.aav(5, "SFFunctionGenerator", "getCodeBlock() CodeBlockName '" + string + "' is invalid.");
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < list.size(); ++i) {
            stringBuilder.append((String)list.get(i));
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }

    protected final String aaa(String string, int[] nArray, int[] nArray2) {
        if (string == null) {
            nhv.aav(5, "SFFunctionGenerator", "getCodeBlock() CodeBlockName is null.");
            return null;
        }
        List list = (List)this.bnin.get(string);
        if (list == null) {
            nhv.aav(5, "SFFunctionGenerator", "getCodeBlock() CodeBlockName '" + string + "' is invalid.");
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n = 0;
        String string2 = bnie + n;
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            String string3 = (String)list.get(i);
            if (i == nArray[n]) {
                string3 = string3.replaceAll(string2, new Integer(nArray2[n]).toString());
                if (n < nArray.length - 1) {
                    string2 = bnie + ++n;
                }
            }
            stringBuilder.append(string3);
            if (i >= list.size() - 1) continue;
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }
}

