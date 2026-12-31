package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class FindingDueDatesSetPayloadCgBuilder extends CgTypeBuilder<FindingDueDatesSetPayloadCgBuilder> {

    public FindingDueDatesSetPayloadCgBuilder() {
        super("FindingDueDatesSetPayload");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public FindingDueDatesSetPayloadCgBuilder $_addAllFields() {
        $_field("assigned");
        $_field("removed");
        $_field("skipped");
        return this;
    }

    /**
     * Number of findings for which a due date was successfully assigned.
     */
    public FindingDueDatesSetPayloadCgBuilder assigned() {
        return $_field("assigned");
    }

    /**
     * Number of findings for which a due date was successfully assigned.
     */
    public FindingDueDatesSetPayloadCgBuilder assigned(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assigned", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Errors encountered during the mutation. A maximum of 1000 errors are returned per request.
     */
    public FindingDueDatesSetPayloadCgBuilder errors(Consumer<FindingDueDatesSetErrorCgBuilder> selection) {
        return $_field("errors", new FindingDueDatesSetErrorCgBuilder(), selection);
    }

    /**
     * Errors encountered during the mutation. A maximum of 1000 errors are returned per request.
     */
    public FindingDueDatesSetPayloadCgBuilder errors(FindingDueDatesSetErrorCgBuilder selection) {
        return $_field("errors", selection);
    }

    /**
     * Errors encountered during the mutation. A maximum of 1000 errors are returned per request.
     */
    public FindingDueDatesSetPayloadCgBuilder errors(Consumer<FindingDueDatesSetErrorCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new FindingDueDatesSetErrorCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Errors encountered during the mutation. A maximum of 1000 errors are returned per request.
     */
    public FindingDueDatesSetPayloadCgBuilder errors(FindingDueDatesSetErrorCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of findings for which a due date was successfully removed.
     */
    public FindingDueDatesSetPayloadCgBuilder removed() {
        return $_field("removed");
    }

    /**
     * Number of findings for which a due date was successfully removed.
     */
    public FindingDueDatesSetPayloadCgBuilder removed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("removed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of findings that were skipped due to errors or not found.
     */
    public FindingDueDatesSetPayloadCgBuilder skipped() {
        return $_field("skipped");
    }

    /**
     * Number of findings that were skipped due to errors or not found.
     */
    public FindingDueDatesSetPayloadCgBuilder skipped(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("skipped", new CgFieldBuilder.WithoutArgs(), options);
    }
}
