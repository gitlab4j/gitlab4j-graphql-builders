package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Stores Amazon S3 configurations for audit event streaming.
 */
public class AmazonS3ConfigurationTypeCgBuilder extends CgTypeBuilder<AmazonS3ConfigurationTypeCgBuilder> {

    public AmazonS3ConfigurationTypeCgBuilder() {
        super("AmazonS3ConfigurationType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AmazonS3ConfigurationTypeCgBuilder $_addAllFields() {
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
    public AmazonS3ConfigurationTypeCgBuilder accessKeyXid() {
        return $_field("accessKeyXid");
    }

    /**
     * Access key ID of the Amazon S3 account.
     */
    public AmazonS3ConfigurationTypeCgBuilder accessKeyXid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessKeyXid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Active status of the destination.
     */
    public AmazonS3ConfigurationTypeCgBuilder active() {
        return $_field("active");
    }

    /**
     * Active status of the destination.
     */
    public AmazonS3ConfigurationTypeCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AWS region where the bucket is created.
     */
    public AmazonS3ConfigurationTypeCgBuilder awsRegion() {
        return $_field("awsRegion");
    }

    /**
     * AWS region where the bucket is created.
     */
    public AmazonS3ConfigurationTypeCgBuilder awsRegion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awsRegion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the bucket where the audit events would be logged.
     */
    public AmazonS3ConfigurationTypeCgBuilder bucketName() {
        return $_field("bucketName");
    }

    /**
     * Name of the bucket where the audit events would be logged.
     */
    public AmazonS3ConfigurationTypeCgBuilder bucketName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bucketName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the configuration belongs to.
     */
    public AmazonS3ConfigurationTypeCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group the configuration belongs to.
     */
    public AmazonS3ConfigurationTypeCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group the configuration belongs to.
     */
    public AmazonS3ConfigurationTypeCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the configuration belongs to.
     */
    public AmazonS3ConfigurationTypeCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the configuration.
     */
    public AmazonS3ConfigurationTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the configuration.
     */
    public AmazonS3ConfigurationTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public AmazonS3ConfigurationTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public AmazonS3ConfigurationTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
