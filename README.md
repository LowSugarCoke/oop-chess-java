# OOP 練習：西洋棋（Chess）— Java

用物件導向的方式實作一個簡化版西洋棋的核心邏輯，透過測試驅動的方式練習抽象化（abstraction）與多型（polymorphism），並且可以在終端機裡實際下棋。

> 為了讓練習聚焦在 OOP 設計上，這個版本**簡化**掉了將軍（check）偵測、王車易位（castling）、吃過路兵（en passant）與兵升變（promotion）。勝負判定改為「直接吃掉對方國王」。

## 資料夾結構

```
oop-chess-java/
├── .devcontainer/            # Codespaces / VS Code 開發容器設定
├── practice/                  # 你要實作的版本（方法內是空的，留有步驟註解）
│   └── src/
│       ├── main/java/chess/
│       │   ├── Color.java          # 已完成：棋子顏色列舉
│       │   ├── Position.java       # 已完成：棋盤座標值物件（含代數記譜法轉換）
│       │   ├── MoveResult.java     # 已完成：Board.movePiece 的結果列舉
│       │   ├── TurnResult.java     # 已完成：Game.playTurn 的結果列舉
│       │   ├── Piece.java          # 已完成：所有棋子的抽象基底類別
│       │   ├── Pawn.java           # 待實作：兵的走法
│       │   ├── Knight.java         # 待實作：騎士的走法
│       │   ├── Bishop.java         # 待實作：主教的走法
│       │   ├── Rook.java           # 待實作：城堡的走法
│       │   ├── Queen.java          # 待實作：皇后的走法
│       │   ├── King.java           # 待實作：國王的走法
│       │   ├── Board.java          # 待實作：movePiece（移動合法性判斷、吃子）
│       │   ├── Game.java           # 待實作：playTurn（回合流程、勝負判斷）
│       │   └── Main.java           # 已完成：終端機互動介面，讓你可以實際玩
│       └── test/java/chess/        # 完整測試（不用修改）
├── answer/                    # 完整參考解答（卡關時再看）
└── README.md
```

## 這次練習教什麼

| 類別 | 練習重點 |
|---|---|
| `Pawn` / `Knight` / `Bishop` / `Rook` / `Queen` / `King` | **多型**：每種棋子都繼承自 `Piece`，只需要各自實作 `getPossibleMoves()` 來描述自己的走法規則，`Board` 完全不需要知道棋子的種類 |
| `Board` | 利用多型執行一步棋：檢查來源、檢查所有權、透過 `piece.getPossibleMoves()` 驗證合法性、處理吃子 |
| `Game` | 門面模式（Facade）：整合 `Board`，管理回合輪替與勝負判斷（國王被吃掉） |

`Color`、`Position`、`MoveResult`、`TurnResult`、`Piece`、`Main` 是輔助類別/程式，已經幫你寫好，不用理它們。

## 如何執行測試

打開終端機，進入對應資料夾執行 `mvn test`：

```bash
# 執行你自己實作的版本（一開始測試會失敗，這是正常的）
cd practice
mvn test

# 執行參考解答（應該全部通過）
cd ../answer
mvn test
```

## 如何實際下棋

測試只能證明邏輯正確，想真的下一盤就用 `exec:java`：

```bash
# 玩參考解答（現在就可以玩）
cd answer
mvn -q compile exec:java

# 玩你自己寫的版本（要先把 practice/ 實作完、測試全過才不會出現「還沒實作完成」的提示）
cd practice
mvn -q compile exec:java
```

輸入格式是「起點 終點」，用代數記譜法，例如白棋開局走 `e2 e4`，輸入 `quit` 可以離開。

## 建議的練習流程

1. 打開 `practice/` 底下標示「待實作」的檔案，讀懂步驟註解在說什麼。
2. 照著步驟把方法補完。
3. 執行 `mvn test`，一項一項把測試改綠。
4. 全部通過後，執行 `mvn -q compile exec:java` 實際下一盤，感受一下自己寫的邏輯。
5. 卡關太久就打開 `answer/` 對照參考答案，理解完再回去自己動手改。

## 如何用 Codespaces 打開

在 GitHub 上打開這個 repo，點選 **Code → Codespaces → Create codespace on main**，等待容器建立完成（會自動安裝 Java 21 與 Maven），就可以直接開始練習，不需要在自己的電腦上安裝任何東西。
