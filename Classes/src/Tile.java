import java.util.Random;
import java.lang.Math;

public class Tile {

    private int tile_number;
    private int shortest_weight;
    private boolean explored;
    private int weight;
    private boolean valid=true;




    public int Getshortest_weight(){
        return this.shortest_weight;
    }

    public int Gettile_number(){
        return this.tile_number;
    }

    public boolean Getexplored(){
        return this.explored;
    }

    public int Getweight(){
        return this.weight;
    }

    public boolean Getvalid(){
        return this.valid;
    }







    public void Setshortest_weight(int shortest_weight){
        this.shortest_weight=shortest_weight;
    }

    public void Setexplored(boolean explored){
        this.explored=explored;
    }

    protected void Settile_number(int tile_number){
        this.tile_number=tile_number;
    }

    public void Setweight(int weight){
        this.weight=weight;
    }

    public void Setvalid(boolean valid){
        this.valid=valid;
    }



    public Tile[][] create_empty_grid(int dimensions){
        Tile[][] tile_array = new Tile[dimensions][dimensions];
        int count = 0;
       for (int i =0;i<dimensions;i++){
           for (int j=0;j<dimensions;j++){
               Tile tile = new Tile();
               tile.Setweight(0);
               tile.Settile_number(count);
               tile_array[i][j]=tile;
               count+=1;
           }
       }
        return tile_array;
    }

    Random random = new Random();
    int[] weights = {1,5,10,25,50,100};
    public int Generate_randomweight(){
        return weights[random.nextInt(6)];
    }

    public Tile find_tile(int number, int dimensions, Tile[][] grid){
        int x_coord = number%dimensions;
        int y_coord = number/dimensions;
        return grid[x_coord][y_coord];

    }

    public Tile Getneighbour(Tile chosen_tile,int distance_away,int dimensions, Tile[][] grid){
        int x_coord = chosen_tile.Gettile_number()%(dimensions);
        int y_coord = chosen_tile.Gettile_number()/(dimensions);
        int[] neighbours = {-1,-1,-1,-1};

        if ((y_coord-distance_away)>=0){
            neighbours[0]= chosen_tile.Gettile_number()-dimensions;
        }
        if ((x_coord-distance_away)>=0){
            neighbours[1]= chosen_tile.Gettile_number()-1;

        }
        if ((y_coord+distance_away)<=(dimensions-1)){
            neighbours[2]=chosen_tile.Gettile_number()+dimensions;

        }
        if ((x_coord+distance_away)<=(dimensions-1)){
            neighbours[3]= chosen_tile.Gettile_number()+1;
        }
        Tile result = new Tile();
        result.Setvalid(false);
        boolean tile_found = false;
        while (!tile_found){
            int tempindex = random.nextInt(4);
           if (neighbours[tempindex]!=-1){
               result=find_tile(neighbours[tempindex],dimensions,grid);
               tile_found=true;
           }
        }
        return result;



    }

    public Tile tile_between(Tile tile1, Tile tile2, int dim, Tile[][] grid){
        int tile1_tilenumber = tile1.Gettile_number();
        int tile2_tilenumber = tile2.Gettile_number();
        int tile1_x = tile1_tilenumber%dim;
        int tile1_y = tile1_tilenumber/dim;
        int tile2_x = tile2_tilenumber%dim;
        int tile2_y = tile2_tilenumber/dim;
        int findx=0;
        int findy=0;
        if (tile1_x!=tile2_x){
            findx = Math.abs(tile2_x-tile1_x);
            findy = tile1_y;
        }
        if (tile1_y!=tile2_y){
            findy = Math.abs(tile2_y-tile1_y);
            findx = tile1_x;
        }
        return grid[findx][findy];

    }


}
