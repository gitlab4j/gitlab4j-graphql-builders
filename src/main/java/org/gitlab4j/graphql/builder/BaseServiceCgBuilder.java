package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class BaseServiceCgBuilder extends CgTypeBuilder<BaseServiceCgBuilder> {

    public BaseServiceCgBuilder() {
        super("BaseService");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BaseServiceCgBuilder $_addAllFields() {
        $_field("active");
        $_field("serviceType");
        $_field("type");
        return this;
    }

    /**
     * Indicates if the service is active.
     */
    public BaseServiceCgBuilder active() {
        return $_field("active");
    }

    /**
     * Indicates if the service is active.
     */
    public BaseServiceCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the service.
     */
    public BaseServiceCgBuilder serviceType() {
        return $_field("serviceType");
    }

    /**
     * Type of the service.
     */
    public BaseServiceCgBuilder serviceType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serviceType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Class name of the service.
     */
    public BaseServiceCgBuilder type() {
        return $_field("type");
    }

    /**
     * Class name of the service.
     */
    public BaseServiceCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
