# Java 贪吃蛇 (Java Gluttonous Snake)

一个使用 Java Swing 编写的经典贪吃蛇小游戏，带图形界面（GUI）。

> **主要用途**：作为 **Java 混淆器 / 反混淆器** 的测试目标。
> 代码基于 MIT 许可的 [hexadeciman/Snake](https://github.com/hexadeciman/Snake) 项目改写，
> 保持清晰的分层结构，方便混淆前后对比与反混淆分析。游戏内所有文本均为**英文**。

## 特性

- 纯 Java Swing 图形界面，**无任何第三方依赖**
- 经典贪吃蛇玩法：移动、吃食物、增长（**20×20 环绕棋盘**）
- 恒定 **50ms/帧**（20 FPS）移动速度
- 窗口打开**立即开始游戏**（无开始界面）
- **无 HUD、无网格、无分数** —— 白色背景、深灰色蛇、蓝色苹果，均为整格纯色方块
- 墙壁**环绕**：蛇从一边穿出、从对边穿入
- 只有撞到自身才会游戏结束，并切换到独立的 **GAME OVER** 界面，提示 "Press R to restart"
- 键盘控制：方向键 与 WASD 移动，R 重开
- 游戏内文本全英文（便于混淆/反混淆测试时字符串对比）
- **相对上游做了性能优化**（见下文）

## 环境要求

- Gradle 需要 **JDK 17 或更高** 才能运行
- 项目**默认编译目标为 Java 8 字节码**：Gradle 用自身运行所在的 JDK 以 `--release 8` 编译，**无需**单独安装 JDK 8
- Gradle 9.x

## 构建与运行

```bash
# 使用已安装的 Gradle
gradle build        # 编译 + 打包
gradle run          # 编译并启动游戏
```

构建产物（可运行 JAR）位于 `build/libs/java_gluttonous_snake-1.0.0.jar`：

```bash
java -jar build/libs/java_gluttonous_snake-1.0.0.jar
```

### 修改编译目标字节码版本

项目**默认生成 Java 8 字节码**（兼容更多老牌混淆器/反混淆器）。如需其他版本，通过 `-PjavaRelease` 指定：

```bash
gradle build                    # Java 8（默认）
gradle build -PjavaRelease=11
gradle build -PjavaRelease=17
```

注意：无论字节码目标版本如何，Gradle 本身都必须运行在 JDK 17 及以上。

## 操作说明

| 按键 | 功能 |
| ---- | ---- |
| 方向键 / WASD | 改变移动方向 |
| R | 重新开始（GAME OVER 界面同样有效） |

## 项目结构

```
src/main/java/snake/
├── Main.java             # 入口：创建窗口
├── SnakePanel.java       # 单组件棋盘：主循环、渲染、键盘输入
├── GameController.java   # 游戏逻辑（碰撞、食物、状态），O(1) 查找
├── Tuple.java            # 不可变网格坐标
└── Palette.java          # 格子颜色（white / darkGray / blue）
```

## 性能优化

源自上游 MIT 项目，做了以下改进：

- 上游棋盘是 `width*height` 个独立 `SquarePanel` 组件放在 `GridLayout` 中，每帧对每个都调用
  `repaint()`（20×20 时每帧 400 个组件 / ~400 次 repaint）。本版本用**一个**组件在一次
  `paintComponent` 中绘制整个棋盘（每帧 1 个组件 / 1 次 repaint）。
- 上游每帧多次遍历整条蛇的 `positions` 列表。本版本用 `HashSet` 记录占用格做 **O(1)** 碰撞
  检测，用 `Deque` 存蛇身做 **O(1)** 尾部移除。
- 食物放置改为按下标取空格，而不是反复随机重试。
- 棋盘居中并按（可调）窗口等比缩放，而不是固定尺寸被裁切。

## 作为测试目标的说明

本项目专为 Java 混淆器（如 ZKM、JNIC、Allatori、Zelix KlassMaster 等）
与反混淆器（deobfuscator）的测试而设计：

> 注：VMP（VMProtect）只混淆原生（native）代码与 .NET 程序集，不适用于 Java 字节码，故不在列表内。

- 包含**不可变类、集合、泛型、状态机**等多种 Java 结构，覆盖常见混淆点
- `GameController` 为纯逻辑模型，与 Swing UI 完全解耦，适合做**行为等价性测试**（同一输入序列应得到相同输出）
- 类名与方法名清晰，便于混淆后对比反编译结果
- 游戏内字符串均为英文，便于检查字符串常量混淆/还原
- 碰撞、计分、状态切换逻辑明确，可编写确定性测试用例

## 许可证

本项目使用 [The Unlicense](https://unlicense.org/) 发布，贡献至公共领域。代码衍生自 MIT 许可的
[hexadeciman/Snake](https://github.com/hexadeciman/Snake) 项目；按 MIT 要求，上游版权声明已在
[LICENSE](LICENSE) 中保留。详见 [LICENSE](LICENSE)。
