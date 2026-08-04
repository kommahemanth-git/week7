public class Box {
        double width,height,depth;
        Box(double width,double height,double depth){
            this.width=width;
            this.height=height;
            this.depth=depth;
        }
         double  getvolume(){
            return (width*depth*height);

        }
        public static void main(String[] args){
            Box b=new Box(5,6,7);
            System.out.println("volume of the box="+b.getvolume());
        }
}
