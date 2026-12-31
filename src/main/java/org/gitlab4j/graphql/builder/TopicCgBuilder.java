package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class TopicCgBuilder extends CgTypeBuilder<TopicCgBuilder> {

    public TopicCgBuilder() {
        super("Topic");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TopicCgBuilder $_addAllFields() {
        $_field("avatarUrl");
        $_field("description");
        $_field("descriptionHtml");
        $_field("id");
        $_field("name");
        $_field("title");
        return this;
    }

    /**
     * URL to avatar image file of the topic.
     */
    public TopicCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * URL to avatar image file of the topic.
     */
    public TopicCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the topic.
     */
    public TopicCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the topic.
     */
    public TopicCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public TopicCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public TopicCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the topic.
     */
    public TopicCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the topic.
     */
    public TopicCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the topic.
     */
    public TopicCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the topic.
     */
    public TopicCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the topic.
     */
    public TopicCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the topic.
     */
    public TopicCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
