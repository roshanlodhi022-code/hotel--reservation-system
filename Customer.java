public class Customer {
    // variable

    int customerid;
    String customerName;
    String customerMOBILENo;
    String customerEmailID;
 // constractor

Customer(int customerid,String customerName,String customerMOBILENo,String customerEmailID){
        this.customerid = customerid;
        this.customerName = customerName;
        this.customerMOBILENo = customerMOBILENo;
        this.customerEmailID = customerEmailID;
}

// display customer detail

void displayCustumer(){
         

System.out.println("customerid"+ customerid);
System.out.println("customerName"+ customerName);
System.out.println("customerMOBILENo"+ customerMOBILENo);
System.out.println("customerEmailID"+ customerEmailID);


}




}
