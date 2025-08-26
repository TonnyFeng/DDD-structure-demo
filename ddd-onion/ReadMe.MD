```shell
onion-demo/
├── domain/                # 领域层
│   ├── model/             # 聚合根、实体、值对象
│   ├── repository/        # 领域接口（如仓储接口）
│   └── service/           # 领域服务（Domain Service）
├── application/           # 应用层
│   ├── service/           # 应用服务（Application Service）
│   └── dto/               # 输入输出对象 DTO
├── infrastructure/        # 基础设施层
│   ├── repository/        # 仓储接口实现，如 JPA
│   └── config/            # 技术框架配置类
├── interface/             # 接口层
│   └── web/               # Controller API
└── OnionDemoApplication.java
```