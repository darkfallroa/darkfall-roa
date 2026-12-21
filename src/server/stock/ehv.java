// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.object.resource.SFRequirementComposite;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForResource;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;

public class ehv {
    public void aCU() {
        lji.cmF().clear();
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        xStream.omitField(SFTrainingRule.class, "SkillType");
        xStream.omitField(SFRequirementForSkill.class, "SkillType");
        xStream.omitField(SFRequirementForAttribute.class, "AttributeType");
        Annotations.configureAliases(xStream, SFTrainingRule.class);
        Annotations.configureAliases(xStream, SFRequirementComposite.class);
        Annotations.configureAliases(xStream, SFRequirementForAttribute.class);
        Annotations.configureAliases(xStream, SFRequirementForResource.class);
        Annotations.configureAliases(xStream, SFRequirementForSkill.class);
        String string = "xml-files/gamelogicinfo/skilltrainingrules.xml";
        string = string.toLowerCase();
        String string2 = "";
        try {
            string2 = kqo.qF(string);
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
        dux dux2 = hsj.bvK();
        List list = (List)object;
        for (SFTrainingRule sFTrainingRule : list) {
            int n2 = dux2.getType(sFTrainingRule.SkillTypeName);
            if (n2 <= 0) {
                throw new fwd("SkillName '" + sFTrainingRule.SkillTypeName + "' is invalid.");
            }
            sFTrainingRule.SkillType = n2;
            sFTrainingRule.SkillTypeName = null;
            kjq[] kjqArray = sFTrainingRule.Requirements;
            for (int i2 = 0; i2 < kjqArray.length; ++i2) {
                kjq kjq2 = kjqArray[i2];
                this.b(kjq2);
            }
            if (lji.Lj(sFTrainingRule.SkillType)) {
                throw new iyg("TrainingRule for skill '" + sFTrainingRule.getSkillName() + "' already exists.");
            }
            lji.a(sFTrainingRule);
        }
    }

    public void aCV() {
        Object object;
        Object object22;
        if (!hip.bqE()) {
            dkh.c(5, this.getClass().getSimpleName(), "saveTrainingRulesFile() : NOT WORLDBUILDER MODE!");
        }
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        xStream.omitField(SFTrainingRule.class, "SkillType");
        xStream.omitField(SFRequirementForSkill.class, "SkillType");
        xStream.omitField(SFRequirementForAttribute.class, "AttributeType");
        Annotations.configureAliases(xStream, SFTrainingRule.class);
        Annotations.configureAliases(xStream, SFRequirementForSkill.class);
        Annotations.configureAliases(xStream, SFRequirementForAttribute.class);
        Annotations.configureAliases(xStream, SFRequirementComposite.class);
        Map map2 = lji.cmF();
        ArrayList arrayList = kvs.cgy();
        for (Object object22 : map2.values()) {
            ((SFTrainingRule)object22).SkillTypeName = ((SFTrainingRule)object22).getSkillName();
            object = ((SFTrainingRule)object22).Requirements;
            assert (object != null);
            for (int i2 = 0; i2 < ((kjq[])object).length; ++i2) {
                kjq kjq2 = object[i2];
                this.c(kjq2);
            }
            arrayList.add(object22);
        }
        String string = xStream.toXML(arrayList);
        object22 = jqv.pM(string);
        object = hip.igT + "xml-files/gamelogicinfo/" + "skilltrainingrules.xml";
        gbw.b((Document)object22, new jtz((String)object));
    }

    private void b(kjq kjq2) {
        if (kjq2 instanceof SFRequirementComposite) {
            kjq[] kjqArray = ((SFRequirementComposite)kjq2).Requirements;
            for (int i2 = 0; i2 < kjqArray.length; ++i2) {
                kjq kjq3 = kjqArray[i2];
                this.b(kjq3);
            }
        } else if (kjq2 instanceof SFRequirementForAttribute) {
            SFRequirementForAttribute sFRequirementForAttribute = (SFRequirementForAttribute)kjq2;
            int n2 = nc.ai(sFRequirementForAttribute.AttributeTypeName);
            if (n2 <= 0) {
                throw new fwd("AttributeName '" + sFRequirementForAttribute.AttributeTypeName + "' is invalid.");
            }
            sFRequirementForAttribute.AttributeType = n2;
            sFRequirementForAttribute.AttributeTypeName = null;
        } else if (kjq2 instanceof SFRequirementForResource) {
            SFRequirementForResource sFRequirementForResource = (SFRequirementForResource)kjq2;
            int n3 = hsj.bvJ().getType(sFRequirementForResource.ResourceTypeName);
            if (n3 <= 0) {
                throw new fwd("ResourceName '" + sFRequirementForResource.ResourceTypeName + "' is invalid.");
            }
            sFRequirementForResource.ResourceType = n3;
            sFRequirementForResource.ResourceTypeName = null;
        } else if (kjq2 instanceof SFRequirementForSkill) {
            SFRequirementForSkill sFRequirementForSkill = (SFRequirementForSkill)kjq2;
            int n4 = hsj.bvK().getType(sFRequirementForSkill.SkillTypeName);
            if (n4 <= 0) {
                throw new fwd("SkillName '" + sFRequirementForSkill.SkillTypeName + "' is invalid.");
            }
            sFRequirementForSkill.SkillType = n4;
            sFRequirementForSkill.SkillTypeName = null;
        }
    }

    private void c(kjq kjq2) {
        if (kjq2 instanceof SFRequirementComposite) {
            kjq[] kjqArray = ((SFRequirementComposite)kjq2).Requirements;
            for (int i2 = 0; i2 < kjqArray.length; ++i2) {
                kjq kjq3 = kjqArray[i2];
                this.c(kjq3);
            }
        } else if (kjq2 instanceof SFRequirementForAttribute) {
            SFRequirementForAttribute sFRequirementForAttribute = (SFRequirementForAttribute)kjq2;
            sFRequirementForAttribute.AttributeTypeName = sFRequirementForAttribute.getAttributeName();
        } else if (kjq2 instanceof SFRequirementForResource) {
            SFRequirementForResource sFRequirementForResource = (SFRequirementForResource)kjq2;
            sFRequirementForResource.ResourceTypeName = sFRequirementForResource.getResourceName();
        } else if (kjq2 instanceof SFRequirementForSkill) {
            SFRequirementForSkill sFRequirementForSkill = (SFRequirementForSkill)kjq2;
            sFRequirementForSkill.SkillTypeName = sFRequirementForSkill.getSkillName();
        }
    }
}

