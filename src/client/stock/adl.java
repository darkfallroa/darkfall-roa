// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.ByteArrayInputStream;
import java.io.InvalidObjectException;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterSheet;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterSheetFeature;
import spenefett.util.SFColorRGBA;

public class adl {
    private static final boolean aoq = false;
    private static XStream aor;
    private static List aos;
    private static List aot;

    public static String aaa(SFCharacterSheet sFCharacterSheet) {
        adl.aeo();
        String string = aor.toXML(sFCharacterSheet);
        return string;
    }

    private static SFCharacterSheet aba(String string) {
        adl.aeo();
        Object object = aor.fromXML(string);
        assert (object instanceof SFCharacterSheet);
        return (SFCharacterSheet)object;
    }

    private static void aeo() {
        if (aor == null) {
            aor = new XStream(new DomDriver());
            aor.setClassLoader(NativeClassLoader.Instance);
            Class[] classArray = new Class[]{SFCharacterSheet.class, SFCharacterSheetFeature.class};
            aor.allowTypes(classArray);
            aor.processAnnotations(classArray);
        }
    }

    public static adk abb(String string) {
        Object object3;
        Object object2;
        if (aos.isEmpty()) {
            for (Object object3 : object2 = SFDarkfallConstants.ami) {
                aos.add(adl.abc((String)object3));
            }
        }
        if (aot.isEmpty()) {
            for (Object object3 : object2 = SFDarkfallConstants.amj) {
                aot.add(adl.abc((String)object3));
            }
        }
        object2 = adl.aba(string);
        assert (object2 != null);
        adk adk2 = new adk();
        aiq aiq2 = new aiq();
        aiq2.agl(((SFCharacterSheet)object2).getRace());
        aiq2.agm(((SFCharacterSheet)object2).getGender());
        aiq2.acw(((SFCharacterSheet)object2).getFirstName());
        aiq2.acx(((SFCharacterSheet)object2).getLastName());
        SFColorRGBA sFColorRGBA = null;
        object3 = (SFColorRGBA[])aos.get(((SFCharacterSheet)object2).getRace());
        int n = (int)((SFCharacterSheet)object2).getSkinToneValue();
        if (n >= 0 && n < ((SFColorRGBA[])object3).length) {
            sFColorRGBA = object3[n];
        } else {
            nhv.aav(5, "SFCharacterCreatorDataConverter", "getCharacterDataFromXML() Error Mr.Robinson! Skin Color outside of valid values. Using bright white. SFColorRGBA.length = " + ((SFColorRGBA[])object3).length + ", Value = " + n);
            sFColorRGBA = SFColorRGBA.BRIGHT_WHITE;
        }
        object3 = null;
        Object object4 = (SFColorRGBA[])aot.get(((SFCharacterSheet)object2).getRace());
        int n2 = (int)((SFCharacterSheet)object2).getHairColorValue();
        if (n2 >= 0 && n2 < ((SFColorRGBA[])object4).length) {
            object3 = object4[n2];
        } else {
            nhv.aav(5, "SFCharacterCreatorDataConverter", "getCharacterDataFromXML() Error Mr.Robinson! Hair Color outside of valid values. Using bright white. SFColorRGBA.length = " + ((SFColorRGBA[])object4).length + ", Value = " + n2);
            object3 = SFColorRGBA.BRIGHT_WHITE;
        }
        object4 = new mbe();
        ((mbe)object4).aab(adl.aab((SFCharacterSheet)object2));
        ((mbe)object4).gsx = object3;
        ((mbe)object4).gsy = sFColorRGBA;
        aiq2.aab((mbe)object4);
        adk2.aaa(aiq2);
        adk2.setBindstoneName(((SFCharacterSheet)object2).getBindstoneName());
        return adk2;
    }

    private static mbf[] aab(SFCharacterSheet sFCharacterSheet) {
        ArrayList arrayList = ner.rzj();
        mbf mbf2 = null;
        List list = sFCharacterSheet.getFeatures();
        for (SFCharacterSheetFeature sFCharacterSheetFeature : list) {
            mbf2 = new mbf(sFCharacterSheetFeature.getName());
            arrayList.add(mbf2);
        }
        return arrayList.toArray(new mbf[arrayList.size()]);
    }

    private static final SFColorRGBA[] abc(String string) {
        if (string == null) {
            return new SFColorRGBA[0];
        }
        try {
            byte[] byArray = lqq.bev("bitmap/" + string);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            lqm lqm2 = new lqm();
            lqm2.aaa(byteArrayInputStream);
            if (lqm2.qlq() != 24) {
                throw new InvalidObjectException("expected 24 bits per pixel");
            }
            if (lqm2.ovu() != 1) {
                throw new InvalidObjectException("expected 1 pixel height");
            }
            byteArrayInputStream.close();
            byte[] byArray2 = lqm2.qlr();
            SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[lqm2.ovt()];
            int n = 0;
            for (int i = 0; i < sFColorRGBAArray.length; ++i) {
                int n2 = byArray2[n++] & 0xFF;
                int n3 = byArray2[n++] & 0xFF;
                int n4 = byArray2[n++] & 0xFF;
                sFColorRGBAArray[i] = new SFColorRGBA((float)n4 / 255.0f, (float)n3 / 255.0f, (float)n2 / 255.0f, 1.0f);
            }
            return sFColorRGBAArray;
        }
        catch (Exception exception) {
            nhv.aav(5, "SFCharacterCreatorDataConverter", "loadColorSliderColors() SliderBitmap [" + string + "] not found. Color customization wil not work. Error: " + String.valueOf(exception));
            return new SFColorRGBA[]{SFColorRGBA.BRIGHT_WHITE};
        }
    }

    static {
        aos = ner.dwb(6);
        aot = ner.dwb(6);
    }
}

