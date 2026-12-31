package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class TimeTrackingTimelogCategoryCgBuilder extends CgTypeBuilder<TimeTrackingTimelogCategoryCgBuilder> {

    public TimeTrackingTimelogCategoryCgBuilder() {
        super("TimeTrackingTimelogCategory");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TimeTrackingTimelogCategoryCgBuilder $_addAllFields() {
        $_field("billable");
        $_field("billingRate");
        $_field("color");
        $_field("createdAt");
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Whether the category is billable or not.
     */
    public TimeTrackingTimelogCategoryCgBuilder billable() {
        return $_field("billable");
    }

    /**
     * Whether the category is billable or not.
     */
    public TimeTrackingTimelogCategoryCgBuilder billable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("billable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Billing rate for the category.
     */
    public TimeTrackingTimelogCategoryCgBuilder billingRate() {
        return $_field("billingRate");
    }

    /**
     * Billing rate for the category.
     */
    public TimeTrackingTimelogCategoryCgBuilder billingRate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("billingRate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Color assigned to the category.
     */
    public TimeTrackingTimelogCategoryCgBuilder color() {
        return $_field("color");
    }

    /**
     * Color assigned to the category.
     */
    public TimeTrackingTimelogCategoryCgBuilder color(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the category was created.
     */
    public TimeTrackingTimelogCategoryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the category was created.
     */
    public TimeTrackingTimelogCategoryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the category.
     */
    public TimeTrackingTimelogCategoryCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the category.
     */
    public TimeTrackingTimelogCategoryCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the timelog category.
     */
    public TimeTrackingTimelogCategoryCgBuilder id() {
        return $_field("id");
    }

    /**
     * Internal ID of the timelog category.
     */
    public TimeTrackingTimelogCategoryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the category.
     */
    public TimeTrackingTimelogCategoryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the category.
     */
    public TimeTrackingTimelogCategoryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the category was last updated.
     */
    public TimeTrackingTimelogCategoryCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * When the category was last updated.
     */
    public TimeTrackingTimelogCategoryCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
