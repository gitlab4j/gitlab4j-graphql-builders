package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Stores instance level Amazon S3 configurations for audit event streaming.
 */
public class InstanceAmazonS3ConfigurationTypeCgBuilder extends CgTypeBuilder<InstanceAmazonS3ConfigurationTypeCgBuilder> {

    public InstanceAmazonS3ConfigurationTypeCgBuilder() {
        super("InstanceAmazonS3ConfigurationType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder $_addAllFields() {
        $_field("accessKeyXid");
        $_field("active");
        $_field("awsRegion");
        $_field("bucketName");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Access key ID of the Amazon S3 account.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder accessKeyXid() {
        return $_field("accessKeyXid");
    }

    /**
     * Access key ID of the Amazon S3 account.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder accessKeyXid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessKeyXid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Active status of the destination.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder active() {
        return $_field("active");
    }

    /**
     * Active status of the destination.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AWS region where the bucket is created.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder awsRegion() {
        return $_field("awsRegion");
    }

    /**
     * AWS region where the bucket is created.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder awsRegion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awsRegion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the bucket where the audit events would be logged.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder bucketName() {
        return $_field("bucketName");
    }

    /**
     * Name of the bucket where the audit events would be logged.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder bucketName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bucketName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the configuration.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the configuration.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public InstanceAmazonS3ConfigurationTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
