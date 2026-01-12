# Java Agent Demo - AI 编码指南

## 架构概述
这是一个 Spring Boot 应用程序，演示了使用大型语言模型 (LLM) 进行推理和工具执行动作的 AI 代理。模块化结构分离了关注点：
- `demo.agent`：代理实现（例如 `SimpleAgent`）
- `demo.llm`：通过 Spring AI 的 LLM 集成（例如 `LlmClient`）
- `demo.tool`：可操作工具（例如 `CalculatorTool`）

## 代理模式
代理遵循类似 ReAct 的模式：
1. 接收目标（用户查询）
2. 使用 LLM 决定下一步动作或最终答案
3. 如果需要动作，执行工具并整合结果
4. 重复直到目标达成

**提示工程约定**：使用带有前缀的结构化提示：
- `ACTION:TOOL_NAME(parameters)` 用于工具调用
- `FINAL:answer` 用于最终响应

来自 `SimpleAgent.java` 的示例：
```
String prompt = "You are an AI agent.\n" +
"Decide if calculation is needed.\n" +
"If yes, reply: ACTION:CALC(expression)\n" +
"Otherwise reply: FINAL:answer\n" +
"Question: " + goal;
```

## 工具实现
工具是具有公共方法的简单 Java 类。使用 JavaScript 引擎进行表达式评估（见 `CalculatorTool.java`）。优雅处理异常，返回错误字符串。

## LLM 集成
在 `LlmClient` 中包装 Spring AI `ChatClient` 以获得一致接口。所有 LLM 调用通过 `.think(String prompt)` 方法进行。

## 构建与运行
- **Java 版本**：17
- **依赖**：Spring Boot starter, Spring AI OpenAI 0.8.1
- **构建**：`mvn clean compile`
- **运行**：设置 `OPENAI_API_KEY` 环境变量，然后 `mvn spring-boot:run`
- **演示执行**：主方法运行一个中文计算查询："计算 (1200 * 1.08) / 3"

## 关键文件
- `AgentDemoApplication.java`：入口点和演示运行器
- `SimpleAgent.java`：核心代理逻辑与工具集成
- `LlmClient.java`：Spring AI 包装器
- `CalculatorTool.java`：使用 JavaScript 引擎的数学评估工具

## 约定
- 包结构：`demo.{component}` (agent, llm, tool)
- 提示可能包含中文文本用于演示
- 工具返回字符串结果，错误处理为 "ERROR"
- 代理在 main 中手动实例化（尚未 Spring 管理）</content>
<parameter name="filePath">c:\Users\HuiXue\Downloads\java-agent-demo\.github\copilot-instructions.md