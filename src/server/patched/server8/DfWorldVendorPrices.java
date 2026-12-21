import org.w3c.dom.Element;
import org.w3c.dom.Node;


public final class DfWorldVendorPrices {
    private DfWorldVendorPrices() {}

    public static float read(Node node) {
        if (!(node instanceof Element)) return 0;
        String price=((Element)node).getAttribute("WorldBuilderGoldPrice");
        if (!price.matches("[1-9][0-9]{0,6}")) return 0;
        int amount=Integer.parseInt(price);
        return amount<=1_000_000 ? amount : 0;
    }

    public static float effective(float nativePrice,float override) {
        return override>0 ? override : nativePrice;
    }
}
