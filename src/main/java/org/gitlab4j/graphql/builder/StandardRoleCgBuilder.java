package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a standard role
 */
public class StandardRoleCgBuilder extends CgTypeBuilder<StandardRoleCgBuilder> {

    public StandardRoleCgBuilder() {
        super("StandardRole");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public StandardRoleCgBuilder $_addAllFields() {
        $_field("accessLevel");
        $_field("description");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Access level as a number.
     */
    public StandardRoleCgBuilder accessLevel() {
        return $_field("accessLevel");
    }

    /**
     * Access level as a number.
     */
    public StandardRoleCgBuilder accessLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Role description.
     */
    public StandardRoleCgBuilder description() {
        return $_field("description");
    }

    /**
     * Role description.
     */
    public StandardRoleCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL path to the role details webpage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public StandardRoleCgBuilder detailsPath() {
        return $_field("detailsPath");
    }

    /**
     * URL path to the role details webpage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public StandardRoleCgBuilder detailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Role ID.
     */
    public StandardRoleCgBuilder id() {
        return $_field("id");
    }

    /**
     * Role ID.
     */
    public StandardRoleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Role name.
     */
    public StandardRoleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Role name.
     */
    public StandardRoleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
