package com.oj.ojcodesandbox;

/**
 * 代码沙箱工厂：根据语言创建对应的代码沙箱实例（参照 judge-service 的 CodeSandboxFactory）。
 * 语言校验在沙箱内部完成（不支持的编程语言会返回 status=2 的结构化错误）。
 */
public class CodeSandboxFactory {

    /**
     * 根据语言创建代码沙箱实例
     *
     * @param language 编程语言
     * @return
     */
    public static CodeSandbox newInstance(String language) {
        // 目前所有语言统一走 Docker 沙箱，未来可按语言扩展其它实现
        return new DockerCodeSandbox();
    }
}
