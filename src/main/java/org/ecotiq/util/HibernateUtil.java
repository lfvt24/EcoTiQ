package org.ecotiq.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.io.File;

/**
 * Utility class para inicializar y gestionar la SessionFactory de Hibernate.
 * Esta clase proporciona una instancia Ãºnica (singleton) de SessionFactory
 * que se utiliza en todo el proyecto.
 */
public class HibernateUtil {
    static {
        // Asegurar que el directorio de la BD existe ANTES de inicializar Hibernat
        ensureDatabaseDirectoryExists();
    }

    private static final SessionFactory sessionFactory = buildSessionFactory();

    /**
     * Asegura que el directorio para la base de datos SQLite existe
     */
    private static void ensureDatabaseDirectoryExists() {
        try {
            String userHome = System.getProperty("user.home");
            File dbDir = new File(userHome, ".ecotiq");

            if (!dbDir.exists()) {
                if (dbDir.mkdirs()) {
                    System.out.println("âœ… Directorio de BD creado: " + dbDir.getAbsolutePath());
                } else {
                    System.err.println("âš ï¸ No se pudo crear el directorio: " + dbDir.getAbsolutePath());
                }
            } else {
                System.out.println("âœ… Directorio de BD existe: " + dbDir.getAbsolutePath());
            }
        } catch (Exception e) {
            System.err.println("âš ï¸ Error al verificar/crear directorio de BD: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Construye la SessionFactory desde el archivo de configuraciÃ³n hibernate.cfg.xml
     *
     * @return SessionFactory configurada
     * @throws ExceptionInInitializerError si hay error al inicializar
     */
    private static SessionFactory buildSessionFactory() {
        try {
            System.out.println("=================================================");
            System.out.println("Inicializando Hibernate SessionFactory...");
            System.out.println("=================================================");

            // Crear SessionFactory desde hibernate.cfg.xml
            SessionFactory factory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();

            System.out.println("âœ… Hibernate SessionFactory inicializado correctamente");
            System.out.println("=================================================");

            return factory;
        } catch (Exception e) {
            System.err.println("âŒ Error al inicializar SessionFactory");
            System.err.println("Mensaje: " + e.getMessage());
            e.printStackTrace();
            throw new ExceptionInInitializerError(
                "Error fatal: No se pudo inicializar Hibernat. " + e.getMessage()
            );
        }
    }

    /**
     * Obtiene la instancia Ãºnica de SessionFactory
     *
     * @return SessionFactory
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    /**
     * Cierra la SessionFactory
     * Debe llamarse al finalizar la aplicaciÃ³n
     */
    public static void shutdown() {
        try {
            if (sessionFactory != null) {
                System.out.println("=================================================");
                System.out.println("Cerrando Hibernat SessionFactory...");
                sessionFactory.close();
                System.out.println("âœ… Hibernat SessionFactory cerrado correctamente");
                System.out.println("=================================================");
            }
        } catch (Exception e) {
            System.err.println("âŒ Error al cerrar SessionFactory");
            e.printStackTrace();
        }
    }
}


