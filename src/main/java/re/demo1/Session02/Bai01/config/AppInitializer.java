package re.demo1.Session02.Bai01.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return null;
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        // Gọi file cấu hình WebConfig cùng package
        return new Class[] { WebConfig.class };
    }

    @Override
    protected String[] getServletMappings() {
        // SỬA LỖI 1: Nhận mọi request từ root "/"
        return new String[] { "/" };
    }
}