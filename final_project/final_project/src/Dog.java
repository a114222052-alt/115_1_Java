// 寵物旅館入住與費用管理系統 SDD
// 對應規格：R1（狗每晚 800 元）；AC-1.1、AC-3.1

// 類別：Dog（狗，Pet 的子類別）
// 意義：住在旅館的狗。
// 作用：只需要回答兩個問題：種類叫什麼、每晚住宿費多少。
//       編號、名稱與費用計算都繼承自 Pet，這裡不用重寫。
public class Dog extends Pet {
    // 建構子：把編號與名稱交給父類別 Pet 的建構子保存。
    public Dog(String id, String name) {
        super(id, name);
    }

    // getTypeName：狗的種類名稱固定是「狗」。
    @Override
    public String getTypeName() {
        return "狗";
    }

    // getDailyFee：規格 R1 規定狗每晚 800 元。
    @Override
    public int getDailyFee() {
        return 800;
    }
}
