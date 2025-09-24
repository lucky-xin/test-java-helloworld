# Java 项目 Build 参考模板

## 项目概述
本项目是一个基于Spring Boot的Java Web应用模板，用于快速构建和部署微服务应用。项目采用Maven进行依赖管理和构建，支持Docker容器化部署，并提供了Kubernetes部署配置。

## 技术栈
- **核心框架**: Spring Boot 2.x
- **构建工具**: Maven
- **容器化**: Docker
- **部署平台**: Kubernetes
- **CI/CD**: GitLab CI
- **测试框架**: JUnit 5, Spring Boot Test
- **配置管理**: Spring Cloud Config
- **服务发现**: Spring Cloud Eureka

## 构建和运行
### 本地开发环境
1. 安装JDK 11+
2. 安装Maven 3.6+
3. 克隆项目：
   ```bash
   git clone https://gitlab.pistonint.com/hello-world/test-java-helloworld.git
   ```
4. 构建项目：
   ```bash
   mvn clean install
   ```
5. 运行项目：
   ```bash
   mvn spring-boot:run
   ```

### Docker构建
```bash
docker build -t hello-world:latest .
```

## 部署说明
### Kubernetes部署
1. 配置kubectl连接Kubernetes集群
2. 部署到dev环境：
   ```bash
   kubectl apply -k manifests/overlays/dev
   ```
3. 部署到prod环境：
   ```bash
   kubectl apply -k manifests/overlays/prod
   ```

## 开发环境配置
1. 安装IntelliJ IDEA或Eclipse
2. 导入Maven项目
3. 配置Lombok插件
4. 配置Checkstyle插件

## 测试说明
### 单元测试
```bash
mvn test
```

### 集成测试
```bash
mvn verify
```

## 目录结构
```
.
├── src/                    # 源代码目录
│   ├── main/               # 主代码
│   │   ├── java/           # Java源代码
│   │   └── resources/      # 资源文件
│   └── test/               # 测试代码
├── manifests/              # Kubernetes部署配置
│   ├── base/               # 基础配置
│   └── overlays/           # 环境特定配置
├── Dockerfile              # Docker构建文件
└── pom.xml                 # Maven配置文件
```

## 工作流程
1. 开发人员在feature分支开发
2. 提交MR到dev分支
3. CI/CD流水线：
   - 代码质量检查
   - 单元测试
   - 构建Docker镜像
   - 部署到dev环境
4. 测试通过后，合并到main分支
5. 自动部署到prod环境

## 环境变量配置

| 环境变量名称                     | 描述          | 默认值   |
|----------------------------|-------------|-------|
| `SERVER_PORT`              | 服务器端口       | 3003  |
| `SPRING_JACKSON_TIME_ZONE` | Jackson时区设置 | GMT+8 |
