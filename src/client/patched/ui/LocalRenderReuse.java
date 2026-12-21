import spenefett.util.SFColorRGBA;

/** Avoid native submissions only for equivalent, fully known styles and unchanged base tint. */
public final class LocalRenderReuse {
    public static boolean same(kwy current,kwy requested,SFColorRGBA tint) {
        if(requested==null || !requested.baqa.equals(tint))return false;
        if(current==requested)return true;
        if(current==null || current.getClass()!=requested.getClass())return false;
        Class<?> type=current.getClass();
        return (type==kxa.class || type==kwz.class) && current.equals(requested);
    }
    private LocalRenderReuse(){}
}
