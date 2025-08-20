public class DeclerationStringBuilder {
    public static void main(String[] args) {
        StringBuilder name = new StringBuilder("Ibrahiem");
        System.out.println(name);

        // char at index 0
        System.out.println(name.charAt(2));

        // set chat at index
        name.setCharAt(5,'e');
        System.out.println(name);

        // insert at index
        name.insert(3,'a');
        System.out.println(name);

        // delete any char or substring (* last index is non enclusive)
        name.deleteCharAt(3);
        System.out.println(name);

        name.delete(2,5);
        System.out.println(name);

        // append
        name.append('s');
        System.out.println(name);
    }
}
