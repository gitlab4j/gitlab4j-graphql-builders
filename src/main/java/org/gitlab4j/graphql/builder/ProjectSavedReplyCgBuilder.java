package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ProjectSavedReplyCgBuilder extends CgTypeBuilder<ProjectSavedReplyCgBuilder> {

    public ProjectSavedReplyCgBuilder() {
        super("ProjectSavedReply");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectSavedReplyCgBuilder $_addAllFields() {
        $_field("content");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Content of the saved reply.
     */
    public ProjectSavedReplyCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the saved reply.
     */
    public ProjectSavedReplyCgBuilder content(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("content", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the project-level saved reply.
     */
    public ProjectSavedReplyCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the project-level saved reply.
     */
    public ProjectSavedReplyCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the saved reply.
     */
    public ProjectSavedReplyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the saved reply.
     */
    public ProjectSavedReplyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
