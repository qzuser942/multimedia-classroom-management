package jmu.hxq.mcms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 多媒体教室管理系统 - 主启动类
 */
@SpringBootApplication
public class McmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(McmsApplication.class, args);
        System.out.println("==========================================");
        System.out.println("  多媒体教室管理系统启动成功！");
        System.out.println("  端口: 8080");
        System.out.println("  接口前缀: /api");
        System.out.println("==========================================");
    }
}
