package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an iteration cadence
 */
public class IterationCadenceCgBuilder extends CgTypeBuilder<IterationCadenceCgBuilder> {

    public IterationCadenceCgBuilder() {
        super("IterationCadence");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IterationCadenceCgBuilder $_addAllFields() {
        $_field("active");
        $_field("automatic");
        $_field("description");
        $_field("durationInWeeks");
        $_field("id");
        $_field("iterationsInAdvance");
        $_field("rollOver");
        $_field("startDate");
        $_field("title");
        return this;
    }

    /**
     * Whether the iteration cadence is active.
     */
    public IterationCadenceCgBuilder active() {
        return $_field("active");
    }

    /**
     * Whether the iteration cadence is active.
     */
    public IterationCadenceCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the iteration cadence should automatically generate upcoming iterations.
     */
    public IterationCadenceCgBuilder automatic() {
        return $_field("automatic");
    }

    /**
     * Whether the iteration cadence should automatically generate upcoming iterations.
     */
    public IterationCadenceCgBuilder automatic(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("automatic", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the iteration cadence. Maximum length is 5000 characters.
     */
    public IterationCadenceCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the iteration cadence. Maximum length is 5000 characters.
     */
    public IterationCadenceCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duration in weeks of the iterations within the cadence.
     */
    public IterationCadenceCgBuilder durationInWeeks() {
        return $_field("durationInWeeks");
    }

    /**
     * Duration in weeks of the iterations within the cadence.
     */
    public IterationCadenceCgBuilder durationInWeeks(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("durationInWeeks", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the iteration cadence.
     */
    public IterationCadenceCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the iteration cadence.
     */
    public IterationCadenceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of future iterations to schedule in addition to the current one.
     */
    public IterationCadenceCgBuilder iterationsInAdvance() {
        return $_field("iterationsInAdvance");
    }

    /**
     * Number of future iterations to schedule in addition to the current one.
     */
    public IterationCadenceCgBuilder iterationsInAdvance(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iterationsInAdvance", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the iteration cadence should roll over issues to the next iteration or not.
     */
    public IterationCadenceCgBuilder rollOver() {
        return $_field("rollOver");
    }

    /**
     * Whether the iteration cadence should roll over issues to the next iteration or not.
     */
    public IterationCadenceCgBuilder rollOver(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rollOver", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the automation start date.
     */
    public IterationCadenceCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Timestamp of the automation start date.
     */
    public IterationCadenceCgBuilder startDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the iteration cadence.
     */
    public IterationCadenceCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the iteration cadence.
     */
    public IterationCadenceCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
