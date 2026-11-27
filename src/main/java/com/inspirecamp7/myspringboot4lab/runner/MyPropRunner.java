
package com.inspirecamp7.myspringboot4lab.runner;

import com.inspirecamp7.myspringboot4lab.properties.MyPropProperties;

package com.inspirecamp7.myspringboot4lab;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class MyPropRunner implements CommandLineRunner {

    private static final Logger logger =
            LoggerFactory.getLogger(MyPropRunner.class);

    private final MyPropProperties myPropProperties;

    public MyPropRunner(MyPropProperties myPropProperties) {
        this.myPropProperties = myPropProperties;
    }

    @Override
    public void run(String... args) throws Exception {

        logger.debug("username : " + myPropProperties.getUsername());
        logger.info("port : " + myPropProperties.getPort());

    }
}
