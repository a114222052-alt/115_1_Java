// 寵物旅館入住與費用管理系統 SDD
// 對應規格：R3（晚數 = 退房日 − 入住日，同日最少算 1 晚）；AC-3.1、AC-3.2

// 類別：StayRecord（一筆住宿紀錄）
// 意義：「哪位飼主、讓哪一隻寵物、在第幾天入住」這三件事合起來就是一筆住宿紀錄。
// 作用：入住成功時由 PetHotel 建立，放進「住宿中清單」；退房時從清單移除。
//       住了幾晚的算法集中寫在這裡，PetHotel 不必自己算。
public class StayRecord {
    // pet：入住的寵物。型態是 Pet，所以狗、貓都能放進來。
    private final Pet pet;
    // owner：寄放的飼主。型態是 Owner 介面，所以一般飼主、會員都能放進來。
    private final Owner owner;
    // checkInDay：入住那天是第幾天，例如第 1 天。
    private final int checkInDay;

    // 建構子：建立一筆住宿紀錄。
    public StayRecord(Pet pet, Owner owner, int checkInDay) {
        this.pet = pet;
        this.owner = owner;
        this.checkInDay = checkInDay;
    }

    // getPet：回傳入住的寵物。
    public Pet getPet() {
        return pet;
    }

    // getOwner：回傳寄放的飼主。
    public Owner getOwner() {
        return owner;
    }

    // getCheckInDay：回傳入住日。
    public int getCheckInDay() {
        return checkInDay;
    }

    // nightsOn：如果在 checkOutDay 這天退房，住了幾晚。
    // 規格 R3：晚數 = 退房日 − 入住日；同一天入住、同一天退房算 1 晚（最少 1 晚）。
    // 例：第 1 天入住、第 3 天退房 → 2 晚；第 4 天入住、第 4 天退房 → 差 0，改算 1 晚。
    public int nightsOn(int checkOutDay) {
        int nights = checkOutDay - checkInDay;
        if (nights < 1) {
            return 1;
        }
        return nights;
    }
}
