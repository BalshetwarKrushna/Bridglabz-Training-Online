public class AreaOverlap{
    public static void main(String[] args) {

        int x1 = Integer.parseInt(args[0]);
        int y1 = Integer.parseInt(args[1]);
        int x2 = Integer.parseInt(args[2]);
        int y2 = Integer.parseInt(args[3]);

        int x3 = Integer.parseInt(args[4]);
        int y3 = Integer.parseInt(args[5]);
        int x4 = Integer.parseInt(args[6]);
        int y4 = Integer.parseInt(args[7]);

        int width = Math.min(x2, x4) - Math.max(x1, x3);

        int height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {

            int area = width * height;

            System.out.println("Zones Overlap: Yes | Overlap Area: "
                    + area + " sq.m");

        } else {

            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }
    }
}