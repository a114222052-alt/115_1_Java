// 寵物旅館入住與費用管理系統 SDD
// 對應規格：spec.md 的全部驗收條件（AC）。每個 acXX 方法對應一條 AC。

import java.util.ArrayList;

// 類別：AcceptanceCheck（驗收檢查程式）
// 意義：SDD 的最後一步是「對照規格驗收」。這支程式把 spec.md 的每一條 AC 寫成一段檢查，
//       執行後逐條印出 PASS 或 FAIL，最後印出通過幾條。
// 作用：AI 改了程式之後，不是看 AI 說「我改好了」，而是重新執行這支程式，看全部 AC 是否仍然 PASS。
//       只用 if 與 boolean 判斷，不需要任何測試工具：每條 AC 的「預期」寫成一個 true／false 條件。
// 注意：每條 AC 都建立一個全新的 PetHotel 與新的寵物、飼主，讓每條檢查互不影響，前一條的入住不會干擾下一條。
public class AcceptanceCheck {
    // passed、total：記錄目前通過幾條、總共檢查幾條。用 static 是因為整支程式只有一份統計。
    private static int passed = 0;
    private static int total = 0;

    // main：依規格順序執行每一條 AC 的檢查，最後印出總結。
    public static void main(String[] args) {
        System.out.println("=== 寵物旅館 驗收檢查（spec v1.1）===");
        ac11();
        ac12();
        ac13();
        ac14();
        ac21();
        ac22();
        ac23();
        ac31();
        ac32();
        ac33();
        System.out.println("=== 通過 " + passed + " / " + total + " 條 ===");
    }

    // check：記錄一條 AC 的結果。condition 為 true 印 PASS，否則印 FAIL。
    // description 寫「這條 AC 在檢查什麼」，讓失敗時一眼就知道是哪一條規格沒做到。
    private static void check(String acId, String description, boolean condition) {
        total++;
        if (condition) {
            passed++;
            System.out.println("PASS " + acId + " " + description);
        } else {
            System.out.println("FAIL " + acId + " " + description);
        }
    }

    // 驗收用寵物：P001 豆豆（狗）、P002 咪咪（貓）、P003 球球（狗）、P004 奶茶（貓）、P005 小黑（狗）。
    // 每次呼叫都建立新的物件，避免不同 AC 之間互相影響。
    private static Pet p001() {
        return new Dog("P001", "豆豆");
    }

    private static Pet p002() {
        return new Cat("P002", "咪咪");
    }

    private static Pet p003() {
        return new Dog("P003", "球球");
    }

    private static Pet p004() {
        return new Cat("P004", "奶茶");
    }

    private static Pet p005() {
        return new Dog("P005", "小黑");
    }

    // 驗收用飼主：王小明（一般飼主）、陳小姐（會員）。
    private static Owner ming() {
        return new RegularOwner("R001", "王小明");
    }

    private static Owner chen() {
        return new VipOwner("V001", "陳小姐");
    }

    // AC-1.1：王小明第 1 天讓 P001 入住、第 2 天讓 P002 入住 → 兩次都成功，訊息含每晚費用（狗 800、貓 600），住宿中共 2 筆。
    private static void ac11() {
        PetHotel hotel = new PetHotel();
        Owner ming = ming();
        HotelResult first = hotel.checkIn(ming, p001(), 1);
        HotelResult second = hotel.checkIn(ming, p002(), 2);
        check("AC-1.1", "入住成功、訊息與每晚費用正確、住宿中共2筆",
                first.isSuccess()
                        && first.getMessage().equals("成功：王小明 讓 P001 狗「豆豆」入住，第1天入住，每晚 800 元")
                        && second.isSuccess()
                        && second.getMessage().equals("成功：王小明 讓 P002 貓「咪咪」入住，第2天入住，每晚 600 元")
                        && hotel.getActiveStayCount() == 2);
    }

    // AC-1.2：王小明已住滿 2 隻（含 P001），他再入住 P001 → 依 R4 回報「已有入住紀錄」，不是上限；
    // 另測陳小姐入住 P001 → 同樣拒絕。兩次拒絕後住宿中仍是 2 筆。
    private static void ac12() {
        PetHotel hotel = new PetHotel();
        Owner ming = ming();
        hotel.checkIn(ming, p001(), 1);
        hotel.checkIn(ming, p002(), 2);
        HotelResult byOwner = hotel.checkIn(ming, p001(), 3);
        HotelResult byOther = hotel.checkIn(chen(), p001(), 3);
        check("AC-1.2", "已在住的寵物不能再入住，先回報已有入住紀錄、筆數不變",
                !byOwner.isSuccess()
                        && byOwner.getMessage().equals("拒絕：P001 已有入住紀錄")
                        && !byOther.isSuccess()
                        && byOther.getMessage().equals("拒絕：P001 已有入住紀錄")
                        && hotel.getActiveStayCount() == 2);
    }

    // AC-1.3：一般飼主王小明已住 2 隻，入住第 3 隻 P003 → 拒絕，上限 2 隻，筆數不變。
    private static void ac13() {
        PetHotel hotel = new PetHotel();
        Owner ming = ming();
        hotel.checkIn(ming, p001(), 1);
        hotel.checkIn(ming, p002(), 2);
        HotelResult result = hotel.checkIn(ming, p003(), 3);
        check("AC-1.3", "一般飼主第3隻被拒絕、上限2隻、筆數不變",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：王小明 已達寄宿上限 2 隻")
                        && hotel.getActiveStayCount() == 2);
    }

    // AC-1.4：會員陳小姐已住 2 隻，入住第 3、4 隻都成功；第 5 隻 P005 被拒絕，上限 4 隻，筆數維持 4。
    private static void ac14() {
        PetHotel hotel = new PetHotel();
        Owner chen = chen();
        hotel.checkIn(chen, p001(), 1);
        hotel.checkIn(chen, p002(), 1);
        HotelResult third = hotel.checkIn(chen, p003(), 2);
        HotelResult fourth = hotel.checkIn(chen, p004(), 2);
        boolean fourStays = hotel.getActiveStayCount() == 4;
        HotelResult fifth = hotel.checkIn(chen, p005(), 3);
        check("AC-1.4", "會員可住4隻、第5隻被拒絕、上限4隻、筆數維持4",
                third.isSuccess()
                        && fourth.isSuccess()
                        && fourStays
                        && !fifth.isSuccess()
                        && fifth.getMessage().equals("拒絕：陳小姐 已達寄宿上限 4 隻")
                        && hotel.getActiveStayCount() == 4);
    }

    // AC-2.1：王小明第 1 天入住 P001、陳小姐第 2 天入住 P002 → 查詢全部得到兩行，依入住先後，格式正確。
    private static void ac21() {
        PetHotel hotel = new PetHotel();
        hotel.checkIn(ming(), p001(), 1);
        hotel.checkIn(chen(), p002(), 2);
        ArrayList<String> lines = hotel.stayLines();
        check("AC-2.1", "全部列表兩行、依入住先後、格式正確",
                lines.size() == 2
                        && lines.get(0).equals("P001 狗「豆豆」｜王小明（一般飼主）｜第1天入住")
                        && lines.get(1).equals("P002 貓「咪咪」｜陳小姐（會員）｜第2天入住"));
    }

    // AC-2.2：同 AC-2.1 的情況，查詢 P001 → 只列出 P001 的一行。
    private static void ac22() {
        PetHotel hotel = new PetHotel();
        hotel.checkIn(ming(), p001(), 1);
        hotel.checkIn(chen(), p002(), 2);
        ArrayList<String> lines = hotel.stayLines("P001");
        check("AC-2.2", "指定編號只列出該隻的1行",
                lines.size() == 1
                        && lines.get(0).equals("P001 狗「豆豆」｜王小明（一般飼主）｜第1天入住"));
    }

    // AC-2.3：沒有任何寵物入住時 → 兩種查詢都得到空清單
    // （printStays 會印「目前沒有入住紀錄」、printStays("P003") 會印「P003 目前沒有入住紀錄」）。
    private static void ac23() {
        PetHotel hotel = new PetHotel();
        check("AC-2.3", "沒有入住紀錄時兩種查詢都是空的",
                hotel.stayLines().isEmpty() && hotel.stayLines("P003").isEmpty());
    }

    // AC-3.1：P001（狗）第 1 天入住、第 3 天退房 → 住 2 晚、1600 元；
    // P001 不再住宿中，而且之後可以再次入住（第 4 天）。
    private static void ac31() {
        PetHotel hotel = new PetHotel();
        Owner ming = ming();
        hotel.checkIn(ming, p001(), 1);
        HotelResult result = hotel.checkOut("P001", 3);
        boolean notStaying = !hotel.isStaying("P001");
        HotelResult again = hotel.checkIn(ming, p001(), 4);
        check("AC-3.1", "狗住2晚1600元、退房後不在住宿中、可再次入住",
                result.isSuccess()
                        && result.getMessage().equals("成功：P001 退房，住 2 晚，住宿費 1600 元")
                        && result.getFee() == 1600
                        && notStaying
                        && again.isSuccess());
    }

    // AC-3.2：P002（貓）第 2 天入住、第 5 天退房 → 住 3 晚、1800 元；
    // 另測 P003（狗）第 4 天入住、同一天退房 → 依 R3 最少算 1 晚、800 元。
    private static void ac32() {
        PetHotel hotel = new PetHotel();
        Owner ming = ming();
        hotel.checkIn(ming, p002(), 2);
        HotelResult cat = hotel.checkOut("P002", 5);
        hotel.checkIn(ming, p003(), 4);
        HotelResult sameDay = hotel.checkOut("P003", 4);
        check("AC-3.2", "貓住3晚1800元、同日退房最少算1晚800元",
                cat.isSuccess()
                        && cat.getMessage().equals("成功：P002 退房，住 3 晚，住宿費 1800 元")
                        && cat.getFee() == 1800
                        && sameDay.isSuccess()
                        && sameDay.getMessage().equals("成功：P003 退房，住 1 晚，住宿費 800 元")
                        && sameDay.getFee() == 800);
    }

    // AC-3.3：P003 沒有入住紀錄，退房 → 拒絕，住宿中筆數不變；
    // 另測 P001 退房後再退房一次 → 同樣拒絕。
    private static void ac33() {
        PetHotel hotel = new PetHotel();
        hotel.checkIn(ming(), p001(), 1);
        HotelResult neverIn = hotel.checkOut("P003", 2);
        boolean unchanged = hotel.getActiveStayCount() == 1;
        hotel.checkOut("P001", 2);
        HotelResult twice = hotel.checkOut("P001", 2);
        check("AC-3.3", "沒有入住紀錄不能退房、重複退房也被拒絕、筆數不變",
                !neverIn.isSuccess()
                        && neverIn.getMessage().equals("拒絕：P003 目前沒有入住紀錄")
                        && unchanged
                        && !twice.isSuccess()
                        && twice.getMessage().equals("拒絕：P001 目前沒有入住紀錄")
                        && hotel.getActiveStayCount() == 0);
    }
}
