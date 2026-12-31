package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DependencyPathPageInfoCgBuilder extends CgTypeBuilder<DependencyPathPageInfoCgBuilder> {

    public DependencyPathPageInfoCgBuilder() {
        super("DependencyPathPageInfo");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyPathPageInfoCgBuilder $_addAllFields() {
        $_field("endCursor");
        $_field("hasNextPage");
        $_field("hasPreviousPage");
        $_field("startCursor");
        return this;
    }

    /**
     * When paginating forwards, the cursor to continue.
     */
    public DependencyPathPageInfoCgBuilder endCursor() {
        return $_field("endCursor");
    }

    /**
     * When paginating forwards, the cursor to continue.
     */
    public DependencyPathPageInfoCgBuilder endCursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endCursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When paginating forwards, are there more items?.
     */
    public DependencyPathPageInfoCgBuilder hasNextPage() {
        return $_field("hasNextPage");
    }

    /**
     * When paginating forwards, are there more items?.
     */
    public DependencyPathPageInfoCgBuilder hasNextPage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasNextPage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When paginating backwards, are there more items?.
     */
    public DependencyPathPageInfoCgBuilder hasPreviousPage() {
        return $_field("hasPreviousPage");
    }

    /**
     * When paginating backwards, are there more items?.
     */
    public DependencyPathPageInfoCgBuilder hasPreviousPage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasPreviousPage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When paginating backwards, the cursor to continue.
     */
    public DependencyPathPageInfoCgBuilder startCursor() {
        return $_field("startCursor");
    }

    /**
     * When paginating backwards, the cursor to continue.
     */
    public DependencyPathPageInfoCgBuilder startCursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startCursor", new CgFieldBuilder.WithoutArgs(), options);
    }
}
