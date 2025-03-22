package map;


import java.util.Map;

import util.Board;

public class testMain {
    private static final int MIN_X = 10;
        private static final int MIN_Y = 10;
        private static final int MAX_X = 52;
        private static final int MAX_Y = 52;

     public static void usage(){
        System.out.println("Usage: java BuildingMain <xAxis> <yAxis>");
        System.out.println("  où <xAxis>(int>10) et <yAxis>(int>10) correspondent aux longueurs des axes x et y du plateau.");
        System.exit(0);
    }

    public static void main(String[] args) {

         if (args.length != 2) {
            testMain.usage();
        }
        int x = 10;
        int y = 10;
        try {
            x = Integer.parseInt(args[0]);
            y = Integer.parseInt(args[1]);
            if (x < MIN_X || MAX_X < x || y < MIN_Y || MAX_Y < y) {
                testMain.usage();
            }
        } catch (NumberFormatException e) {
            testMain.usage();
        }

        CreateMap create = new CreateMap();
        Board board = new Board(x, y);

        try {
            create.generateMap(board);
            System.out.println(board.displayableGrid());
        } catch (Exception e) {
            System.out.println(e);
        }

        IslandDetector detector = new IslandDetector(board);
        try {
            detector.detectIslands();
           
        } catch (Exception e) {
            System.out.println(e);
        }

        for(Map.Entry<String, java.util.List<util.Position>> entry : detector.getIslands().entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
