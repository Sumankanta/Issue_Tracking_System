package com.issuetracker.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogInitializer {
    private static final Logger logger = LogManager.getLogger(LogInitializer.class);

    public static void init() {
        logger.info("Logging initialized.");
    }
}
