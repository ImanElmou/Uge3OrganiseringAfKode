//Opgave 3 Price Calculator


double applyDiscount (double price, double discountPercent){
    return price * (1 - discountPercent/ 100);

}

double addTax (double price) {
    return price * 1.25;

}

double calculateFinalPrice(double basePrice, double discountPercent){
    double priceAfterDiscount = applyDiscount(basePrice,discountPercent);
    double finalPrice = addTax(priceAfterDiscount);
    return finalPrice;
}



void main (){
    double finalPrice = calculateFinalPrice(500,20);
    System.out.println("Slutpris:" + finalPrice + "kr.");

//BasePrice + Tax + Discount = Output 500.0kr.

}
