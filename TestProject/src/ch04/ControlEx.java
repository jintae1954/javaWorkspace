package ch04;

import java.util.Scanner;

public class ControlEx {

    static class Product {
        String name;
        int price;

        Product(String name, int price) {
            this.name = name;
            this.price = price;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        printProductMenu();

        int productNo = inputInt(sc, "상품번호 입력 : ");
        Product product = selectProduct(productNo);

        if (product == null) {
            System.out.println("잘못 입력하였습니다. 종료합니다.");
            sc.close();
            return;
        }

        int quantity = inputInt(sc, "주문 수량 입력 : ");

        int orderAmount = calcOrderAmount(product.price, quantity);
        int discount = calcDiscount(orderAmount);
        int totalPay = calcTotalPay(orderAmount, discount);

        printShowOrder(product, quantity, orderAmount, discount, totalPay);

        sc.close();
    }

    // 1) 출력
    private static void printProductMenu() {
        System.out.println("******** 상품 정보 ********");
        System.out.println("1 노트북 : 1,200,000 원");
        System.out.println("2 디지털카메라 : 400,000 원");
        System.out.println("**************************");
    }

    // 2) 입력
    private static int inputInt(Scanner sc, String message) {
        System.out.print(message);
        return sc.nextInt();
    }

    // 3) 상품 선택 (switch)
    private static Product selectProduct(int productNo) {
        switch (productNo) {
            case 1:
                return new Product("노트북", 1_200_000);
            case 2:
                return new Product("디지털카메라", 400_000);
            default:
                return null;
        }
    }

    // 4) 주문액 계산
    private static int calcOrderAmount(int price, int quantity) {
        return price * quantity;
    }

    // 5) 할인액 계산
    private static int calcDiscount(int orderAmount) {
        if (orderAmount >= 1_000_000) {
            return orderAmount * 10 / 100;
        } else if (orderAmount >= 500_000) {
            return orderAmount * 5 / 100;
        }
        return 0;
    }

    // 6) 총지불액 계산
    private static int calcTotalPay(int orderAmount, int discount) {
        return orderAmount - discount;
    }

    // 7) 주문 내용 출력
    private static void printShowOrder(Product product, int quantity, int orderAmount, int discount, int totalPay) {
        System.out.println("******** 주문 내용 ********");
        System.out.println("상품명 : " + product.name);
        System.out.println("가격 : " + product.price + " 원");
        System.out.println("주문 수량 : " + quantity + " 개");
        System.out.println("주문액 : " + orderAmount + " 원");
        System.out.println("할인액 : " + discount + " 원");
        System.out.println("총지불액 : " + totalPay + " 원");
    }
}

