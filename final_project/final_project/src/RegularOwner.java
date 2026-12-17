// 寵物旅館入住與費用管理系統 SDD
// 對應規格：R2（一般飼主最多同時寄放 2 隻）；AC-1.3

// 類別：RegularOwner（一般飼主，實作 Owner 介面）
// 意義：沒有加入會員的一般飼主。
// 作用：保存飼主編號與姓名，並告訴 PetHotel「一般飼主最多同時寄放 2 隻」。
public class RegularOwner implements Owner {
    // id：飼主編號，例如 "R001"。
    private final String id;
    // name：飼主姓名，例如「王小明」。
    private final String name;

    // 建構子：建立一位一般飼主，記下編號與姓名。
    public RegularOwner(String id, String name) {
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

    // getTypeName：身分名稱固定是「一般飼主」。
    @Override
    public String getTypeName() {
        return "一般飼主";
    }

    // getMaxPets：規格 R2 規定一般飼主最多同時寄放 2 隻。
    @Override
    public int getMaxPets() {
        return 2;
    }
}
