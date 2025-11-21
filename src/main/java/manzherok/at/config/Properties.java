package manzherok.at.config;

import org.aeonbits.owner.Config;
@Config.Sources("classpath:config.properties")
public interface Properties extends Config {
    @Key("webdriver.path")
    String webdriver();

    @Key("browser.path")
    String browser();

    @Key("browser.timeout")
    @DefaultValue("6000")
    long browserTimeout();

    @Key("browser.type")
    @DefaultValue("chrome")
    String browserType();

    @Key("ssh.host")
    String sshHost();

    @Key("ssh.port")
    int sshPort();

    @Key("ssh.user")
    String sshUser();

    @Key("ssh.password")
    String sshPassword();

    @Key("ssh.timeout")
    int sshTimeout();

    @Key("ssh.key")
    String sshKey();

    @Key("ssh.host.jump")
    String sshJumpHost();

    @Key("ssh.port.jump")
    int sshJumpPort();

    @Key("ssh.user.jump")
    String sshJumpUser();

    @Key("ssh.key.jump")
    String sshJumpKey();

    @Key("database.host")
    String databaseHost();

    @Key("database.port")
    int databasePort();

    @Key("database.port.local")
    int databaseLocalPort();

    @Key("database.name")
    String databaseName();

    @Key("database.user")
    String databaseUser();

    @Key("database.password")
    String databasePassword();

    @Key("base.url")
    String baseUrl();

    @Key("backend.api")
    String backendApi();

    @Key("backend.rescuers")
    String backendRescuers();

    @Key("backend.locations")
    String backendLocations();

    @Key("backend.cameras")
    String backendCameras();

    @Key("backend.vehicles")
    String backendVehicles();

    @Key("backend.dictionaries")
    String backendDictionaries();

    @Key("backend.coordinates")
    String backendCoordinates();

    @Key("backend.negotiations")
    String backendNegotiations();

    @Key("backend.bikes")
    String backendBikes();

    @Key("backend.geo.areas")
    String backendGeoAreas();

    @Key("kafka.host")
    String kafkaHost();

    @Key("kafka.port")
    int kafkaPort();

    @Key("kafka.port.local")
    int kafkaLocalPort();

    @Key("kafka.topic.coords")
    String kafkaTopicCoords();

    @Key("kafka.topic.people.count")
    String kafkaTopicPeopleCount();

    @Key("kafka.topic.ski.move")
    String kafkaTopicSkiMove();

    @Key("kafka.topic.ski.speed")
    String kafkaTopicSkiSpeed();

    @Key("kafka.topic.ski.skill")
    String kafkaTopicSkiSkill();

    @Key("kafka.topic.net.breach")
    String kafkaTopicNetBreach();

    @Key("kafka.topic.line.crossing")
    String kafkaTopicLineCrossing();

    @Key("kafka.topic.meeting")
    String kafkaTopicMeeting();
}
