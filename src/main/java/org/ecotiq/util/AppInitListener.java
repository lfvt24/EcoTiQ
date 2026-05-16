package org.ecotiq.util;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.io.File;

@WebListener
public class AppInitListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            String dbPath = resolveDbPath();
            System.setProperty("ecotiq.db.path", dbPath);

            HibernateUtil.getSessionFactory();

            System.out.println("Aplicacion inicializada. BD: " + dbPath);
            String publicUrl = System.getenv().getOrDefault("ECOTIQ_PUBLIC_URL", "http://localhost:8080/");
            System.out.println("Aplicacion inicializada. Accesible en " + publicUrl);
        } catch (Exception e) {
            throw new RuntimeException("Error critico al inicializar EcoTiQ", e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        HibernateUtil.shutdown();
    }

    private String resolveDbPath() {
        String base = System.getenv("LOCALAPPDATA");
        if (base == null) {
            base = System.getProperty("user.home");
        }

        File folder = new File(base, "EcoTiQ");
        if (!folder.exists() && !folder.mkdirs()) {
            throw new IllegalStateException("No se pudo crear: " + folder);
        }

        return new File(folder, "ecotiq.db").getAbsolutePath();
    }
}
