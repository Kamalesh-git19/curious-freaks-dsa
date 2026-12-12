class Main {
    public static void main(String[] args) {
        int a=18,b=12;
        if(a==0){
            System.out.println(b);
        }
        if(b==0){
            System.out.println(a);
        }
        while(a!=b){
            if(a>b)
                a=a-b;
            if(b>a)
                b=b-a;
        }
        System.out.println("GCD=" + a);
    }
}
