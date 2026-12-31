package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiRunnerEdgeCgBuilder extends CgTypeBuilder<CiRunnerEdgeCgBuilder> {

    public CiRunnerEdgeCgBuilder() {
        super("CiRunnerEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiRunnerEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        $_field("editUrl");
        $_field("webUrl");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiRunnerEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiRunnerEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the runner edit page. The value depends on where you put the field in the query. You can use it for projects or groups.
     */
    public CiRunnerEdgeCgBuilder editUrl() {
        return $_field("editUrl");
    }

    /**
     * Web URL of the runner edit page. The value depends on where you put the field in the query. You can use it for projects or groups.
     */
    public CiRunnerEdgeCgBuilder editUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiRunnerEdgeCgBuilder node(Consumer<CiRunnerCgBuilder> selection) {
        return $_field("node", new CiRunnerCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiRunnerEdgeCgBuilder node(CiRunnerCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiRunnerEdgeCgBuilder node(Consumer<CiRunnerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiRunnerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiRunnerEdgeCgBuilder node(CiRunnerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the runner. The value depends on where you put the field in the query. You can use it for projects or groups.
     */
    public CiRunnerEdgeCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the runner. The value depends on where you put the field in the query. You can use it for projects or groups.
     */
    public CiRunnerEdgeCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
