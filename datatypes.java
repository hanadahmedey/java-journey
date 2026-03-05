public class datatypes {
    public static void main(String[] args){
    /* datatypes 
    integer
    string
    float-supports values with one decimal place
    double-supports values with more than one decimal place e.g 3.142, 0.67
    The float and double data types can store fractional numbers. Note that you should end the value with an "f" for floats and "d" for doubles
    */
    int num = 7;
    String name = "hanad";
    float decimal = 6.77f;
    boolean mybool = true;
    char letter = 'd';
    System.out.println(num + name + decimal + mybool + letter);
    int items = 80;
    float costPeritem = 12.99f;
    float totalcost = items * costPeritem;
    char currency = '£';
    System.out.println("Number of items: "+ items);
    System.out.println("Cost per item: "+ costPeritem + currency);
    System.out.println("The total cost is: "+ totalcost + currency);


}}
