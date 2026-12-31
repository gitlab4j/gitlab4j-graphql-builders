package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class StatusActionCgBuilder extends CgTypeBuilder<StatusActionCgBuilder> {

    public StatusActionCgBuilder() {
        super("StatusAction");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public StatusActionCgBuilder $_addAllFields() {
        $_field("buttonTitle");
        $_field("icon");
        $_field("id");
        $_field("method");
        $_field("path");
        $_field("title");
        return this;
    }

    /**
     * Title for the button, for example: Retry the job.
     */
    public StatusActionCgBuilder buttonTitle() {
        return $_field("buttonTitle");
    }

    /**
     * Title for the button, for example: Retry the job.
     */
    public StatusActionCgBuilder buttonTitle(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("buttonTitle", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom confirmation message for a manual job. Introduced in GitLab 17.0: Status: Experiment.
     */
    public StatusActionCgBuilder confirmationMessage() {
        return $_field("confirmationMessage");
    }

    /**
     * Custom confirmation message for a manual job. Introduced in GitLab 17.0: Status: Experiment.
     */
    public StatusActionCgBuilder confirmationMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("confirmationMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Icon used in the action button.
     */
    public StatusActionCgBuilder icon() {
        return $_field("icon");
    }

    /**
     * Icon used in the action button.
     */
    public StatusActionCgBuilder icon(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("icon", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID for a status action.
     */
    public StatusActionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID for a status action.
     */
    public StatusActionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Method for the action, for example: :post.
     */
    public StatusActionCgBuilder method() {
        return $_field("method");
    }

    /**
     * Method for the action, for example: :post.
     */
    public StatusActionCgBuilder method(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("method", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path for the action.
     */
    public StatusActionCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path for the action.
     */
    public StatusActionCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title for the action, for example: Retry.
     */
    public StatusActionCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title for the action, for example: Retry.
     */
    public StatusActionCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
