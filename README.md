<h1 align="center">
  <img src="image/logo.svg" alt="Comma" width="200">
  <br>Comma<br>
</h1>
<div align="center">

![Plugin](https://img.shields.io/badge/Plugin-Comma-brightgreen?color=%23ED437E)
![Version](https://img.shields.io/github/v/release/ppdxzz/Comma?label=Version&color=blue)
![Downloads](https://img.shields.io/jetbrains/plugin/d/22092?label=Downloads&color=brightgreen&link=https%3A%2F%2Fplugins.jetbrains.com%2Fplugin%2F22092-comma)


</div>

### 🐱 Comma插件介绍
Comma 是一款基于IntelliJ 的数据库辅助插件，可以帮助我们开发人员快速生成多值SQL查询语句，减少手动连接多值SQL查询语句所需的时间。


### 🗃️ 功能和工具
- 支持JetBrains旗下所有的数据库管理软件
- 插件允许自定义选择区域去转换
- 打开 **Settings | Tools | Comma** 自定义配置

对于经常数据库运维人员来说，它可能是你的最爱。如果你有什么建议或者反馈，请点击<a href="mailto:peichenwan@gmail.com">这里</a>给我们发送邮件。

### 🛠 安装
<p>打开<code>DataGrip</code>，进入<strong>Settings | Plugins | Marketplace</strong>，搜索插件<code>Comma</code>。</p>
<img src="image/marketplace.png" alt="InstallPlugin" />

<p>点击 <code>Install</code> 按钮安装插件，等待下载完成即可。</p>


### 🔥 快速使用
你只需要选择需要转换的几行数据即可，右键选择 <code>Comma</code> ，即可完成转换，快去试试呀（未选中文本时也会自动尝试读取剪贴板内容直接转换并插入到光标处）。
<p>
    <img src="image/quick_access.gif" alt="" />
</p>
同时快速转换也是支持快捷键，Mac用户 <code>Control+Command+ ,</code> ，而Windows用户 <code>Ctrl+Alt+ ,</code>，朋友们可以自己尝试一下。


### ⚙️ 参数配置
进入 **Settings | Tools | Comma** 可以根据个人习惯调整转换规则：

| 参数名 | 描述 | 默认值 |
| --- | --- | --- |
| `Merge lines` | 最大合并行数：待转换内容不超过该行数时合并为一行输出，超过时保留多行格式 | `3` |
| `Default to add symbols to the results` | 是否为每个转换值默认添加单引号（`'value'`）；关闭后仅用逗号分隔（适合数字型字段） | 开启 |
| `Default to add semicolon to the after final results` | 是否在转换结果末尾默认添加分号（`;`） | 开启 |


### ❓ 常见问题（FAQ）
- **插件是否收费？**
  插件完全免费且开源，没有付费版本，日后也不会推出付费版本。
- **为什么我的 DataGrip / IDE 安装插件报错？**
  请检查 IDE 版本是否为 **2022.2** 及以上版本，插件最低支持 `2022.2`，并持续跟进兼容 JetBrains 最新版本。
- **在哪里查看历史更新日志和离线安装包？**
  请前往 [GitHub Releases](https://github.com/ppdxzz/Comma/releases) 查看各版本更新日志并下载对应的 `Comma-*.zip` 安装包。


### 🛎 贡献和支持
Comma 是一个开源的项目，我们欢迎您的贡献和支持。

我们的工具难免会有不足需要改善的地方，如果你在使用的过程中有什么问题，欢迎及时向我们反馈，你可以直接在 GitHub 上提交 Issue告知我们，或者你也可以通过发邮件的方式来表达你的问题，感谢广大朋友们支持。


### 👏 鸣谢
感谢 JetBrains 提供的免费开源许可证及开发工具支持。
<div style="text-align: center">
    <a href="https://jb.gg/OpenSourceSupport" target="_blank">
        <img src="https://resources.jetbrains.com/storage/products/company/brand/logos/jb_beam.svg" alt="JetBrains Logo" width="200px" height="200px">
    </a>
</div>


### 📬 开源协议
<a href="https://github.com/ppdxzz/Comma/blob/main/LICENSE">Apache license 2.0</a>