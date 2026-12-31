package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DetailedStatusCgBuilder extends CgTypeBuilder<DetailedStatusCgBuilder> {

    public DetailedStatusCgBuilder() {
        super("DetailedStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DetailedStatusCgBuilder $_addAllFields() {
        $_field("deploymentDetailsPath");
        $_field("detailsPath");
        $_field("favicon");
        $_field("hasDetails");
        $_field("id");
        $_field("label");
        $_field("name");
        $_field("tooltip");
        return this;
    }

    /**
     * Action information for the status. This includes method, button title, icon, path, and title.
     */
    public DetailedStatusCgBuilder action(Consumer<StatusActionCgBuilder> selection) {
        return $_field("action", new StatusActionCgBuilder(), selection);
    }

    /**
     * Action information for the status. This includes method, button title, icon, path, and title.
     */
    public DetailedStatusCgBuilder action(StatusActionCgBuilder selection) {
        return $_field("action", selection);
    }

    /**
     * Action information for the status. This includes method, button title, icon, path, and title.
     */
    public DetailedStatusCgBuilder action(Consumer<StatusActionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("action", new StatusActionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Action information for the status. This includes method, button title, icon, path, and title.
     */
    public DetailedStatusCgBuilder action(StatusActionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("action", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the deployment details for the status.
     */
    public DetailedStatusCgBuilder deploymentDetailsPath() {
        return $_field("deploymentDetailsPath");
    }

    /**
     * Path of the deployment details for the status.
     */
    public DetailedStatusCgBuilder deploymentDetailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deploymentDetailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the details for the status.
     */
    public DetailedStatusCgBuilder detailsPath() {
        return $_field("detailsPath");
    }

    /**
     * Path of the details for the status.
     */
    public DetailedStatusCgBuilder detailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Favicon of the status.
     */
    public DetailedStatusCgBuilder favicon() {
        return $_field("favicon");
    }

    /**
     * Favicon of the status.
     */
    public DetailedStatusCgBuilder favicon(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("favicon", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group of the status. Deprecated in GitLab 16.4: The `group` attribute is deprecated. Use `name` instead.
     *
     * @deprecated The `group` attribute is deprecated. Use `name` instead. Deprecated in GitLab 16.4.
     */
    @Deprecated
    public DetailedStatusCgBuilder group() {
        return $_field("group");
    }

    /**
     * Group of the status. Deprecated in GitLab 16.4: The `group` attribute is deprecated. Use `name` instead.
     *
     * @deprecated The `group` attribute is deprecated. Use `name` instead. Deprecated in GitLab 16.4.
     */
    @Deprecated
    public DetailedStatusCgBuilder group(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the status has further details.
     */
    public DetailedStatusCgBuilder hasDetails() {
        return $_field("hasDetails");
    }

    /**
     * Indicates if the status has further details.
     */
    public DetailedStatusCgBuilder hasDetails(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasDetails", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Icon of the status. Deprecated in GitLab 16.4: The `icon` attribute is deprecated. Use `name` to identify the status to display instead.
     *
     * @deprecated The `icon` attribute is deprecated. Use `name` to identify the status to display instead. Deprecated in GitLab 16.4.
     */
    @Deprecated
    public DetailedStatusCgBuilder icon() {
        return $_field("icon");
    }

    /**
     * Icon of the status. Deprecated in GitLab 16.4: The `icon` attribute is deprecated. Use `name` to identify the status to display instead.
     *
     * @deprecated The `icon` attribute is deprecated. Use `name` to identify the status to display instead. Deprecated in GitLab 16.4.
     */
    @Deprecated
    public DetailedStatusCgBuilder icon(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("icon", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID for a detailed status.
     */
    public DetailedStatusCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID for a detailed status.
     */
    public DetailedStatusCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable label of the status (e.g. success).
     */
    public DetailedStatusCgBuilder label() {
        return $_field("label");
    }

    /**
     * Human-readable label of the status (e.g. success).
     */
    public DetailedStatusCgBuilder label(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Machine-readable status name (e.g. SUCCESS).
     */
    public DetailedStatusCgBuilder name() {
        return $_field("name");
    }

    /**
     * Machine-readable status name (e.g. SUCCESS).
     */
    public DetailedStatusCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Text of the status. Deprecated in GitLab 16.4: The `text` attribute is being deprecated. Use `label` instead.
     *
     * @deprecated The `text` attribute is being deprecated. Use `label` instead. Deprecated in GitLab 16.4.
     */
    @Deprecated
    public DetailedStatusCgBuilder text() {
        return $_field("text");
    }

    /**
     * Text of the status. Deprecated in GitLab 16.4: The `text` attribute is being deprecated. Use `label` instead.
     *
     * @deprecated The `text` attribute is being deprecated. Use `label` instead. Deprecated in GitLab 16.4.
     */
    @Deprecated
    public DetailedStatusCgBuilder text(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("text", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tooltip associated with the status.
     */
    public DetailedStatusCgBuilder tooltip() {
        return $_field("tooltip");
    }

    /**
     * Tooltip associated with the status.
     */
    public DetailedStatusCgBuilder tooltip(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tooltip", new CgFieldBuilder.WithoutArgs(), options);
    }
}
