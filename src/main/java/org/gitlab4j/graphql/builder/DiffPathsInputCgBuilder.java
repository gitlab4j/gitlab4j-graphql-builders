package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class DiffPathsInputCgBuilder extends CgInputBuilder<DiffPathsInputCgBuilder> {

    public DiffPathsInputCgBuilder() {
        super("DiffPathsInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public DiffPathsInputCgBuilder $_addAllFields() {
        $_field("newPath");
        $_field("oldPath");
        return this;
    }

    /**
     * Path of the file on the HEAD SHA.
     */
    public DiffPathsInputCgBuilder newPath() {
        return $_field("newPath");
    }

    /**
     * Path of the file on the HEAD SHA.
     */
    public DiffPathsInputCgBuilder newPath(Consumer<CgInputFieldBuilder> options) {
        return $_field("newPath", options);
    }

    /**
     * Path of the file on the start SHA.
     */
    public DiffPathsInputCgBuilder oldPath() {
        return $_field("oldPath");
    }

    /**
     * Path of the file on the start SHA.
     */
    public DiffPathsInputCgBuilder oldPath(Consumer<CgInputFieldBuilder> options) {
        return $_field("oldPath", options);
    }
}
