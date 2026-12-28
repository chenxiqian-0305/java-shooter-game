# Java Shooting Game

一款用 Java Swing 製作的 2D 射擊遊戲。選擇難度，控制玩家閃避敵人與障礙物，累積 **1,000 分**即可獲勝。

## 執行方式

安裝 JDK 21 或更新版本，在專案根目錄執行以下指令。遊戲只使用 JDK 內建的 Swing 和 AWT。

```sh
javac -encoding UTF-8 --release 21 -d bin src/*.java
java -cp bin Main
```

也可以在 Eclipse 匯入現有專案，使用 Java 21 執行 `src/Main.java`。

## 操作

| 按鍵 | 功能 |
| --- | --- |
| 方向鍵 | 上下左右移動 |
| Z | 射擊，按住可連射 |
| M | 返回主選單 |
| R | 結算畫面重新開始 |

## 遊戲規則

- 主選單提供 Simple、Medium、Hard 三種難度。難度越高，敵人移動越快，出現頻率也越高。
- 擊落一般敵人可得 10、20 或 30 分。碰到一般敵人會扣 1 點生命。
- 炸彈敵人標有 **B**。射中或撞到它都會扣 5 點生命，記得閃避。
- 碰到障礙物會暫時無法射擊，每次碰撞增加 5 秒。拾取愛心可補回 1 點生命。
- 初始生命為 5 點，歸零時遊戲結束。各難度的最高分會保留到關閉遊戲為止。

## 專案結構

- `Main` 和 `MenuPanel` 建立視窗並處理難度選擇。
- `GamePanel` 負責遊戲迴圈、鍵盤操作、物件生成及碰撞判定。
- `Player`、`Bullet`、`Enemy`、`BombEnemy`、`Obstacle` 和 `HeartItem` 定義遊戲物件。
- `ScoreBoard` 顯示生命、分數、遊戲時間和結算資訊。
