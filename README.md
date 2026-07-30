# Villager Infinite Trade

一个轻量的 Fabric 服务端 Mod，**取消村民交易次数限制**——交易次数永不增加，村民永远不会锁交易。

## 原理

两个 Mixin：
- **`TradeOfferMixin`** — 注入 `TradeOffer.use()`，直接 cancel，阻止交易次数递增
- **`MerchantMixin`** — 注入 `Merchant.sendOffers()`，每次打开交易界面时重置所有交易次数

双重保障，即使不打开界面重新刷新也能无限交易。

## 要求

| 依赖 | 版本 |
|------|------|
| Minecraft | 1.16.4 |
| Fabric Loader | ≥0.11.0 |
| Fabric API | 任意 |

## 安装

1. 下载 `villager-infinite-trade-*.jar`
2. 放入服务端的 `mods/` 目录
3. 重启服务端

**纯服务端 Mod，客户端不需要安装。**

## 构建

```bash
./gradlew build
```

产物在 `build/libs/villager-infinite-trade-*.jar`。

## 许可

MIT
