package com.towkteam.app_ql_sanpham.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

      @Override
      public void addResourceHandlers(ResourceHandlerRegistry registry) {
            exposeDirectory("uploads", registry);
      }

      @Override
      public void addViewControllers(
                  org.springframework.web.servlet.config.annotation.ViewControllerRegistry registry) {
            registry.addViewController("/login").setViewName("login");
            registry.addViewController("/403").setViewName("403");
      }

      private void exposeDirectory(String dirName, ResourceHandlerRegistry registry) {
            Path uploadDir = Paths.get(dirName);
            String uploadPath = uploadDir.toFile().getAbsolutePath();

            if (dirName.startsWith("../"))
                  dirName = dirName.replace("../", "");

            registry.addResourceHandler("/" + dirName + "/**")
                        .addResourceLocations("file:/" + uploadPath + "/");
      }
}
