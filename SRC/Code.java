//  Opgave 1 Bank Account:

double balance = 0;
String accountName;

void deposit100(){
    balance +=100;

}

void withdraw50(){
    balance -=50;
}

void printBalance(){
    System.out.println(accountName + " " + "current balance: " + "" + balance + "" + "kr.");

}

void main (){
    accountName= "Iman";

    deposit100();
    deposit100();
    withdraw50();
    printBalance();

}
