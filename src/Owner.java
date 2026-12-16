// 寵物旅館入住與費用管理系統 SDD
// 對應規格：R2（一般飼主最多 2 隻、會員最多 4 隻）；AC-1.3、AC-1.4

// 介面：Owner（飼主）
// 意義：凡是能把寵物寄放在旅館的人，都要能回答「你是誰」「你是哪一種身分」「你最多能同時寄放幾隻」。
// 作用：PetHotel 只透過 Owner 介面和飼主打交道，不必知道對方是一般飼主還是會員。
//       一般飼主與會員之間沒有共同的資料要繼承，只是「都會回答這幾個問題」，所以用介面，不用抽象類別。
public interface Owner {
    // getId：回傳飼主編號，例如 "R001"。PetHotel 用它判斷兩筆入住是不是同一位飼主。
    String getId();

    // getName：回傳飼主姓名，訊息與列表顯示用。
    String getName();

    // getTypeName：回傳身分名稱，例如「一般飼主」或「會員」。
    String getTypeName();

    // getMaxPets：回傳這位飼主最多可以同時寄放幾隻寵物。一般飼主 2 隻、會員 4 隻。
    int getMaxPets();
}
