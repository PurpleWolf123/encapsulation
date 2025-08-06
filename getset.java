 class Main {
    private String name;
    public String getName(){
        return name;
    }
    public void setname(String name){
        this.name=name;

    }
}
class Test{
    public static void main(String[] args){
        Student s = new Student();
        s.setName("Kareem");
        System.out.println(s.getName());
    }
}
