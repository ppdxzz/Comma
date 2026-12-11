<div align="center">
  <img src="image/logo.svg" alt="Comma" width="140">
  <h1>Comma</h1>
  <p>一款基于 IntelliJ 平台的数据库辅助插件，一键将多行数据转换为 SQL <code>IN (...)</code> 多值查询语句。</p>
  <p>
    <a href="https://github.com/ppdxzz/Comma/releases"><img src="https://img.shields.io/github/v/release/ppdxzz/Comma?style=flat-square&label=Release&color=ED437E" alt="Release"></a>
    <a href="https://plugins.jetbrains.com/plugin/22092-comma"><img src="https://img.shields.io/jetbrains/plugin/d/22092?style=flat-square&label=Downloads&color=brightgreen" alt="Downloads"></a>
    <a href="https://plugins.jetbrains.com/plugin/22092-comma"><img src="https://img.shields.io/badge/JetBrains-2022.2%2B-000000?style=flat-square&logo=jetbrains&logoColor=white" alt="JetBrains"></a>
    <a href="./LICENSE"><img src="https://img.shields.io/github/license/ppdxzz/Comma?style=flat-square&label=License&color=orange" alt="License"></a>
  </p>
</div>

## 核心特性

- **全系兼容**：支持 DataGrip、IntelliJ IDEA 等 JetBrains 旗下全系 IDE（`2022.2` 及以上版本）。
- **快速转换**：支持框选文本转换，也支持未选中文本时直接读取剪贴板内容转换并插入光标处。
- **格式可控**：支持自定义合并行数阈值、单引号开关及末尾分号开关，适配字符型与数值型查询。
- **防误操作**：自动检测已转换结果，避免重复包裹。

转换示例：

```sql
-- 转换前
1001
1002
1003

-- 转换后
('1001', '1002', '1003');
```

<p align="center">
  <img src="image/quick_access.gif" alt="Comma 快速转换演示" width="680">
</p>

## 安装方式

### 方式一：Marketplace 在线安装（推荐）

1. 打开 DataGrip（或其他 JetBrains IDE），进入 **Settings | Plugins | Marketplace**。
2. 搜索 `Comma`，点击 **Install** 等待安装完成即可。

<p align="center">
  <img src="image/marketplace.png" alt="Marketplace 安装 Comma" width="680">
</p>

### 方式二：离线安装包安装

前往 [GitHub Releases](https://github.com/ppdxzz/Comma/releases) 下载最新版本的 `Comma-*.zip`，在 IDE 中进入 **Settings | Plugins**，点击右上角齿轮图标选择 **Install Plugin from Disk...** 导入安装。

## 快速使用

- **选中转换**：在编辑器中选中需要转换的多行数据，右键点击 **Comma** 或按下快捷键即可原地替换为目标格式。
- **剪贴板转换**：编辑器中未选中任何文本时，直接触发转换会自动读取系统剪贴板内容，并将结果插入当前光标位置。

### 快捷键

| 系统 | 默认快捷键 |
| --- | --- |
| macOS | <kbd>Control</kbd> + <kbd>Command</kbd> + <kbd>,</kbd> |
| Windows / Linux | <kbd>Ctrl</kbd> + <kbd>Alt</kbd> + <kbd>,</kbd> |

## 参数配置

打开 **Settings | Tools | Comma** 可根据使用习惯自定义转换行为：

| 参数名 | 说明 | 默认值 |
| --- | --- | --- |
| `Merge lines` | 最大合并行数：待转换行数不超过该值时合并为一行输出，超过时保留多行格式 | `3` |
| `Default to add symbols to the results` | 是否为每个转换值默认添加单引号（`'value'`）；关闭后仅用逗号分隔（适合数值型字段） | 开启 |
| `Default to add semicolon to the after final results` | 是否在转换结果末尾默认添加分号（`;`） | 开启 |

## 常见问题

**插件是否收费？**
插件完全免费且开源，没有收费版本，后续也不会推出收费版本。

**为什么安装插件时提示不兼容或报错？**
请确认当前使用的 JetBrains IDE 版本为 **2022.2** 及以上版本。插件最低支持 `2022.2`，并持续适配 JetBrains 最新版本。

**在哪里查看各版本更新日志？**
可在 [GitHub Releases](https://github.com/ppdxzz/Comma/releases) 查看完整版本记录与对应安装包。

## 反馈与贡献

Comma 是一个开源项目，欢迎通过以下方式参与改进：

- 提交 Bug 反馈或功能建议：[GitHub Issues](https://github.com/ppdxzz/Comma/issues)
- 邮件联系作者：[ppdxzz@outlook.com](mailto:ppdxzz@outlook.com)

## 鸣谢

感谢 JetBrains 提供的免费开源许可证及开发工具支持。

<p align="center">
  <a href="https://jb.gg/OpenSourceSupport">
    <img src="https://resources.jetbrains.com/storage/products/company/brand/logos/jb_beam.svg" alt="JetBrains Logo" width="100">
  </a>
</p>

## 开源协议

本项目基于 [Apache License 2.0](./LICENSE) 协议开源。
