# Java 国密加密算法演示项目

## 项目概述
本项目是一个基于Spring Boot 3.5.3的Java Web应用，主要演示国密加密算法的实现和使用。项目集成了SM2、SM3、SM4三种国密算法，提供了完整的加密、解密、签名、验签等功能。项目采用Maven进行依赖管理和构建，支持Docker容器化部署。

## 技术栈
- **核心框架**: Spring Boot 3.5.3
- **构建工具**: Maven
- **容器化**: Docker (基于Liberica OpenJDK 17 Alpine)
- **Web服务器**: Undertow
- **测试框架**: JUnit 5, Spring Boot Test
- **加密算法**: 国密SM2、SM3、SM4 (基于BouncyCastle)
- **JSON处理**: FastJSON2
- **代码质量**: SonarQube, JaCoCo

## 主要功能
### 国密加密算法
- **SM2**: 椭圆曲线公钥密码算法，支持加密、解密、数字签名、验签
- **SM3**: 密码杂凑算法，支持数据摘要和HMAC
- **SM4**: 分组密码算法，支持CBC模式加密解密

### Web API
- **健康检查**: `GET /hello/ping` - 返回 "Pong!!!"
- **问候接口**: `GET /hello/hi` - 返回 "Hello World"
- **监控端点**: 支持 `/actuator/health`, `/actuator/info`, `/actuator/prometheus`

## 构建和运行
### 本地开发环境
1. 安装JDK 17+
2. 安装Maven 3.6+
3. 克隆项目：
   ```bash
   git clone https://github.com/lucky-xin/test-java-helloworld.git
   ```
4. 构建项目：
   ```bash
   mvn clean install
   ```
5. 运行项目：
   ```bash
   mvn spring-boot:run
   ```
6. 访问应用：
   - 主页: http://localhost:3003/hello/hi
   - 健康检查: http://localhost:3003/hello/ping

### Docker构建
```bash
# 构建镜像
docker build -t hello-world:latest .

# 运行容器
docker run -p 3003:3003 hello-world:latest
```

## 国密算法使用示例
### SM2 加密解密
```java
// 生成密钥对
SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64();
SM2 sm2 = SM2.fromBase64(keyPair.getPrivateKey(), keyPair.getPublicKey());

// 加密
String plaintext = "Hello, SM2!";
byte[] encrypted = sm2.encrypt(plaintext.getBytes(), SM2Engine.Mode.C1C3C2);

// 解密
byte[] decrypted = sm2.decrypt(encrypted, SM2Engine.Mode.C1C3C2);
String result = new String(decrypted);
```

### SM3 哈希计算
```java
String data = "Hello, SM3!";
byte[] hash = SM3.encrypt(data.getBytes());
String hashHex = SM3.encrypt2Hex(data.getBytes());
```

### SM4 对称加密
```java
// 生成密钥和IV
SM4.KeyPair keyPair = SM4.generateKey();
SM4 sm4 = SM4.from(keyPair.getKey(), keyPair.getIv());

// 加密
String plaintext = "Hello, SM4!";
byte[] encrypted = sm4.encrypt(plaintext.getBytes());

// 解密
byte[] decrypted = sm4.decrypt(encrypted);
String result = new String(decrypted);
```

## 开发环境配置
1. 安装IntelliJ IDEA或Eclipse
2. 导入Maven项目
3. 配置代码质量检查插件 (SonarQube, Checkstyle)
4. 确保JDK 17+环境

## 测试说明
### 单元测试
```bash
# 运行所有测试
mvn test

# 运行特定测试类
mvn test -Dtest=SM2Test
mvn test -Dtest=SM3Test
mvn test -Dtest=SM4Test
```

### 测试覆盖率
```bash
# 生成测试覆盖率报告
mvn clean test jacoco:report

# 查看覆盖率报告
open target/site/jacoco/index.html
```

### 代码质量检查
```bash
# SonarQube代码质量检查
mvn sonar:sonar
```

## 目录结构
```
.
├── src/                    # 源代码目录
│   ├── main/               # 主代码
│   │   ├── java/           # Java源代码
│   │   │   └── com/cmower/hello/
│   │   │       ├── boot/           # Spring Boot启动类
│   │   │       ├── controller/     # Web控制器
│   │   │       └── encryption/     # 国密加密算法实现
│   │   │           ├── SM2.java    # SM2椭圆曲线算法
│   │   │           ├── SM3.java    # SM3哈希算法
│   │   │           └── SM4.java    # SM4对称加密算法
│   │   └── resources/      # 资源文件
│   │       └── application.yml     # 应用配置
│   └── test/               # 测试代码
│       └── java/com/cmower/hello/
│           ├── encryption/         # 加密算法测试
│           │   ├── SM2Test.java
│           │   ├── SM3Test.java
│           │   └── SM4Test.java
│           ├── ApplicationTests.java
│           └── HelloControllerTests.java
├── Dockerfile              # Docker构建文件
├── Jenkinsfile            # Jenkins CI/CD配置
├── p3c-ruleset.xml        # 阿里巴巴代码规范配置
└── pom.xml                # Maven配置文件
```

## 项目特点
- **国密算法支持**: 完整实现SM2、SM3、SM4三种国密算法
- **高测试覆盖率**: 包含全面的单元测试，覆盖所有加密算法功能
- **代码质量保证**: 集成SonarQube和JaCoCo进行代码质量检查
- **容器化部署**: 基于Docker的容器化部署方案
- **监控支持**: 集成Spring Boot Actuator提供健康检查和监控端点
- **性能优化**: 使用Undertow作为Web服务器，提供更好的性能

## 环境变量配置

| 环境变量名称                     | 描述          | 默认值   |
|----------------------------|-------------|-------|
| `SERVER_PORT`              | 服务器端口       | 3003  |
| `SPRING_JACKSON_TIME_ZONE` | Jackson时区设置 | GMT+8 |

## 依赖说明
- **Spring Boot 3.5.3**: 核心框架
- **BouncyCastle 1.78.1**: 国密算法实现
- **FastJSON2 2.0.57**: JSON处理
- **Undertow**: 高性能Web服务器
- **JUnit 5**: 单元测试框架
- **JaCoCo**: 代码覆盖率工具
- **SonarQube**: 代码质量检查

## 许可证
本项目采用MIT许可证，详见LICENSE文件。

## 贡献指南
1. Fork本项目
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建Pull Request
