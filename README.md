# 记账小程序

一个 Java 命令行记账练习项目。输入每笔支出的分类和金额，输出总笔数、总金额和分类明细。

做它的目的是练习**面向对象分层**：把「读输入」「存数据」「算账」三件事拆到三个类里，而不是全部堆在 `main` 中。

## 功能

- 逐笔输入「分类 金额」，输入 `0` 结束
- 统计总笔数、支出总额
- 按分类汇总金额
- 金额使用 `BigDecimal`，避免浮点误差
- 空输入有保护提示

## 技术栈

| | |
|---|---|
| 语言 | Java 17 |
| 依赖 | 无第三方库，仅 JDK 标准库 |
| 运行形态 | 控制台程序 |

## 项目结构

```
java-basics-week01/
├── src/
│   ├── Main.java            程序入口，负责读输入、打输出
│   ├── Expense.java         数据对象，只存「分类 + 金额」
│   └── ExpenseService.java  业务逻辑，负责存储、计数、汇总
└── README.md
```

三个类各管一层：

- `Main` 只做输入输出，**不含任何计算**
- `ExpenseService` 持有数据列表，对外提供 `add` / `count` / `total` / `totalByCategory`
- `Expense` 是不可变对象，字段 `final`，只能通过 getter 读取

## 快速开始

需要 JDK 17 或更高版本。

```bash
git clone https://github.com/foryou5/java-basics-week01.git
cd java-basics-week01
```

**方式一：IDEA**

用 IDEA 打开项目目录，确认 `Project SDK` 为 17，然后运行 `Main.java`。

**方式二：命令行**

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## 示例

输入：

```
餐饮 15.5
学习 68
餐饮 12
0
```

输出：

```
输入「分类 金额」，每行一笔，输入 0 结束
记录笔数：3
支出总额：95.50
分类明细：
  餐饮：27.50
  学习：68.00
```

> 分类的显示顺序不固定 —— 内部使用 `HashMap`，它不保证顺序。想让分类按输入顺序出现，把 `HashMap` 换成 `LinkedHashMap` 即可。

## 设计说明

**为什么拆成三个类？**

第一版所有逻辑都写在 `main` 里，一共 33 行。能跑，但改一个功能要动整段代码，而且没法替换输入方式。

拆分之后：

- 想加功能 → 只在 `ExpenseService` 里加方法
- 想把输入从键盘换成网页 → 只改 `Main`，`ExpenseService` 一行不用动
- 想写测试 → 直接测 `ExpenseService`，不需要模拟键盘输入

**为什么金额不用 `double`？**

`0.1 + 0.2` 在 `double` 下等于 `0.30000000000000004`。金额计算差一分钱就会对账失败，所以用 `BigDecimal`，并且：

- 构造用字符串：`new BigDecimal("15.5")`，不用 `new BigDecimal(15.5)`
- 累加要接回返回值：`sum = sum.add(x)`，因为 `BigDecimal` 不可变
- 比较用 `compareTo`，不用 `equals`（`1.0` 和 `1.00` 不 equals）

## 已知限制

- 数据只存在内存里，程序退出即丢失
- 没有持久化、没有分类管理、没有导出
- 输入格式错误（如「餐饮 十五」）会抛 `NumberFormatException`，尚未做捕获处理

后续计划：

- [ ] 接入 MySQL，把记录持久化
- [ ] 支持按时间范围查询
- [ ] 增加单元测试

## 更新记录

- `D1` 环境搭建，单文件实现基础记账与日均统计
- `D2` 拆分为 `Expense` / `ExpenseService` / `Main` 三层，金额改用 `BigDecimal`，新增分类汇总
