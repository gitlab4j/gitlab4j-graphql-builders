package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a start and due date widget
 */
public class WorkItemWidgetStartAndDueDateCgBuilder extends CgTypeBuilder<WorkItemWidgetStartAndDueDateCgBuilder> {

    public WorkItemWidgetStartAndDueDateCgBuilder() {
        super("WorkItemWidgetStartAndDueDate");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder $_addAllFields() {
        $_field("dueDate");
        $_field("isFixed");
        $_field("rollUp");
        $_field("startDate");
        $_field("type");
        return this;
    }

    /**
     * Due date of the work item.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder dueDate() {
        return $_field("dueDate");
    }

    /**
     * Due date of the work item.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder dueDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates which milestone sources the rolled up due date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder dueDateSourcingMilestone(Consumer<MilestoneCgBuilder> selection) {
        return $_field("dueDateSourcingMilestone", new MilestoneCgBuilder(), selection);
    }

    /**
     * Indicates which milestone sources the rolled up due date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder dueDateSourcingMilestone(MilestoneCgBuilder selection) {
        return $_field("dueDateSourcingMilestone", selection);
    }

    /**
     * Indicates which milestone sources the rolled up due date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder dueDateSourcingMilestone(Consumer<MilestoneCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDateSourcingMilestone", new MilestoneCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates which milestone sources the rolled up due date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder dueDateSourcingMilestone(MilestoneCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDateSourcingMilestone", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates which work_item sources the rolled up due date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder dueDateSourcingWorkItem(Consumer<WorkItemCgBuilder> selection) {
        return $_field("dueDateSourcingWorkItem", new WorkItemCgBuilder(), selection);
    }

    /**
     * Indicates which work_item sources the rolled up due date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder dueDateSourcingWorkItem(WorkItemCgBuilder selection) {
        return $_field("dueDateSourcingWorkItem", selection);
    }

    /**
     * Indicates which work_item sources the rolled up due date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder dueDateSourcingWorkItem(Consumer<WorkItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDateSourcingWorkItem", new WorkItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates which work_item sources the rolled up due date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder dueDateSourcingWorkItem(WorkItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDateSourcingWorkItem", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the work item is using fixed dates.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder isFixed() {
        return $_field("isFixed");
    }

    /**
     * Indicates if the work item is using fixed dates.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder isFixed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isFixed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the work item can use rolled up dates.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder rollUp() {
        return $_field("rollUp");
    }

    /**
     * Indicates if the work item can use rolled up dates.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder rollUp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rollUp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start date of the work item.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Start date of the work item.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder startDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates which milestone sources the rolled up start date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder startDateSourcingMilestone(Consumer<MilestoneCgBuilder> selection) {
        return $_field("startDateSourcingMilestone", new MilestoneCgBuilder(), selection);
    }

    /**
     * Indicates which milestone sources the rolled up start date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder startDateSourcingMilestone(MilestoneCgBuilder selection) {
        return $_field("startDateSourcingMilestone", selection);
    }

    /**
     * Indicates which milestone sources the rolled up start date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder startDateSourcingMilestone(Consumer<MilestoneCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDateSourcingMilestone", new MilestoneCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates which milestone sources the rolled up start date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder startDateSourcingMilestone(MilestoneCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDateSourcingMilestone", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates which work_item sources the rolled up start date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder startDateSourcingWorkItem(Consumer<WorkItemCgBuilder> selection) {
        return $_field("startDateSourcingWorkItem", new WorkItemCgBuilder(), selection);
    }

    /**
     * Indicates which work_item sources the rolled up start date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder startDateSourcingWorkItem(WorkItemCgBuilder selection) {
        return $_field("startDateSourcingWorkItem", selection);
    }

    /**
     * Indicates which work_item sources the rolled up start date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder startDateSourcingWorkItem(Consumer<WorkItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDateSourcingWorkItem", new WorkItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates which work_item sources the rolled up start date.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder startDateSourcingWorkItem(WorkItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDateSourcingWorkItem", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetStartAndDueDateCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
