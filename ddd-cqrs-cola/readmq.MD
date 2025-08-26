|模块| 职责                     |
|---|------------------------|
|order-client| 暴露接口（DTO + Facade）     |
|order-domain| 核心领域模型 / 仓储接口          |
|order-app| 应用协调器，组合服务调用           |
|order-infrastructure| 仓储实现、领域服务实现（可 MyBatis） |
|order-adapter| 控制器适配 Web 层请求          |
|order-start| Spring Boot 启动入口       |
