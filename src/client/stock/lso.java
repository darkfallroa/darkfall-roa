// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lso {
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void bgr(String string) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFMovementSpeedInfo.class});
        xStream.omitField(SFMovementSpeedInfo.class, "ResourceType");
        xStream.processAnnotations(SFMovementSpeedInfo.class);
        String string2 = null;
        try {
            string2 = lqq.bex(string);
        }
        catch (Exception exception) {
            throw new acr("Parsing of file '" + string + "' failed.", exception);
        }
        Object object = xStream.fromXML(string2);
        List list = (List)object;
        for (SFMovementSpeedInfo sFMovementSpeedInfo : list) {
            sFMovementSpeedInfo.ResourceType = this.ResourceTree.arm(sFMovementSpeedInfo.ResourceName);
            if (sFMovementSpeedInfo.ResourceType <= 0) {
                throw new aci("ResourceName '" + sFMovementSpeedInfo.ResourceName + "' is invalid.");
            }
            sFMovementSpeedInfo.ResourceName = null;
            if (dho.byd(sFMovementSpeedInfo.ResourceType)) {
                throw new aci("MovementSpeedInfo for resource '" + sFMovementSpeedInfo.getResourceName() + "' already exists.");
            }
            dho.aac(sFMovementSpeedInfo);
        }
    }
}

