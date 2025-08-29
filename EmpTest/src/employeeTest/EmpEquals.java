package employeeTest;

public class EmpEquals {
    
    int id;
    String name;
    
    EmpEquals(int id, String name) {
        this.id = id;
        this.name = name;        
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // same reference check
        if (obj == null || getClass() != obj.getClass()) return false; // null or diff class
        EmpEquals e = (EmpEquals) obj;
        return this.id == e.id && this.name.equals(e.name);
    }
    
    public static void main(String[] args) {
        EmpEquals e1 = new EmpEquals(1, "Nagarjuna");
        EmpEquals e2 = new EmpEquals(1, "Nagarjuna");
        EmpEquals e3 = new EmpEquals(2, "Reddy");

        System.out.println(e1.equals(e2)); // true
        System.out.println(e1.equals(e3)); // false
    }
}

