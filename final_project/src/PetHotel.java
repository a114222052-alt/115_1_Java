// 寵物旅館入住與費用管理系統 SDD
// 對應規格：US-1 登記入住（AC-1.1～1.4）、US-2 查詢入住資料（AC-2.1～2.3）、US-3 退房與費用計算（AC-3.1～3.3）

import java.util.ArrayList;

// 類別：PetHotel（旅館櫃台）
// 意義：整個系統的櫃台，管理「目前有哪些寵物住在旅館、由誰寄放、哪一天入住」。
// 作用：提供入住、退房、查詢三個功能，並負責檢查規格裡的每一條規則。
//       它只透過 Pet 與 Owner 這兩個型態工作，所以新增寵物種類（例如兔子）或飼主身分時，這個類別不必修改。
public class PetHotel {
    // activeStays：目前「住宿中」的紀錄。退房成功後，該筆紀錄會從這裡移除。
    private final ArrayList<StayRecord> activeStays = new ArrayList<>();

    // indexOfStay：用寵物編號找住宿紀錄在 activeStays 清單裡的位置。
    // 找到就回傳索引（0、1、2……）；整份清單都找不到就回傳 -1，代表「這隻寵物目前沒有住在旅館」。
    // 這和第 4 週在陣列裡找資料的寫法相同。
    private int indexOfStay(String petId) {
        for (int i = 0; i < activeStays.size(); i++) {
            if (activeStays.get(i).getPet().getId().equals(petId)) {
                return i;
            }
        }
        return -1;
    }

    // isStaying：回傳這個編號的寵物現在是不是住宿中。驗收檢查用它確認入住後變成住宿中、退房後不再住宿中。
    public boolean isStaying(String petId) {
        return indexOfStay(petId) != -1;
    }

    // countStays：算出某位飼主目前寄放了幾隻。用編號比對是不是同一位飼主。
    public int countStays(Owner owner) {
        int count = 0;
        for (StayRecord stay : activeStays) {
            if (stay.getOwner().getId().equals(owner.getId())) {
                count++;
            }
        }
        return count;
    }

    // getActiveStayCount：回傳目前全部住宿中的筆數。驗收檢查用它確認「被拒絕時狀態沒有改變」（R6）。
    public int getActiveStayCount() {
        return activeStays.size();
    }

    // checkIn：登記一隻寵物入住。
    // 規格 R4 規定一次只回報一個原因，依下列順序檢查，第一個不通過就拒絕並結束：
    //   1. 這隻寵物已經在住 → 拒絕（AC-1.2）
    //   2. 飼主已達寄宿上限 → 拒絕（AC-1.3、AC-1.4）
    // 全部通過才建立 StayRecord 放進 activeStays（AC-1.1）。被拒絕時不改變任何資料（R6）。
    public HotelResult checkIn(Owner owner, Pet pet, int day) {
        if (isStaying(pet.getId())) {
            return new HotelResult(false, "拒絕：" + pet.getId() + " 已有入住紀錄", 0);
        }
        if (countStays(owner) >= owner.getMaxPets()) {
            return new HotelResult(false, "拒絕：" + owner.getName() + " 已達寄宿上限 "
                    + owner.getMaxPets() + " 隻", 0);
        }

        activeStays.add(new StayRecord(pet, owner, day));
        return new HotelResult(true, "成功：" + owner.getName() + " 讓 " + pet.getLabel()
                + "入住，第" + day + "天入住，每晚 " + pet.getDailyFee() + " 元", 0);
    }

    // checkOut：登記一隻寵物退房，並計算住宿費。
    // 步驟：
    //   1. 在 activeStays 找這隻寵物的住宿紀錄。
    //   2. 找不到就拒絕（R5、AC-3.3）：不論是從沒入住，或已經退房了，都是「目前沒有入住紀錄」。
    //   3. 找到時算晚數與住宿費（R3、AC-3.1、AC-3.2），移除紀錄。
    // 輸入契約：day 不會早於入住日，所以這裡不檢查「退房比入住早」這種情況。
    public HotelResult checkOut(String petId, int day) {
        int index = indexOfStay(petId);
        if (index == -1) {
            return new HotelResult(false, "拒絕：" + petId + " 目前沒有入住紀錄", 0);
        }

        StayRecord stay = activeStays.get(index);
        int nights = stay.nightsOn(day);
        int fee = stay.getPet().calculateFee(nights);
        activeStays.remove(index);
        return new HotelResult(true, "成功：" + petId + " 退房，住 " + nights + " 晚，住宿費 "
                + fee + " 元", fee);
    }

    // stayLines（不帶參數）：把全部住宿中的紀錄轉成文字，一筆一行，依入住先後排列（AC-2.1）。
    public ArrayList<String> stayLines() {
        ArrayList<String> lines = new ArrayList<>();
        for (StayRecord stay : activeStays) {
            lines.add(formatStay(stay));
        }
        return lines;
    }

    // stayLines（帶 petId 參數）：和上一個方法同名，但只轉出這一隻寵物的紀錄（AC-2.2）。
    // 兩個方法名稱相同、參數不同，這就是第 10 週學的「過載」：呼叫端有沒有傳編號，決定執行哪一個版本。
    public ArrayList<String> stayLines(String petId) {
        ArrayList<String> lines = new ArrayList<>();
        for (StayRecord stay : activeStays) {
            if (stay.getPet().getId().equals(petId)) {
                lines.add(formatStay(stay));
            }
        }
        return lines;
    }

    // printStays（不帶參數）：印出全部住宿中紀錄；沒有任何紀錄時印「目前沒有入住紀錄」（AC-2.1、AC-2.3）。
    public void printStays() {
        printLines(stayLines(), "目前沒有入住紀錄");
    }

    // printStays（帶 petId 參數）：只印這一隻的紀錄；牠沒有住宿時印「<編號> 目前沒有入住紀錄」（AC-2.2、AC-2.3）。
    public void printStays(String petId) {
        printLines(stayLines(petId), petId + " 目前沒有入住紀錄");
    }

    // formatStay：把一筆紀錄排成規格規定的一行格式。
    // 例：「P001 狗「豆豆」｜王小明（一般飼主）｜第1天入住」
    private String formatStay(StayRecord stay) {
        Owner owner = stay.getOwner();
        return stay.getPet().getLabel() + "｜" + owner.getName() + "（" + owner.getTypeName() + "）｜第"
                + stay.getCheckInDay() + "天入住";
    }

    // printLines：兩個 printStays 共用的輸出步驟。清單是空的就印 emptyMessage，否則逐行印出。
    private void printLines(ArrayList<String> lines, String emptyMessage) {
        if (lines.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
