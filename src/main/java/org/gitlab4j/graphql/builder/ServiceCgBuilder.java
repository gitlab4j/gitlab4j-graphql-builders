package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ServiceCgBuilder extends CgTypeBuilder<ServiceCgBuilder> {

    public ServiceCgBuilder() {
        super("Service");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ServiceCgBuilder $_addAllFields() {
        $_field("active");
        $_field("serviceType");
        $_field("type");
        return this;
    }

    /**
     * Indicates if the service is active.
     */
    public ServiceCgBuilder active() {
        return $_field("active");
    }

    /**
     * Indicates if the service is active.
     */
    public ServiceCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the service.
     */
    public ServiceCgBuilder serviceType() {
        return $_field("serviceType");
    }

    /**
     * Type of the service.
     */
    public ServiceCgBuilder serviceType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serviceType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Class name of the service.
     */
    public ServiceCgBuilder type() {
        return $_field("type");
    }

    /**
     * Class name of the service.
     */
    public ServiceCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    public ServiceCgBuilder $_onBaseService(Consumer<BaseServiceCgBuilder> selection) {
        return $_on(new BaseServiceCgBuilder(), selection);
    }

    public ServiceCgBuilder $_onBaseService(BaseServiceCgBuilder selection) {
        return $_on(selection);
    }

    public ServiceCgBuilder $_onJiraService(Consumer<JiraServiceCgBuilder> selection) {
        return $_on(new JiraServiceCgBuilder(), selection);
    }

    public ServiceCgBuilder $_onJiraService(JiraServiceCgBuilder selection) {
        return $_on(selection);
    }
}
