package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Maven virtual registry
 */
public class MavenRegistryCgBuilder extends CgTypeBuilder<MavenRegistryCgBuilder> {

    public MavenRegistryCgBuilder() {
        super("MavenRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MavenRegistryCgBuilder $_addAllFields() {
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Description of the virtual registry.
     */
    public MavenRegistryCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the virtual registry.
     */
    public MavenRegistryCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the virtual registry.
     */
    public MavenRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the virtual registry.
     */
    public MavenRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the virtual registry.
     */
    public MavenRegistryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the virtual registry.
     */
    public MavenRegistryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the virtual registry was updated.
     */
    public MavenRegistryCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the virtual registry was updated.
     */
    public MavenRegistryCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
