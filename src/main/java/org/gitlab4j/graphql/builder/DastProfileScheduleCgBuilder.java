package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a DAST profile schedule.
 */
public class DastProfileScheduleCgBuilder extends CgTypeBuilder<DastProfileScheduleCgBuilder> {

    public DastProfileScheduleCgBuilder() {
        super("DastProfileSchedule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastProfileScheduleCgBuilder $_addAllFields() {
        $_field("active");
        $_field("id");
        $_field("nextRunAt");
        $_field("ownerValid");
        $_field("startsAt");
        $_field("timezone");
        return this;
    }

    /**
     * Status of the DAST profile schedule.
     */
    public DastProfileScheduleCgBuilder active() {
        return $_field("active");
    }

    /**
     * Status of the DAST profile schedule.
     */
    public DastProfileScheduleCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cadence of the DAST profile schedule.
     */
    public DastProfileScheduleCgBuilder cadence(Consumer<DastProfileCadenceCgBuilder> selection) {
        return $_field("cadence", new DastProfileCadenceCgBuilder(), selection);
    }

    /**
     * Cadence of the DAST profile schedule.
     */
    public DastProfileScheduleCgBuilder cadence(DastProfileCadenceCgBuilder selection) {
        return $_field("cadence", selection);
    }

    /**
     * Cadence of the DAST profile schedule.
     */
    public DastProfileScheduleCgBuilder cadence(Consumer<DastProfileCadenceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cadence", new DastProfileCadenceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cadence of the DAST profile schedule.
     */
    public DastProfileScheduleCgBuilder cadence(DastProfileCadenceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cadence", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the DAST profile schedule.
     */
    public DastProfileScheduleCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the DAST profile schedule.
     */
    public DastProfileScheduleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Next run time of the DAST profile schedule in the given timezone.
     */
    public DastProfileScheduleCgBuilder nextRunAt() {
        return $_field("nextRunAt");
    }

    /**
     * Next run time of the DAST profile schedule in the given timezone.
     */
    public DastProfileScheduleCgBuilder nextRunAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nextRunAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the current owner of the DAST profile schedule.
     */
    public DastProfileScheduleCgBuilder ownerValid() {
        return $_field("ownerValid");
    }

    /**
     * Status of the current owner of the DAST profile schedule.
     */
    public DastProfileScheduleCgBuilder ownerValid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ownerValid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start time of the DAST profile schedule in the given timezone.
     */
    public DastProfileScheduleCgBuilder startsAt() {
        return $_field("startsAt");
    }

    /**
     * Start time of the DAST profile schedule in the given timezone.
     */
    public DastProfileScheduleCgBuilder startsAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startsAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time zone of the start time of the DAST profile schedule.
     */
    public DastProfileScheduleCgBuilder timezone() {
        return $_field("timezone");
    }

    /**
     * Time zone of the start time of the DAST profile schedule.
     */
    public DastProfileScheduleCgBuilder timezone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timezone", new CgFieldBuilder.WithoutArgs(), options);
    }
}
