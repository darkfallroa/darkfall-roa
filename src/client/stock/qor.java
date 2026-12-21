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
import spenefett.gamelogic.framework.object.skill.SFSkillTagInfo;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class qor {
    private XStream qnv() {
        XStream xStream = new XStream(new DomDriver());
        Class[] classArray = new Class[]{SFSkillTagInfo.class};
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(classArray);
        xStream.omitField(SFSkillTagInfo.class, "SkillType");
        xStream.processAnnotations(classArray);
        return xStream;
    }

    public void ved() {
        dho.poy().clear();
        XStream xStream = this.qnv();
        String string = "xml-files/gamelogicinfo/skilltags.xml";
        string = string.toLowerCase();
        String string2 = "";
        try {
            string2 = lqq.bex(string);
        }
        catch (FileNotFoundException fileNotFoundException) {
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
        if (string2.length() == 0) {
            return;
        }
        Object object = xStream.fromXML(string2);
        assert (object instanceof List);
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        List list = (List)object;
        for (SFSkillTagInfo sFSkillTagInfo : list) {
            int n = sFListItemTree.arm(sFSkillTagInfo.SkillTypeName);
            if (n <= 0) {
                nhv.aav(5, "SFSkillTagsConverter", "loadSkillTagsFile() SkillTypeName '" + sFSkillTagInfo.SkillTypeName + "' is invalid, skipping.");
                continue;
            }
            sFSkillTagInfo.SkillType = n;
            sFSkillTagInfo.SkillTypeName = null;
            if (dho.dfy(sFSkillTagInfo.SkillType)) {
                nhv.aav(5, "SFSkillTagsConverter", "loadSkillTagsFile() SkillTagInfo for '" + sFSkillTagInfo.getSkillName() + "' already exists, skipping.");
                continue;
            }
            dho.aaa(sFSkillTagInfo);
        }
    }

    public void vee() {
        Object object2;
        XStream xStream = this.qnv();
        Map map2 = dho.poy();
        ArrayList arrayList = ner.rzj();
        for (Object object2 : map2.values()) {
            ((SFSkillTagInfo)object2).SkillTypeName = ((SFSkillTagInfo)object2).getSkillName();
            arrayList.add(object2);
        }
        String string = xStream.toXML(arrayList);
        object2 = lrq.bfy(string);
        String string2 = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/skilltags.xml";
        lrr.aaa((Document)object2, new lqo(string2));
    }
}

