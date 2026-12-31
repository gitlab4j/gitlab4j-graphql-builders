package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Stores Google Cloud Logging configurations associated with IAM service accounts,used for generating access tokens.
 */
public class GoogleCloudLoggingConfigurationTypeCgBuilder extends CgTypeBuilder<GoogleCloudLoggingConfigurationTypeCgBuilder> {

    public GoogleCloudLoggingConfigurationTypeCgBuilder() {
        super("GoogleCloudLoggingConfigurationType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder $_addAllFields() {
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
    public GoogleCloudLoggingConfigurationTypeCgBuilder active() {
        return $_field("active");
    }

    /**
     * Active status of the destination.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Client email.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder clientEmail() {
        return $_field("clientEmail");
    }

    /**
     * Client email.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder clientEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clientEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Google project ID.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder googleProjectIdName() {
        return $_field("googleProjectIdName");
    }

    /**
     * Google project ID.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder googleProjectIdName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("googleProjectIdName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the configuration belongs to.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group the configuration belongs to.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group the configuration belongs to.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the configuration belongs to.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the configuration.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the configuration.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Log ID.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder logIdName() {
        return $_field("logIdName");
    }

    /**
     * Log ID.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder logIdName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("logIdName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public GoogleCloudLoggingConfigurationTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
