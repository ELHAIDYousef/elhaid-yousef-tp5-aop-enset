package ma.enset.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 *
 * @author Yousef ELHAID
 */
@Configuration
@ComponentScan("ma.enset")
@EnableAspectJAutoProxy
public class MyConfig {
}
