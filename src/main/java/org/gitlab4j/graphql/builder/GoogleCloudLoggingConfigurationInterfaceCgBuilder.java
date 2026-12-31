package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class GoogleCloudLoggingConfigurationInterfaceCgBuilder extends CgTypeBuilder<GoogleCloudLoggingConfigurationInterfaceCgBuilder> {

    public GoogleCloudLoggingConfigurationInterfaceCgBuilder() {
        super("GoogleCloudLoggingConfigurationInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder $_addAllFields() {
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
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder active() {
        return $_field("active");
    }

    /**
     * Active status of the destination.
     */
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Client email.
     */
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder clientEmail() {
        return $_field("clientEmail");
    }

    /**
     * Client email.
     */
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder clientEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clientEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Google project ID.
     */
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder googleProjectIdName() {
        return $_field("googleProjectIdName");
    }

    /**
     * Google project ID.
     */
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder googleProjectIdName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("googleProjectIdName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the configuration.
     */
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the configuration.
     */
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Log ID.
     */
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder logIdName() {
        return $_field("logIdName");
    }

    /**
     * Log ID.
     */
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder logIdName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("logIdName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public GoogleCloudLoggingConfigurationInterfaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    public GoogleCloudLoggingConfigurationInterfaceCgBuilder $_onGoogleCloudLoggingConfigurationType(Consumer<GoogleCloudLoggingConfigurationTypeCgBuilder> selection) {
        return $_on(new GoogleCloudLoggingConfigurationTypeCgBuilder(), selection);
    }

    public GoogleCloudLoggingConfigurationInterfaceCgBuilder $_onGoogleCloudLoggingConfigurationType(GoogleCloudLoggingConfigurationTypeCgBuilder selection) {
        return $_on(selection);
    }

    public GoogleCloudLoggingConfigurationInterfaceCgBuilder $_onInstanceGoogleCloudLoggingConfigurationType(Consumer<InstanceGoogleCloudLoggingConfigurationTypeCgBuilder> selection) {
        return $_on(new InstanceGoogleCloudLoggingConfigurationTypeCgBuilder(), selection);
    }

    public GoogleCloudLoggingConfigurationInterfaceCgBuilder $_onInstanceGoogleCloudLoggingConfigurationType(InstanceGoogleCloudLoggingConfigurationTypeCgBuilder selection) {
        return $_on(selection);
    }
}
