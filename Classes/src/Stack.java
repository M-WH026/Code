public class Stack {
    private int size;
    private int front_pointer;
    private int back_pointer;
    private Tile[] stack;

    public void initialise(int size){
        this.size=size;
        this.stack = new Tile[size];
        this.front_pointer = 0;
        this.back_pointer = 0;
        for (int i =0;i<size;i++){
            Tile temp_tile = new Tile();
            temp_tile.Setvalid(false);
            stack[i] = temp_tile;
        }
    }

    protected void Setfrontpointer(int front_pointer){
        this.front_pointer=front_pointer;
    }

    public int Getfrontpointer(){
        return this.front_pointer;
    }

    public int Getbackpointer(){
        return this.back_pointer;
    }

    protected boolean Check_full(){
        if (Getfrontpointer()-Getbackpointer()==(this.size-1)){
            return true;
        }
        else {
            return false;
        }
    }

    public Tile pop(){
        int current_front = Getfrontpointer();
        Setfrontpointer((current_front-1));
        return this.stack[current_front-1];

    }

    public void push(Tile tile){
        if (Check_full() == false){
            int current_front = Getfrontpointer();
            this.stack[current_front] = tile;
            Setfrontpointer(current_front+1);

        }
    }

    public boolean is_empty(){
        if (this.front_pointer==this.back_pointer){
            return true;
        }
        else {
            return false;
        }
    }

    public Tile peek(){
        return this.stack[(this.front_pointer)-1];
    }
}
