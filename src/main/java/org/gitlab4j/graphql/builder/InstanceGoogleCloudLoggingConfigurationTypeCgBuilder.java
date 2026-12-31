package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Stores instance level Google Cloud Logging configurations associated with IAM service accounts,used for generating access tokens.
 */
public class InstanceGoogleCloudLoggingConfigurationTypeCgBuilder extends CgTypeBuilder<InstanceGoogleCloudLoggingConfigurationTypeCgBuilder> {

    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder() {
        super("InstanceGoogleCloudLoggingConfigurationType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder $_addAllFields() {
        $_field("active");
        $_field("clientEmail");
        $_field("googleProjectIdName");
        $_field("id");
        $_field("logIdName");
        $_field("name");
        return this;
    }

    /**
     * Active status of the destination.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder active() {
        return $_field("active");
    }

    /**
     * Active status of the destination.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Client email.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder clientEmail() {
        return $_field("clientEmail");
    }

    /**
     * Client email.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder clientEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clientEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Google project ID.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder googleProjectIdName() {
        return $_field("googleProjectIdName");
    }

    /**
     * Google project ID.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder googleProjectIdName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("googleProjectIdName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the configuration.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the configuration.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Log ID.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder logIdName() {
        return $_field("logIdName");
    }

    /**
     * Log ID.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder logIdName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("logIdName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
