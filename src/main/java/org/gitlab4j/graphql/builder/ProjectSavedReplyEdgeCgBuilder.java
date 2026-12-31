package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ProjectSavedReplyEdgeCgBuilder extends CgTypeBuilder<ProjectSavedReplyEdgeCgBuilder> {

    public ProjectSavedReplyEdgeCgBuilder() {
        super("ProjectSavedReplyEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectSavedReplyEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectSavedReplyEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectSavedReplyEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectSavedReplyEdgeCgBuilder node(Consumer<ProjectSavedReplyCgBuilder> selection) {
        return $_field("node", new ProjectSavedReplyCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectSavedReplyEdgeCgBuilder node(ProjectSavedReplyCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectSavedReplyEdgeCgBuilder node(Consumer<ProjectSavedReplyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ProjectSavedReplyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectSavedReplyEdgeCgBuilder node(ProjectSavedReplyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
