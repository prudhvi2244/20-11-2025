class Customer{

    @Override
    public boolean equals(Object obj) {
        Customer c=(Customer)obj; // Explicit Type Casting
        if (this==c) {
            return true;
        }
        if(c==null || this.getClass()!=c.getClass()){
            return false;
        }
        return true;
    }

    public static void main(String[] args) {


        Customer c1=new Customer();
        Customer c2=new Customer();

        System.out.println(c1.equals(null));
        
        // Integer i1=Integer.valueOf(101111);
        // Integer i2=Integer.valueOf(101111);
        // // == operator meant for reference comparison
        // // It will check whether both references are pointing to same object or not
        // System.out.println(i1==i2);//false

    }
    
}