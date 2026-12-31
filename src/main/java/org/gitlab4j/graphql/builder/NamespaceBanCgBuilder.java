package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NamespaceBanCgBuilder extends CgTypeBuilder<NamespaceBanCgBuilder> {

    public NamespaceBanCgBuilder() {
        super("NamespaceBan");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NamespaceBanCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * Global ID of the namespace ban.
     */
    public NamespaceBanCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the namespace ban.
     */
    public NamespaceBanCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Root namespace to which the ban applies.
     */
    public NamespaceBanCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Root namespace to which the ban applies.
     */
    public NamespaceBanCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Root namespace to which the ban applies.
     */
    public NamespaceBanCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Root namespace to which the ban applies.
     */
    public NamespaceBanCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User to which the namespace ban applies.
     */
    public NamespaceBanCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User to which the namespace ban applies.
     */
    public NamespaceBanCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User to which the namespace ban applies.
     */
    public NamespaceBanCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User to which the namespace ban applies.
     */
    public NamespaceBanCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
