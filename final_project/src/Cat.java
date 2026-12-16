// 寵物旅館入住與費用管理系統 SDD
// 對應規格：R1（貓每晚 600 元）；AC-1.1、AC-3.2

// 類別：Cat（貓，Pet 的子類別）
// 意義：住在旅館的貓。
// 作用：和 Dog 一樣，只回答種類名稱與每晚住宿費，其餘都繼承自 Pet。
public class Cat extends Pet {
    // 建構子：把編號與名稱交給父類別 Pet 的建構子保存。
    public Cat(String id, String name) {
        super(id, name);
    }

    // getTypeName：貓的種類名稱固定是「貓」。
    @Override
    public String getTypeName() {
        return "貓";
    }

    // getDailyFee：規格 R1 規定貓每晚 600 元。
    @Override
    public int getDailyFee() {
        return 600;
    }
}
