# README

Spring Boot Web archetype example


参考文档

+ mybatis
  + mybatis generator
    + https://mybatis.org/generator/quickstart.html
+ xstream
  + 生成xml代码
    + https://x-stream.github.io/alias-tutorial.html
+ Maven中央仓库
  + https://central.sonatype.com/publishing/namespaces
+ mvn repository
  + https://mvnrepository.com/artifact/work.guigen.projects

## 使用方式

[使用方式](USAGE.md)

## 项目结构

+ mybatis-example: 使用其他几个模块的示例模块
+ mybatis-web: 基础模块，包含基础的类、注解等
+ mybatis-web-java-simple: 生成spring mvc类。 mybatis-web-java预计生成更加复杂的mvc类，比如更多的功能，以及注解控制接口、功能开放之类的
+ mybatis-web-mysql: 生成mysql初始化文件
+ mybatis-web-xml: 生成mybatis mapper文件
+ mybatis-web-integration: mybatis-web-java-simple，mybatis-web-mysql，mybatis-web-xml三个模块的集成模块。
+ xml: 通过类生成xml格式，后续可能会移动到guigen-projects项目

模块之间依赖关系（先不加图了，后续看情况补）
mybatis-web为基础模块，
mybatis-web-java-simple，mybatis-web-mysql，mybatis-web-xml依赖mybatis-web模块,
mybatis-web-integration依赖于上面三个模块
