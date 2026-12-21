
public final class DfCoffinFit {
    public static float[] center(String model){
        switch(model){
            case "hum_m":return new float[]{.038041f,-.163452f,-.134150f};
            case "hum_f":return new float[]{.050693f,-.149674f,-.124266f};
            case "alfar_m":return new float[]{-.013043f,-.192500f,-.088566f};
            case "alfar_f":return new float[]{.049750f,-.138249f,-.110319f};
            case "dwarf_m":return new float[]{-.008481f,-.222745f,.014175f};
            case "dwarf_f":return new float[]{-.038195f,-.179035f,-.080563f};
            case "mirdain_m":return new float[]{.041718f,-.154395f,-.109210f};
            case "mirdain_f":return new float[]{.058280f,-.135896f,-.136656f};
            case "mahirim_m":return new float[]{-.064593f,-.219824f,.017550f};
            case "mahirim_f":return new float[]{-.042911f,-.183314f,-.024964f};
            case "ork_m":return new float[]{-.045498f,-.180661f,-.049254f};
            case "ork_f":return new float[]{-.004327f,-.225414f,-.004960f};
            default:throw new IllegalArgumentException("Unknown coffin fit: "+model);
        }
    }
}
