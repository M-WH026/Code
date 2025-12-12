import java.util.Random;
public class Generators {

    Random random = new Random();

    public void random_walk(int dim, double percentage_filled,Tile[][] grid){
        double target_filled = percentage_filled*dim*dim;
        Tile current_tile = grid[random.nextInt(dim)][random.nextInt(dim)];
        System.out.println(random.nextInt(dim));
        current_tile.Setweight(current_tile.Generate_randomweight());
        double current_filled = 1;
        while (current_filled<target_filled){
            current_tile=current_tile.Getneighbour(current_tile,1,dim,grid);
            if (current_tile.Getweight()==0){
                current_tile.Setweight(current_tile.Generate_randomweight());
                current_filled+=1;
            }


        }


    }

    public void dfs(Tile[][] Grid_Array, Tile start_tile, int dim){
        Stack stack = new Stack();
        stack.initialise(dim*dim);
        for (int i =0;i<dim;i++){
            for (int j=0;j<dim;j++){
                Grid_Array[i][j].Setweight(1000);
                Grid_Array[i][j].Setexplored(false);
            }

        }

        Tile current_node = start_tile;
        current_node.Setexplored(true);
        current_node.Setweight(current_node.Generate_randomweight());
        stack.push(current_node);

        while (stack.is_empty()==false){
            Tile neighbour = current_node.Getneighbour(current_node,2,dim,Grid_Array);
            if (neighbour.Getvalid()&&!(neighbour.Getexplored())){
                neighbour.Setweight(1);
                (neighbour.tile_between(neighbour,current_node,dim,Grid_Array)).Setweight(1);
                (neighbour.tile_between(neighbour,current_node,dim,Grid_Array)).Setexplored(true);
                neighbour.Setexplored(true);
                stack.push(neighbour);
                current_node = neighbour;
            }
            else {
                stack.pop();
                if (stack.is_empty()==false){
                    current_node=stack.peek();
                }
            }
        }
    }

}
