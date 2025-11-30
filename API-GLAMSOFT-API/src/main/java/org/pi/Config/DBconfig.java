package org.pi.Config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import io.github.cdimascio.dotenv.Dotenv;

import javax.sql.DataSource;
import java.util.concurrent.TimeUnit;


/**
 * Clase de configuración estática para la conexión a la base de datos.
 * Utiliza el patrón Singleton para asegurar una única instancia de {@link HikariDataSource} (HikariCP),
 * que gestiona eficientemente el pool de conexiones.
 * La configuración de la conexión se carga de variables de entorno mediante la librería dotenv.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class DBconfig {

    /** Instancia estática del HikariDataSource (Singleton). */
    private static HikariDataSource dataSource;

    /**
     * Proporciona la única instancia del pool de conexiones (DataSource).
     * Si la instancia es nula, la inicializa cargando las credenciales de un archivo .env.
     *
     * @return El {@link DataSource} configurado para la aplicación.
     */
    public static DataSource getDataSource() {
        if (dataSource == null) {
            // Cargar variables de entorno
            Dotenv dotenv = Dotenv.load();

            String host = dotenv.get("DB_HOST");
            String port = dotenv.get("DB_PORT");
            String dbName = dotenv.get("DB_NAME");
            String user = dotenv.get("DB_USER");
            String password = dotenv.get("DB_PASSWORD");
            String url = "jdbc:mysql://" + host + ":" + port + "/" + dbName;

            HikariConfig conf = new HikariConfig();
            conf.setJdbcUrl(url);
            conf.setUsername(user);
            conf.setPassword(password);
            conf.setDriverClassName("com.mysql.cj.jdbc.Driver");

            // --- OPTIMIZACIÓN DE CONEXIÓN ---
            // Establece el tiempo máximo de vida de una conexión a 29 minutos para prevenir
            // errores de "connection closed" causados por el timeout de MySQL.
            conf.setMaxLifetime(TimeUnit.MINUTES.toMillis(29));

            dataSource = new HikariDataSource(conf);
        }
        return dataSource;
    }

}