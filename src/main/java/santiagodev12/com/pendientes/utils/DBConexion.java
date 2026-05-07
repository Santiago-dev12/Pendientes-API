package santiagodev12.com.pendientes.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
public class DBConexion {

    @Value("${db.host}")
    private String host;

    @Value("${db.port}")
    private String port;

    @Value("${db.name}")
    private String name;

    @Value("${db.user}")
    private String user;

    @Value("${db.pass}")
    private String pass;

    @Bean
    public DataSource getConnection() {
        try {
            DriverManagerDataSource src = new DriverManagerDataSource();
            src.setDriverClassName("com.mysql.cj.jdbc.Driver");
            src.setUrl(String.format("jdbc:mysql://%s:%s/%s", host, port, name));
            src.setUsername(user);
            src.setPassword(pass);
            return src;
        } catch (Exception e) {
            System.out.println("Error al conectar a la base de datos: " );
            e.printStackTrace();
            return null;
        }
    }
}
