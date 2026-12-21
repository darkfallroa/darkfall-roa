// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileNotFoundException;
import java.io.IOException;
import spenefett.gamelogic.framework.task.SFComplexTaskDefinition;
import spenefett.gamelogic.framework.task.SFSimpleTaskDefinition;
import spenefett.gamelogic.framework.task.SFTaskDefinition;
import spenefett.gamelogic.framework.task.SFTaskStage;
import spenefett.gamelogic.framework.task.SFTaskStage$SFResourceAndQuantity;
import spenefett.gamelogic.framework.task.SFTaskStage$SFTitleRewards;

public class lte {
    public static final String bhtr = "TaskIndex";
    public static final String bhts = "Filename";
    public static final String bhtt = "SimpleTasks";
    public static final String bhtu = "SimpleTask";
    public static final String bhtv = "ComplexTasks";
    public static final String bhtw = "ComplexTask";
    private XStream bhsw;

    private void aeo() {
        if (this.bhsw != null) {
            return;
        }
        this.bhsw = new XStream(new DomDriver());
        this.bhsw.setClassLoader(NativeClassLoader.Instance);
        Class[] classArray = new Class[]{SFTaskDefinition.class, SFSimpleTaskDefinition.class, SFComplexTaskDefinition.class, SFComplexTaskDefinition.SFSkillRequirement.class, SFTaskStage.class, SFTaskStage$SFResourceAndQuantity.class, SFTaskStage.SFRewards.class, SFTaskStage$SFTitleRewards.class, SFTaskStage.SFRareRewards.class};
        this.bhsw.allowTypes(classArray);
        this.bhsw.processAnnotations(classArray);
        this.bhsw.ignoreUnknownElements("outer-class");
    }

    public SFTaskDefinition bhf(String string) {
        return this.bhh("xml-files/server/tasks/simple/" + string);
    }

    public SFTaskDefinition bhg(String string) {
        return this.bhh("xml-files/server/tasks/complex/" + string);
    }

    private SFTaskDefinition bhh(String string) {
        String string2;
        this.aeo();
        try {
            string2 = lqq.bex(string);
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new acf(fileNotFoundException);
        }
        catch (IOException iOException) {
            throw new acf(iOException);
        }
        Object object = this.bhsw.fromXML(string2);
        assert (object instanceof SFTaskDefinition);
        return (SFTaskDefinition)object;
    }
}

