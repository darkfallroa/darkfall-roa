// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.resource.SFRequirementComposite;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForResource;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lth {
    private XStream qnv() {
        XStream xStream = new XStream(new DomDriver());
        Class[] classArray = new Class[]{SFTrainingRule.class, SFRequirementComposite.class, SFRequirementForAttribute.class, SFRequirementForResource.class, SFRequirementForSkill.class};
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(classArray);
        xStream.omitField(SFTrainingRule.class, "SkillType");
        xStream.omitField(SFRequirementForSkill.class, "SkillType");
        xStream.omitField(SFRequirementForAttribute.class, "AttributeType");
        xStream.processAnnotations(classArray);
        return xStream;
    }

    public void qnw() {
        dho.iqq().clear();
        XStream xStream = this.qnv();
        String string = "xml-files/gamelogicinfo/skilltrainingrules.xml";
        string = string.toLowerCase();
        String string2 = "";
        try {
            string2 = lqq.bex(string);
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
        assert (string2.length() > 0);
        Object object = xStream.fromXML(string2);
        assert (object instanceof List);
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        List list = (List)object;
        for (SFTrainingRule sFTrainingRule : list) {
            del[] delArray;
            int n = sFListItemTree.arm(sFTrainingRule.SkillTypeName);
            if (n <= 0) {
                throw new aci("SkillName '" + sFTrainingRule.SkillTypeName + "' is invalid.");
            }
            sFTrainingRule.SkillType = n;
            sFTrainingRule.SkillTypeName = null;
            for (del del2 : delArray = sFTrainingRule.Requirements) {
                this.aaa(del2);
                if (del2 instanceof SFRequirementForSkill) {
                    dho.aek(((SFRequirementForSkill)del2).SkillType, sFTrainingRule.SkillType);
                }
                if (!(del2 instanceof SFRequirementForAttribute)) continue;
                dho.aek(((SFRequirementForAttribute)del2).AttributeType + 10000, sFTrainingRule.SkillType);
            }
            if (dho.byw(sFTrainingRule.SkillType)) {
                throw new acf("TrainingRule for skill '" + sFTrainingRule.getSkillName() + "' already exists.");
            }
            dho.aaa(sFTrainingRule);
        }
    }

    public void qnx() {
        String string;
        Object object2;
        if (!SFDarkfallConfig.sam()) {
            nhv.aav(5, this.getClass().getSimpleName(), "saveTrainingRulesFile() : NOT WORLDBUILDER MODE!");
        }
        XStream xStream = this.qnv();
        Map map2 = dho.iqq();
        ArrayList arrayList = ner.rzj();
        for (Object object2 : map2.values()) {
            ((SFTrainingRule)object2).SkillTypeName = ((SFTrainingRule)object2).getSkillName();
            string = ((SFTrainingRule)object2).Requirements;
            assert (string != null);
            for (int i = 0; i < ((del[])string).length; ++i) {
                del del2 = string[i];
                this.aab(del2);
            }
            arrayList.add(object2);
        }
        String string2 = xStream.toXML(arrayList);
        object2 = lrq.bfy(string2);
        string = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/skilltrainingrules.xml";
        lrr.aaa((Document)object2, new lqo(string));
    }

    private void aaa(del del2) {
        if (del2 instanceof SFRequirementComposite) {
            del[] delArray = ((SFRequirementComposite)del2).Requirements;
            for (int i = 0; i < delArray.length; ++i) {
                del del3 = delArray[i];
                this.aaa(del3);
            }
        } else if (del2 instanceof SFRequirementForAttribute) {
            SFRequirementForAttribute sFRequirementForAttribute = (SFRequirementForAttribute)del2;
            int n = SFAttributeTypes.ace(sFRequirementForAttribute.AttributeTypeName);
            if (n <= 0) {
                throw new aci("AttributeName '" + sFRequirementForAttribute.AttributeTypeName + "' is invalid.");
            }
            sFRequirementForAttribute.AttributeType = n;
            sFRequirementForAttribute.AttributeTypeName = null;
        } else if (del2 instanceof SFRequirementForResource) {
            SFRequirementForResource sFRequirementForResource = (SFRequirementForResource)del2;
            int n = SFGamelogicInfo.sby().arm(sFRequirementForResource.ResourceTypeName);
            if (n <= 0) {
                throw new aci("ResourceName '" + sFRequirementForResource.ResourceTypeName + "' is invalid.");
            }
            sFRequirementForResource.ResourceType = n;
            sFRequirementForResource.ResourceTypeName = null;
        } else if (del2 instanceof SFRequirementForSkill) {
            SFRequirementForSkill sFRequirementForSkill = (SFRequirementForSkill)del2;
            int n = SFGamelogicInfo.sbz().arm(sFRequirementForSkill.SkillTypeName);
            if (n <= 0) {
                throw new aci("SkillName '" + sFRequirementForSkill.SkillTypeName + "' is invalid.");
            }
            sFRequirementForSkill.SkillType = n;
            sFRequirementForSkill.SkillTypeName = null;
        }
    }

    private void aab(del del2) {
        if (del2 instanceof SFRequirementComposite) {
            del[] delArray = ((SFRequirementComposite)del2).Requirements;
            for (int i = 0; i < delArray.length; ++i) {
                del del3 = delArray[i];
                this.aab(del3);
            }
        } else if (del2 instanceof SFRequirementForAttribute) {
            SFRequirementForAttribute sFRequirementForAttribute = (SFRequirementForAttribute)del2;
            sFRequirementForAttribute.AttributeTypeName = sFRequirementForAttribute.getAttributeName();
        } else if (del2 instanceof SFRequirementForResource) {
            SFRequirementForResource sFRequirementForResource = (SFRequirementForResource)del2;
            sFRequirementForResource.ResourceTypeName = sFRequirementForResource.getResourceName();
        } else if (del2 instanceof SFRequirementForSkill) {
            SFRequirementForSkill sFRequirementForSkill = (SFRequirementForSkill)del2;
            sFRequirementForSkill.SkillTypeName = sFRequirementForSkill.getSkillName();
        }
    }
}

