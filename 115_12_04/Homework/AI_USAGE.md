# 第 9 週 AI 使用紀錄

填一列課堂模擬審查。另有使用真實 AI 時另填一列，分開標示來源。先寫人工草案及判斷，再寫程式證據。

| 來源與目的 | 人工草案與 Prompt 摘要 | 回覆摘要與採納理由 | 人工驗證與最小修正 |
|---|---|---|---|
| 課堂模擬（教師撰寫的 ai/SampleReport.java），核對共用報表的參數 | 呼叫者：SampleReportDemo 把重型車與兩個樣本盒交給同一個報表方法。必要操作：無參數的 `int getSamples()`，讀取不改狀態。限制：車與盒沒有繼承關係，各自保存自己的資料。驗收案例：`重型探測車 樣本數=6`、`樣本盒 樣本數=4`、`空盒 樣本數=0` | 回覆取數量的方式（`getSamples()`）可用，但參數型態寫成 `Rover`，會排除樣本盒，參數設計需要修正 | 預測：只有重型車 `heavy` 能通過型別檢查，兩個樣本盒不能。診斷：實際編譯出現 2 個錯誤，`SampleReportDemo.java:16`、`:17` 都是 `incompatible types: SampleTray cannot be converted to Rover`，`heavy`（第 15 行）沒有錯，與預測相符；原因是參數型態寫成 `Rover`，而 `SampleTray` 沒有繼承 `Rover`。最小修正：只把 `print` 的參數型態從 `Rover` 改成 `SampleSource`，Demo 的三個呼叫不動。重測：同一組案例重跑，得到 `重型探測車 樣本數=6`、`樣本盒 樣本數=4`、`空盒 樣本數=0`。證據：終端機輸出，已存成 ai_check_error.txt、ai_check_fixed_output.txt |
| 真實 AI：Claude（claude.ai），2026/12/04，完成 week09 starter 的 TODO 1～4 | Prompt：上傳 week09 教材，請 Claude 帶我一步一步完成 TODO。（我沒有先寫人工草案就提問。） | 回覆給出四組程式：StandardRover 覆寫 `exploreYield()` 回傳 2；Rover 改為 abstract 並 `implements SampleSource`；SampleSource 宣告 `int getSamples()`；SampleTray 實作介面；`SampleReport.print(String, SampleSource)` 與 Demo 三個呼叫。採納：全部符合講義規格，沒有拒絕。我自己操作時的錯誤（多留一個大括號、忘了把類別宣告成 abstract、SampleTray 沒加 implements、在 src 資料夾裡執行 javac）由 Claude 指出後修正 | 預期與實際：HeavyRoverTry 十五行全相符；CompareMissions 一般車 6/5/3、重型車 8/6/2；MissionLog 6/5/3 -> 任務成功；SampleReportDemo 印出 6、4、0 三行。證據：終端機輸出 |
