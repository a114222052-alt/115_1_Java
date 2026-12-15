// 寵物旅館入住與費用管理系統 SDD
// 對應規格：「訊息格式」一節；每條 AC 都用它判斷成功或拒絕

// 類別：HotelResult（一次入住或退房的結果）
// 意義：入住與退房都可能成功或被拒絕，拒絕時還要說明原因；退房成功時還有住宿費。
// 作用：把「成功與否、要顯示的訊息、住宿費」三件事包成一個物件回傳。
//       這樣呼叫端（DemoScenario、AcceptanceCheck）可以直接檢查 isSuccess() 與 getFee()，
//       不用去拆解訊息文字。
public class HotelResult {
    // success：true 代表動作成功，false 代表被拒絕。被拒絕時系統狀態完全不變（R6）。
    private final boolean success;
    // message：要顯示給櫃台人員看的一行訊息，例如「拒絕：P001 已有入住紀錄」。
    private final String message;
    // fee：這次要收的住宿費。只有退房成功時才大於 0；入住或被拒絕時都是 0。
    private final int fee;

    // 建構子：一次給齊三項資料。
    public HotelResult(boolean success, String message, int fee) {
        this.success = success;
        this.message = message;
        this.fee = fee;
    }

    // isSuccess：回傳動作是否成功。
    public boolean isSuccess() {
        return success;
    }

    // getMessage：回傳要顯示的訊息。
    public String getMessage() {
        return message;
    }

    // getFee：回傳住宿費金額。
    public int getFee() {
        return fee;
    }
}
