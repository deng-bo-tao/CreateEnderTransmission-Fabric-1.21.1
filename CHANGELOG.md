# Changelog

## 2026-12-23 — Fabric 1.21.1 移植（`2.1.1-1.21.1-fabric`）

- 基于上游 `fabric/1.20` 分支与 `forge/1.21` 分支的 1.21.1 资源，移植到 Minecraft 1.21.1 + Fabric + Create Fabric 6.0.10.10（本机移植版）。
- 适配 1.21.1：方块交互 `useWithoutItem`、`SavedData` 1.21.1 的 `HolderLookup.Provider`/`Factory`、`ResourceLocation` 工厂方法、`FluidTank.readFromNBT` 序列化。
- 适配 Create Fabric 6.0.10：PortingLib UFO 包名、`CreateRegistrate.setCreativeTab`、`SimpleChannel` 新式自动注册、`BlockStressDefaults`、Legacy Flywheel 渲染实例。
- 资源：合并 1.21.1 的 `recipe`、`loot_table`、`block` 标签、方块状态/物品模型；修正机械合成配方的 `acceptMirrored` 字段；去掉旧的 `allow_chunk_loader` 资源条件与未注册的 ForgeConfig。
- 建立独立构建：Fabric Loom 1.11.8、本地 Create 6.0.10.10 依赖、离线映射 jar。
- 验证：服务端正常启动与 2544 条配方加载；四个方块注册/渲染；能量跨传输器传递（16 RPM）；物品传输与停服重启持久化；Chunk Loader 强制加载区块；传送器配置界面可打开。
- 未做：完整泵/管路流体吞吐的自动化验证。
