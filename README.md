# Create: Ender Transmission — Fabric 1.21.1 移植版

基于上游 [Forsteri123/CreateEnderTransmission](https://github.com/Forsteri123/CreateEnderTransmission) 的 Fabric 1.21.1 非官方移植。

- 版本：`2.1.1-1.21.1-fabric`
- 游戏：Minecraft `1.21.1`
- 加载器：Fabric Loader `0.16.9+`
- 依赖：Fabric API `0.107.0+1.21.1`、**Create Reforged（fa移植版）`6.0.10.10+1.21.1`**（本机 Create 6.0.10.10 Fabric 移植版）

> 必须使用支持 1.21.1 的 Create Fabric 移植版 `6.0.10.10`。上游 Create 6.0.10 没有官方 Fabric 1.21.1 版本。

## 内容

- **Chunk Loader / 区块加载器**：需要旋转动力，按转速对周围区块进行强制加载（`forceload`）。
- **Energy Transmitter / 能量传输器**：通过 Create 的动力学网络在相同频道/密码的传输器之间传递旋转与应力。
- **Item Transmitter / 物品传输器**：相同频道/密码的传输器共享一个物品缓存；使用 Fabric Item Storage，可接漏斗/管道。
- **Fluid Transmitter / 流体传输器**：相同频道/密码的传输器共享一个 1000mB 流体储罐；使用 Fabric Fluid Storage。
- 传输器 GUI：右键打开，可设置网络频道 1–10 与密码。
- 配方：区块加载器工作台配方；三种传输器机械合成配方。全部随 mod 提供。

## 相对上游的移植改动

- 以 `fabric/1.20` 为代码基础，合并 `forge/1.21` 分支的 1.21.1 资源（`recipe` / `loot_table` / `block` 标签路径）与新版配方格式。
- Minecraft 1.21.1 API 适配：`use` → `useWithoutItem`、`SavedData` 的 `HolderLookup.Provider` / `SavedData.Factory`、`ResourceLocation.fromNamespaceAndPath`、`FluidStack` / `FluidTank` 的 1.21 序列化。
- Create 6.0.10 Fabric 适配：PortingLib UFO 包名（`io.github.fabricators_of_create.porting_lib_ufo.*`）、`CreateRegistrate.setCreativeTab`、旧版内嵌 `SimpleChannel` 网络注册方式、`BlockStressDefaults`、Legacy Flywheel 0.9 渲染实例。
- 配方 `acceptMirrored` 字段按 Fabric Create 6.0.10 的要求改为驼峰命名。
- 去掉了上游 Fabric 版的 ForgeConfig `allow_chunk_loader` 资源条件；区块加载器始终可用。
- 保留 Fluid Transmitter 的 `MountedFluidStorage.canUseAsStorage` Mixin。

## 构建

环境：JDK 21。项目内已提供编译所需本地依赖（`libs/`，来自 Create Fabric 6.0.10.10 移植版）与 1.21.1 映射缓存（`mappings/mojmap.jar`），可离线编译。

```powershell
$env:JAVA_HOME = 'E:\mc\_jdk\jdk-21.0.13.1+2'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
gradle -p . build --offline --no-daemon
```

产物：`build/libs/createendertransmission-2.1.1-1.21.1-fabric.jar`。

## 验证记录

在隔离 Fabric 1.21.1 服务端 + 测试客户端（Create 6.0.10.10 Fabric）中验证：

- 服务端启动正常，无 Mixin/注册错误；`Loaded 2544 recipes`，无配方解析错误。
- 四个方块均可放置，物品可 `/give`；客户端资源全部加载（无缺失模型/方块状态警告）。
- **能量传输**：一级传动（creative motor 16 RPM）经两个不相邻 Energy Transmitter 传递，第二个传输器及其后方传动杆均为 `Speed: 16.0f`。
- **物品传输**：漏斗把 3 个铁锭从第一个 Item Transmitter 上方送入；第二个 Item Transmitter 下方漏斗把 3 个铁锭送入箱子。
- **物品持久化**：断开输出漏斗，送入 2 个金锭后停服重启；重新接输出漏斗，箱中出现 2 个金锭（共享缓存已保存/恢复）。
- **区块加载**：Chunk Loader 获得 16 RPM 动力，所在 `[39,38]` 区块被标记为强制加载。
- **界面**：右键 Item Transmitter 正常打开配置界面（频道选择/密码框/确认按钮），渲染正常。
- 流体通道：Fluid Transmitter 已注册并随客户端渲染；流体罐与 Fabric Fluid Storage 代码已移植。本次未搭建完整泵/管路自动化流体测试（见下）。

## 已知限制 / 说明

- 仅支持 Fabric 1.21.1 与本机 Create 6.0.10.10 Fabric 移植版；不兼容 NeoForge 1.21.1 版 Create。
- 使用旧版 Flywheel 0.9 的 `SingleRotatingInstance`（随 Create 6.0.10.10 Fabric 移植版提供）。
- 能量传输是 Create 的旋转/应力网络，不是 FE/RF 电能。
- 物品与流体缓存保存在世界存档的 `ender_transmission_matter_transmission` SavedData 中；删除世界数据会清空共享缓存。
- 本次验证重点为能量、物品、区块加载、界面与资源加载；**完整管路流体吞吐未单独做自动化验证**，如流体传输异常请反馈。
- 上游 Fabric 分支元数据标注 MIT，Forge 分支标注 All Rights Reserved；本项目沿用 Fabric 分支的 MIT 元数据，未新增额外许可文件。
