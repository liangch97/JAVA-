# 第七周实验 - Week 7 Lab Exercises

本项目包含第七周 Java 实验的所有作业。

## 实验内容

### 1. 日期处理 (DateTest.java)
**功能描述：** 输入日期字符串 "2022-10-28"，分离出整数类型的年、月、日，最终输出格式为 "2022 年 10 月 28 日"。

**运行方式：**
```bash
cd src
javac DateTest.java
java DateTest
```

**预期输出：**
```
2022 年 10 月 28 日
```

---

### 2. 自定义堆栈类实现与测试 (CustomStackTest.java)
**功能描述：** 定义一个整数堆栈类 `IntStack`，并编写测试代码验证其功能。

**实现功能：**
- `push(int value)` - 入栈操作
- `pop()` - 出栈操作
- `peek()` - 查看栈顶元素
- `isEmpty()` - 判断栈是否为空
- `size()` - 返回栈大小
- 自动扩容机制

**运行方式：**
```bash
cd src
javac CustomStackTest.java
java CustomStackTest
```

---

### 3. Vector Stack 类用法测试 (VectorStackTest.java)
**功能描述：** 熟悉 Java 标准库中的 Vector 和 Stack 类的常用方法。

**测试内容：**
- Vector 类的增删改查操作
- Stack 类的 push、pop、peek、search 等操作
- 对比测试不同数据类型

**运行方式：**
```bash
cd src
javac VectorStackTest.java
java VectorStackTest
```

---

### 4. 大学老师薪酬系统 (TeacherSalaryDemo.java)
**功能描述：** 演示面向对象编程中的继承、多态、抽象类等核心概念。

**类设计：**
- `Teacher` - 抽象基类
- `Professor` - 教授类（基本工资 + 科研津贴）
- `AssociateProfessor` - 副教授类（基本工资 + 课时津贴）
- `Lecturer` - 讲师类（基本工资 + 教学时数 × 单价）

**运行方式：**
```bash
cd src
javac TeacherSalaryDemo.java
java TeacherSalaryDemo
```

---

### 5. 英文文章单词统计与排序 (WordCountTest.java)
**功能描述：** 统计英文文章中各单词的出现次数，使用正则表达式去除标点符号，并对结果进行排序。

**排序规则：**
1. 优先按单词出现次数降序排列
2. 若出现次数相同，则按单词的字典顺序排列

**技术要点：**
- 正则表达式处理文本
- HashMap 统计词频
- 自定义 Comparator 排序

**运行方式：**
```bash
cd src
javac WordCountTest.java
java WordCountTest
```

---

### 6. 异常捕获代码分析与执行 (ExceptionCatchDemo.java)
**功能描述：** 演示 Java 异常处理机制，包括数组越界异常和除零异常。

**异常类型：**
- `ArrayIndexOutOfBoundsException` - 数组下标越界异常
- `ArithmeticException` - 算术异常（除零）
- `finally` 块的执行顺序

**运行方式：**
```bash
cd src
javac ExceptionCatchDemo.java
java ExceptionCatchDemo
```

**预期输出分析：**
- i=0: 捕获除零异常
- i=1: 正常执行
- i=2: 正常执行
- i=3: 正常执行
- i=4: 捕获数组越界异常
- 每次循环都会执行 finally 块

---

### 7. 自定义学生成绩异常 (StudentGradeTest.java)
**功能描述：** 在程序中获取学生成绩，成绩必须在 0~100 范围内。

**自定义异常：**
- `DataTooSmallException` - 成绩小于 0 时抛出
- `DataTooLargeException` - 成绩大于 100 时抛出

**运行方式：**
```bash
cd src
javac StudentGradeTest.java
java StudentGradeTest
```

---

### 8. 车站危险品检测程序 (GoodsExceptionTest.java)
**功能描述：** 模拟车站安检系统，检测危险品并抛出异常。

**类设计：**
- `DangerException` - 危险品异常类，包含 `toShow()` 方法
- `Machine` - 检测机器类，包含 `checkBag(Goods goods)` 方法
- `Goods` - 物品类，包含名称和危险性标识

**测试物品：**
- 安全物品：苹果、西服、手表
- 危险品：炸药、硫酸、黄磷

**运行方式：**
```bash
cd src
javac GoodsExceptionTest.java
java GoodsExceptionTest
```

**预期输出：**
```
苹果 检查通过！
属于危险品
炸药 被禁止！
西服 检查通过！
属于危险品
硫酸 被禁止！
手表 检查通过！
属于危险品
黄磷 被禁止！
```

---

### 9. 非负整数逆序输出 (InputTest.java)
**功能描述：** 输入一个非负整数，逆序输出该整数。

**异常处理：**
- 检测负整数输入
- 检测包含字母的错误数据
- 程序能反复接收输入，直到输入正确为止

**运行方式：**
```bash
cd src
javac InputTest.java
java InputTest
```

**交互示例：**
```
请输入一个非负整数: -5
错误: 输入的数字不能为负数，请重新输入！
请输入一个非负整数: abc
错误: 输入格式不正确，请输入有效的非负整数！
请输入一个非负整数: 12345
原数字: 12345
逆序输出: 54321
逆序数字: 54321
```

---

## 知识点总结

本周实验涵盖以下 Java 核心知识点：

1. **字符串处理**：split、正则表达式、StringBuilder
2. **数据结构**：自定义栈、Vector、Stack、HashMap
3. **面向对象编程**：继承、多态、抽象类、封装
4. **异常处理**：自定义异常、try-catch-finally、异常链
5. **泛型**：泛型类、泛型集合
6. **比较器**：Comparator 接口、自定义排序
7. **输入输出**：Scanner、标准输入输出
8. **正则表达式**：模式匹配、文本处理

## 编译和运行所有程序

```bash
cd src

# 编译所有 Java 文件
javac *.java

# 运行各个程序
java DateTest
java CustomStackTest
java VectorStackTest
java TeacherSalaryDemo
java WordCountTest
java ExceptionCatchDemo
java StudentGradeTest
java GoodsExceptionTest
java InputTest  # 需要交互式输入
```

## 注意事项

1. 所有程序都位于 `src` 目录下
2. `InputTest.java` 是交互式程序，需要手动输入数据
3. 编译时确保 Java 环境已正确配置
4. 建议按顺序学习和运行各个程序，由简单到复杂
