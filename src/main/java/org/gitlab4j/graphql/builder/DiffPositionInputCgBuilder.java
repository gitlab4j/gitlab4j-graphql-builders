package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class DiffPositionInputCgBuilder extends CgInputBuilder<DiffPositionInputCgBuilder> {

    public DiffPositionInputCgBuilder() {
        super("DiffPositionInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public DiffPositionInputCgBuilder $_addAllFields() {
        $_field("baseSha");
        $_field("headSha");
        $_field("startSha");
        $_field("paths");
        $_field("newLine");
        $_field("oldLine");
        return this;
    }

    /**
     * Merge base of the branch the comment was made on.
     */
    public DiffPositionInputCgBuilder baseSha() {
        return $_field("baseSha");
    }

    /**
     * Merge base of the branch the comment was made on.
     */
    public DiffPositionInputCgBuilder baseSha(Consumer<CgInputFieldBuilder> options) {
        return $_field("baseSha", options);
    }

    /**
     * SHA of the HEAD at the time the comment was made.
     */
    public DiffPositionInputCgBuilder headSha() {
        return $_field("headSha");
    }

    /**
     * SHA of the HEAD at the time the comment was made.
     */
    public DiffPositionInputCgBuilder headSha(Consumer<CgInputFieldBuilder> options) {
        return $_field("headSha", options);
    }

    /**
     * SHA of the branch being compared against.
     */
    public DiffPositionInputCgBuilder startSha() {
        return $_field("startSha");
    }

    /**
     * SHA of the branch being compared against.
     */
    public DiffPositionInputCgBuilder startSha(Consumer<CgInputFieldBuilder> options) {
        return $_field("startSha", options);
    }

    /**
     * The paths of the file that was changed. Both of the properties of this input are optional, but at least one of them is required
     */
    public DiffPositionInputCgBuilder paths() {
        return $_field("paths");
    }

    /**
     * The paths of the file that was changed. Both of the properties of this input are optional, but at least one of them is required
     */
    public DiffPositionInputCgBuilder paths(Consumer<DiffPathsInputCgBuilder> selection) {
        return $_field("paths", new DiffPathsInputCgBuilder(), selection);
    }

    /**
     * The paths of the file that was changed. Both of the properties of this input are optional, but at least one of them is required
     */
    public DiffPositionInputCgBuilder paths(Consumer<DiffPathsInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("paths", new DiffPathsInputCgBuilder(), selection, options);
    }

    /**
     * Line on HEAD SHA that was changed. Please see the [REST API Documentation](https://docs.gitlab.com/api/discussions/#create-a-new-thread-in-the-merge-request-diff) for more information on how to use this field.
     */
    public DiffPositionInputCgBuilder newLine() {
        return $_field("newLine");
    }

    /**
     * Line on HEAD SHA that was changed. Please see the [REST API Documentation](https://docs.gitlab.com/api/discussions/#create-a-new-thread-in-the-merge-request-diff) for more information on how to use this field.
     */
    public DiffPositionInputCgBuilder newLine(Consumer<CgInputFieldBuilder> options) {
        return $_field("newLine", options);
    }

    /**
     * Line on start SHA that was changed. Please see the [REST API Documentation](https://docs.gitlab.com/api/discussions/#create-a-new-thread-in-the-merge-request-diff) for more information on how to use this field.
     */
    public DiffPositionInputCgBuilder oldLine() {
        return $_field("oldLine");
    }

    /**
     * Line on start SHA that was changed. Please see the [REST API Documentation](https://docs.gitlab.com/api/discussions/#create-a-new-thread-in-the-merge-request-diff) for more information on how to use this field.
     */
    public DiffPositionInputCgBuilder oldLine(Consumer<CgInputFieldBuilder> options) {
        return $_field("oldLine", options);
    }
}
