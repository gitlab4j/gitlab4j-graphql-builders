package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AmazonS3ConfigurationInterfaceCgBuilder extends CgTypeBuilder<AmazonS3ConfigurationInterfaceCgBuilder> {

    public AmazonS3ConfigurationInterfaceCgBuilder() {
        super("AmazonS3ConfigurationInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AmazonS3ConfigurationInterfaceCgBuilder $_addAllFields() {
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
    public AmazonS3ConfigurationInterfaceCgBuilder accessKeyXid() {
        return $_field("accessKeyXid");
    }

    /**
     * Access key ID of the Amazon S3 account.
     */
    public AmazonS3ConfigurationInterfaceCgBuilder accessKeyXid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessKeyXid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Active status of the destination.
     */
    public AmazonS3ConfigurationInterfaceCgBuilder active() {
        return $_field("active");
    }

    /**
     * Active status of the destination.
     */
    public AmazonS3ConfigurationInterfaceCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AWS region where the bucket is created.
     */
    public AmazonS3ConfigurationInterfaceCgBuilder awsRegion() {
        return $_field("awsRegion");
    }

    /**
     * AWS region where the bucket is created.
     */
    public AmazonS3ConfigurationInterfaceCgBuilder awsRegion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awsRegion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the bucket where the audit events would be logged.
     */
    public AmazonS3ConfigurationInterfaceCgBuilder bucketName() {
        return $_field("bucketName");
    }

    /**
     * Name of the bucket where the audit events would be logged.
     */
    public AmazonS3ConfigurationInterfaceCgBuilder bucketName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bucketName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the configuration.
     */
    public AmazonS3ConfigurationInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the configuration.
     */
    public AmazonS3ConfigurationInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public AmazonS3ConfigurationInterfaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the external destination to send audit events to.
     */
    public AmazonS3ConfigurationInterfaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    public AmazonS3ConfigurationInterfaceCgBuilder $_onAmazonS3ConfigurationType(Consumer<AmazonS3ConfigurationTypeCgBuilder> selection) {
        return $_on(new AmazonS3ConfigurationTypeCgBuilder(), selection);
    }

    public AmazonS3ConfigurationInterfaceCgBuilder $_onAmazonS3ConfigurationType(AmazonS3ConfigurationTypeCgBuilder selection) {
        return $_on(selection);
    }

    public AmazonS3ConfigurationInterfaceCgBuilder $_onInstanceAmazonS3ConfigurationType(Consumer<InstanceAmazonS3ConfigurationTypeCgBuilder> selection) {
        return $_on(new InstanceAmazonS3ConfigurationTypeCgBuilder(), selection);
    }

    public AmazonS3ConfigurationInterfaceCgBuilder $_onInstanceAmazonS3ConfigurationType(InstanceAmazonS3ConfigurationTypeCgBuilder selection) {
        return $_on(selection);
    }
}
