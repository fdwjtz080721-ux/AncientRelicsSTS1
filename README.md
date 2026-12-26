# Ancient Relics for Slay the Spire

将《杀戮尖塔2》Beta 分支的指定先古遗物移植到《杀戮尖塔1》，作为 Boss 遗物加入游戏。

## 当前项目范围
- 以用户提供的遗物清单图片为范围基准。
- 排除「营养牡蛎」「诅咒珍珠」「小型扭蛋」。
- 排除《杀戮尖塔1》已经存在的遗物。
- 以用户指定的 STS2 Beta 分支效果为准。
- 目标平台：Steam 电脑版 STS1 与 SlayTheAmethyst 安卓启动器。
- 尽可能共用同一个 JAR。

注意：遗物最终数量和排除清单仍需逐项核对。此前口头估算的 51 件不是已完成的数据审计结果。

## 开发状态
当前处于工程初始化阶段：Java 8 / Maven / ModTheSpire 工程骨架与自动构建流程。尚未加入正式遗物，也尚未通过游戏内测试。

## 本地构建
需要准备：
- lib/desktop.jar：自己的 Steam 安装目录中的 desktop-1.0.jar，重命名为 desktop.jar。
- lib/ModTheSpire.jar
- lib/BaseMod.jar

运行 mvn -B package，生成 target/AncientRelicsSTS1.jar。

GitHub Actions 会尝试自动准备公开构建依赖并编译。若依赖包无法下载或结构变化，工作流会明确失败，不会伪造构建成功。

## 安装
将生成的 JAR 与 BaseMod、ModTheSpire 一起放入 ModTheSpire 的 mods 目录。安卓端通过 SlayTheAmethyst 的 Mod 管理器加载同一 JAR。

## 版权与资源
STS2 的原始图标、名称和游戏文本属于其各自权利人。本项目不会未经核实就把游戏资源提交到公开仓库；确认可再分发后再加入。开发阶段先实现兼容代码与自制占位资源。
