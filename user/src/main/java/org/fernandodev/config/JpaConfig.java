package org.fernandodev.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import io.github.cdimascio.dotenv.Dotenv;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

public final class JpaConfig {

    private static final EntityManagerFactory EMF;
    private static final Dotenv dotenv = Dotenv.configure()
            .directory("../")
            .load();

    static {
        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(dotenv.get("JDBC_URL"));
        config.setUsername(dotenv.get("JDBC_USER"));
        config.setPassword(dotenv.get("JDBC_PASSWORD"));

        DataSource dataSource = new HikariDataSource(config);

        Map<String, Object> props = new HashMap();
        props.put("hibernate.connection.datasource", dataSource);

        EMF = Persistence.createEntityManagerFactory("point-of-sale", props);
    }

    public static EntityManagerFactory start() {
        return EMF;
    }

    public static boolean testConnection() {
        try (EntityManager em = EMF.createEntityManager()) {
            em.createNativeQuery("SELECT 1").getSingleResult();
            System.out.println("✅ Conexión a db establecida");
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
