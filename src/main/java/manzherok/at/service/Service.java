package manzherok.at.service;

import manzherok.at.config.Properties;
import manzherok.at.core.http.RequestSpecificationBuilder;
import org.aeonbits.owner.ConfigFactory;

/**
 * Интерфейс для описания API сервисов
 */
public interface Service {
    Properties config = ConfigFactory.create(Properties.class);
    String BASE_URL = config.baseUrl();
    RequestSpecificationBuilder specificationBuilder = new RequestSpecificationBuilder();
}
