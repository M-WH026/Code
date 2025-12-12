import java.util.Random;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int size = 6;
        Tile testing_tile = new Tile();
        Tile[][] testing_grid = testing_tile.create_empty_grid(size);
        for (int i =0;i<size;i++){
            for (int j = 0;j<size;j++){
                System.out.println(testing_grid[i][j].Getweight());
                System.out.println("MWAAAAAAAAH");
            }
        }
        Generators test_gen = new Generators();
        test_gen.dfs(testing_grid,testing_grid[0][0],size);
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println("");

        for (int i =0;i<size;i++){
            for (int j = 0;j<size;j++){
                System.out.println(testing_grid[i][j].Getweight());
                System.out.println("AAAAAAAAAHHHHHHHH");
            }
        }



    }
}