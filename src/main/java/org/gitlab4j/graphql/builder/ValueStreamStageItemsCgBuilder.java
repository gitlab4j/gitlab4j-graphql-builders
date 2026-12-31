package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ValueStreamStageItemsCgBuilder extends CgTypeBuilder<ValueStreamStageItemsCgBuilder> {

    public ValueStreamStageItemsCgBuilder() {
        super("ValueStreamStageItems");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ValueStreamStageItemsCgBuilder $_addAllFields() {
        $_field("duration");
        $_field("durationInMilliseconds");
        $_field("endEventTimestamp");
        return this;
    }

    /**
     * Duration of the item on the stage.
     */
    public ValueStreamStageItemsCgBuilder duration() {
        return $_field("duration");
    }

    /**
     * Duration of the item on the stage.
     */
    public ValueStreamStageItemsCgBuilder duration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duration of item on stage in milliseconds.
     */
    public ValueStreamStageItemsCgBuilder durationInMilliseconds() {
        return $_field("durationInMilliseconds");
    }

    /**
     * Duration of item on stage in milliseconds.
     */
    public ValueStreamStageItemsCgBuilder durationInMilliseconds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("durationInMilliseconds", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When exited the stage.
     */
    public ValueStreamStageItemsCgBuilder endEventTimestamp() {
        return $_field("endEventTimestamp");
    }

    /**
     * When exited the stage.
     */
    public ValueStreamStageItemsCgBuilder endEventTimestamp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endEventTimestamp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Item record.
     */
    public ValueStreamStageItemsCgBuilder record(Consumer<IssuableCgBuilder> selection) {
        return $_field("record", new IssuableCgBuilder(), selection);
    }

    /**
     * Item record.
     */
    public ValueStreamStageItemsCgBuilder record(IssuableCgBuilder selection) {
        return $_field("record", selection);
    }

    /**
     * Item record.
     */
    public ValueStreamStageItemsCgBuilder record(Consumer<IssuableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("record", new IssuableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Item record.
     */
    public ValueStreamStageItemsCgBuilder record(IssuableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("record", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
