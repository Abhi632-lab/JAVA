public class string {
    public static void main(String[] args) {
        String name = "Anuj";
        String samename = "Anuj";
        String newName = new String( "Anuj");
        System.out.println(name);
        System.out.println(newName);

        System.out.println("Anuj kumar");

//        if (name == samename){
//            System.out.println("Both are same");
//        }
//
//        if (name == samename){
//            System.out.println("Both are same");
//        } else {
//            System.out.println("both are not same name");
//        }
        if(name.equals(newName)){
            System.out.println("same");
        }else{
            System.out.println("not same");
        }
    }
}
