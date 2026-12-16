// 寵物旅館入住與費用管理系統 SDD
// 對應規格：R1（每晚住宿費依種類）；AC-1.1、AC-3.1、AC-3.2

// 類別：Pet（寵物的共同父類別，抽象類別）
// 意義：旅館裡每一隻寵物，不論是狗或貓，都有編號與名稱。
// 作用：把共同的資料與行為寫在這裡一次；「每晚住宿費」因種類而不同，
//       所以 getDailyFee 宣告成抽象方法，交給 Dog、Cat 各自決定。
//       PetHotel 只認得 Pet，不必知道手上拿的是狗還是貓，這就是多型。
public abstract class Pet {
    // id：寵物編號，例如 "P001"。建立後不會改變，所以加上 final。
    private final String id;
    // name：寵物名稱，例如「豆豆」，只用來顯示。
    private final String name;

    // 建構子：建立一隻寵物，記下編號與名稱。
    public Pet(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // getId：回傳寵物編號。PetHotel 用它判斷這隻寵物是不是已經入住。
    public String getId() {
        return id;
    }

    // getName：回傳寵物名稱，訊息與列表顯示用。
    public String getName() {
        return name;
    }

    // getTypeName：回傳種類的中文名稱，例如「狗」。每個子類別回傳自己的名稱。
    public abstract String getTypeName();

    // getDailyFee：回傳每晚住宿費。規格 R1 規定狗 800 元、貓 600 元，由子類別各自回答。
    public abstract int getDailyFee();

    // calculateFee：依住宿晚數算出住宿費。
    // 算法對所有寵物都一樣：晚數乘上「每晚住宿費」，所以寫在父類別一次就好；
    // 每晚住宿費由 getDailyFee() 決定，執行時會呼叫實際物件（Dog 或 Cat）覆寫的版本。
    // 例：狗住 2 晚 → 2 × 800 = 1600 元；貓住 3 晚 → 3 × 600 = 1800 元。
    public int calculateFee(int nights) {
        return nights * getDailyFee();
    }

    // getLabel：回傳「編號 種類「名稱」」，例如「P001 狗「豆豆」」，訊息與列表共用。
    public String getLabel() {
        return id + " " + getTypeName() + "「" + name + "」";
    }
}
