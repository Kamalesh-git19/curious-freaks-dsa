class Main {
    public static void main(String[] args) {
        int a=160,b=140,c=180;
        int result;
        if(a > b && a > c){
            result = b > c ? b : c;
        }
        else if(b > a && b > c){
            result = a > c ? a : c;
        }
         else{
            result = a > b ? a : b;
        }
        System.out.println("Middle Number = " + result);
    }
}
        
