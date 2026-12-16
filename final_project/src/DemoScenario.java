// 寵物旅館入住與費用管理系統 SDD
// 對應規格：成果展示時照這個劇本操作，涵蓋入住、拒絕、查詢、退房與住宿費

import java.util.ArrayList;

// 類別：DemoScenario（展示情境）
// 意義：一段照天數排列的固定劇本：第 1 天王小明帶豆豆和咪咪入住，第 2 天陳小姐帶球球入住……
// 作用：成果展示時執行它，讓觀眾看到入住、拒絕、查詢、退房與住宿費都照規格運作。
//       劇本固定，每次執行的輸出都一樣，方便逐行比對。
//       （規格的「輸入契約」寫明本版不從鍵盤讀資料，所以不需要處理打錯字的情況。）
public class DemoScenario {
    // main：依天數執行劇本。每個動作印一行「第N天 動作 → 結果訊息」。
    public static void main(String[] args) {
        PetHotel hotel = new PetHotel();

        // pets：同一個 ArrayList<Pet> 同時放 Dog 和 Cat（多型）。
        ArrayList<Pet> pets = new ArrayList<>();
        pets.add(new Dog("P001", "豆豆"));
        pets.add(new Cat("P002", "咪咪"));
        pets.add(new Dog("P003", "球球"));
        Pet doudou = pets.get(0);
        Pet mimi = pets.get(1);
        Pet qiuqiu = pets.get(2);

        // owners：同一個 ArrayList<Owner> 同時放 RegularOwner 和 VipOwner（多型）。
        ArrayList<Owner> owners = new ArrayList<>();
        owners.add(new RegularOwner("R001", "王小明"));
        owners.add(new VipOwner("V001", "陳小姐"));
        Owner ming = owners.get(0);
        Owner chen = owners.get(1);

        System.out.println("=== 多型：同一份清單，各自回答價格與上限 ===");
        for (Pet pet : pets) {
            System.out.println(pet.getLabel() + " 每晚 " + pet.getDailyFee() + " 元");
        }
        for (Owner owner : owners) {
            System.out.println(owner.getName() + "（" + owner.getTypeName() + "）上限 " + owner.getMaxPets() + " 隻");
        }

        System.out.println("=== 寵物旅館 展示情境 ===");
        show("第1天 王小明讓 P001 入住", hotel.checkIn(ming, doudou, 1));
        show("第1天 王小明讓 P002 入住", hotel.checkIn(ming, mimi, 1));
        show("第2天 王小明讓 P003 入住", hotel.checkIn(ming, qiuqiu, 2));
        show("第2天 陳小姐讓 P003 入住", hotel.checkIn(chen, qiuqiu, 2));
        show("第2天 陳小姐讓 P001 入住", hotel.checkIn(chen, doudou, 2));

        System.out.println("--- 第2天 全部住宿中 ---");
        hotel.printStays();
        System.out.println("--- 第2天 查詢 P001 ---");
        hotel.printStays("P001");

        show("第3天 P001 退房", hotel.checkOut("P001", 3));
        show("第4天 P002 退房", hotel.checkOut("P002", 4));
        show("第4天 P003 退房", hotel.checkOut("P003", 4));
        show("第4天 P003 再退房一次", hotel.checkOut("P003", 4));

        System.out.println("--- 第4天 全部住宿中 ---");
        hotel.printStays();
        System.out.println("--- 第4天 查詢 P002 ---");
        hotel.printStays("P002");
    }

    // show：印出一行「動作說明 → 系統回覆的訊息」。
    private static void show(String action, HotelResult result) {
        System.out.println(action + " → " + result.getMessage());
    }
}