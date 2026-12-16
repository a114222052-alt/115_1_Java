// 寵物旅館入住與費用管理系統 SDD
// 對應規格：R2（會員最多同時寄放 4 隻）；AC-1.4

// 類別：VipOwner（會員飼主，實作 Owner 介面）
// 意義：加入會員的飼主，可以同時寄放比較多隻寵物。
// 作用：保存飼主編號與姓名，並告訴 PetHotel「會員最多同時寄放 4 隻」。
public class VipOwner implements Owner {
    // id：飼主編號，例如 "V001"。
    private final String id;
    // name：飼主姓名，例如「陳小姐」。
    private final String name;

    // 建構子：建立一位會員飼主，記下編號與姓名。
    public VipOwner(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // getId：回傳飼主編號。
    @Override
    public String getId() {
        return id;
    }

    // getName：回傳飼主姓名。
    @Override
    public String getName() {
        return name;
    }

    // getTypeName：身分名稱固定是「會員」。
    @Override
    public String getTypeName() {
        return "會員";
    }

    // getMaxPets：規格 R2 規定會員最多同時寄放 4 隻。
    @Override
    public int getMaxPets() {
        return 4;
    }
}
