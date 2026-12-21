// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.ByteArrayInputStream;
import java.io.InvalidObjectException;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterSheet;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterSheetFeature;
import spenefett.util.SFColorRGBA;

public class jcl {
    private static final boolean bX = false;
    private static XStream jvR;
    private static List jvS;
    private static List jvT;

    public static String a(SFCharacterSheet sFCharacterSheet) {
        jcl.wZ();
        String string = jvR.toXML(sFCharacterSheet);
        return string;
    }

    private static SFCharacterSheet pj(String string) {
        jcl.wZ();
        Object object = jvR.fromXML(string);
        assert (object instanceof SFCharacterSheet);
        return (SFCharacterSheet)object;
    }

    private static void wZ() {
        if (jvR == null) {
            jvR = new XStream(new DomDriver());
            jvR.setClassLoader(igi.iQm);
            Annotations.configureAliases(jvR, SFCharacterSheet.class);
            Annotations.configureAliases(jvR, SFCharacterSheetFeature.class);
        }
    }

    public static ee pk(String string) {
        Object object3;
        Object object2;
        if (jvS.isEmpty()) {
            for (Object object3 : object2 = igs.iRU) {
                jvS.add(jcl.pl((String)object3));
            }
        }
        if (jvT.isEmpty()) {
            for (Object object3 : object2 = igs.iRV) {
                jvT.add(jcl.pl((String)object3));
            }
        }
        object2 = jcl.pj(string);
        assert (object2 != null);
        ee ee2 = new ee();
        jis jis2 = new jis();
        jis2.dp(((SFCharacterSheet)object2).getRace());
        jis2.dr(((SFCharacterSheet)object2).getGender());
        jis2.bK(((SFCharacterSheet)object2).getFirstName());
        jis2.bL(((SFCharacterSheet)object2).getLastName());
        SFColorRGBA sFColorRGBA = null;
        object3 = (SFColorRGBA[])jvS.get(((SFCharacterSheet)object2).getRace());
        int n2 = (int)((SFCharacterSheet)object2).getSkinToneValue();
        if (n2 >= 0 && n2 < ((SFColorRGBA[])object3).length) {
            sFColorRGBA = object3[n2];
        } else {
            dkh.c(5, "SFCharacterCreatorDataConverter", "getCharacterDataFromXML() Error Mr.Robinson! Skin Color outside of valid values. Using bright white. SFColorRGBA.length = " + ((SFColorRGBA[])object3).length + ", Value = " + n2);
            sFColorRGBA = SFColorRGBA.BRIGHT_WHITE;
        }
        object3 = null;
        Object object4 = (SFColorRGBA[])jvT.get(((SFCharacterSheet)object2).getRace());
        int n3 = (int)((SFCharacterSheet)object2).getHairColorValue();
        if (n3 >= 0 && n3 < ((SFColorRGBA[])object4).length) {
            object3 = object4[n3];
        } else {
            dkh.c(5, "SFCharacterCreatorDataConverter", "getCharacterDataFromXML() Error Mr.Robinson! Hair Color outside of valid values. Using bright white. SFColorRGBA.length = " + ((SFColorRGBA[])object4).length + ", Value = " + n3);
            object3 = SFColorRGBA.BRIGHT_WHITE;
        }
        object4 = new gf();
        ((gf)object4).a(jcl.b((SFCharacterSheet)object2));
        ((gf)object4).kD = object3;
        ((gf)object4).kE = sFColorRGBA;
        jis2.k((gf)object4);
        ee2.a(jis2);
        ee2.setBindstoneName(((SFCharacterSheet)object2).getBindstoneName());
        return ee2;
    }

    private static goj[] b(SFCharacterSheet sFCharacterSheet) {
        ArrayList arrayList = kvs.cgy();
        goj goj2 = null;
        List list = sFCharacterSheet.getFeatures();
        for (SFCharacterSheetFeature sFCharacterSheetFeature : list) {
            goj2 = new goj(sFCharacterSheetFeature.getName());
            arrayList.add(goj2);
        }
        return arrayList.toArray(new goj[arrayList.size()]);
    }

    private static final SFColorRGBA[] pl(String string) {
        if (string == null) {
            return new SFColorRGBA[0];
        }
        try {
            byte[] byArray = kqo.qD("bitmap/" + string);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            hpg hpg2 = new hpg();
            hpg2.read(byteArrayInputStream);
            if (hpg2.btX() != 24) {
                throw new InvalidObjectException("expected 24 bits per pixel");
            }
            if (hpg2.getHeight() != 1) {
                throw new InvalidObjectException("expected 1 pixel height");
            }
            byteArrayInputStream.close();
            byte[] byArray2 = hpg2.btY();
            SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[hpg2.getWidth()];
            int n2 = 0;
            for (int i2 = 0; i2 < sFColorRGBAArray.length; ++i2) {
                int n3 = byArray2[n2++] & 0xFF;
                int n4 = byArray2[n2++] & 0xFF;
                int n5 = byArray2[n2++] & 0xFF;
                sFColorRGBAArray[i2] = new SFColorRGBA((float)n5 / 255.0f, (float)n4 / 255.0f, (float)n3 / 255.0f, 1.0f);
            }
            return sFColorRGBAArray;
        }
        catch (Exception exception) {
            dkh.c(5, "SFCharacterCreatorDataConverter", "loadColorSliderColors() SliderBitmap [" + string + "] not found. Color customization wil not work. Error: " + exception);
            return new SFColorRGBA[]{SFColorRGBA.BRIGHT_WHITE};
        }
    }

    static {
        jvS = kvs.Il(6);
        jvT = kvs.Il(6);
    }
}

