package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A design pinned to a specific version. The image field reflects the design as of the associated version
 */
public class DesignAtVersionCgBuilder extends CgTypeBuilder<DesignAtVersionCgBuilder> {

    public DesignAtVersionCgBuilder() {
        super("DesignAtVersion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DesignAtVersionCgBuilder $_addAllFields() {
        $_field("event");
        $_field("filename");
        $_field("fullPath");
        $_field("id");
        $_field("image");
        $_field("imageV432x230");
        $_field("notesCount");
        return this;
    }

    /**
     * Underlying design.
     */
    public DesignAtVersionCgBuilder design(Consumer<DesignCgBuilder> selection) {
        return $_field("design", new DesignCgBuilder(), selection);
    }

    /**
     * Underlying design.
     */
    public DesignAtVersionCgBuilder design(DesignCgBuilder selection) {
        return $_field("design", selection);
    }

    /**
     * Underlying design.
     */
    public DesignAtVersionCgBuilder design(Consumer<DesignCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("design", new DesignCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Underlying design.
     */
    public DesignAtVersionCgBuilder design(DesignCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("design", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Diff refs for the design.
     */
    public DesignAtVersionCgBuilder diffRefs(Consumer<DiffRefsCgBuilder> selection) {
        return $_field("diffRefs", new DiffRefsCgBuilder(), selection);
    }

    /**
     * Diff refs for the design.
     */
    public DesignAtVersionCgBuilder diffRefs(DiffRefsCgBuilder selection) {
        return $_field("diffRefs", selection);
    }

    /**
     * Diff refs for the design.
     */
    public DesignAtVersionCgBuilder diffRefs(Consumer<DiffRefsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffRefs", new DiffRefsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Diff refs for the design.
     */
    public DesignAtVersionCgBuilder diffRefs(DiffRefsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffRefs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How the design was changed in the current version.
     */
    public DesignAtVersionCgBuilder event() {
        return $_field("event");
    }

    /**
     * How the design was changed in the current version.
     */
    public DesignAtVersionCgBuilder event(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("event", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Filename of the design.
     */
    public DesignAtVersionCgBuilder filename() {
        return $_field("filename");
    }

    /**
     * Filename of the design.
     */
    public DesignAtVersionCgBuilder filename(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filename", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path to the design file.
     */
    public DesignAtVersionCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path to the design file.
     */
    public DesignAtVersionCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the design.
     */
    public DesignAtVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the design.
     */
    public DesignAtVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the full-sized image.
     */
    public DesignAtVersionCgBuilder image() {
        return $_field("image");
    }

    /**
     * URL of the full-sized image.
     */
    public DesignAtVersionCgBuilder image(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("image", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The URL of the design resized to fit within the bounds of 432x230. This will be `null` if the image has not been generated
     */
    public DesignAtVersionCgBuilder imageV432x230() {
        return $_field("imageV432x230");
    }

    /**
     * The URL of the design resized to fit within the bounds of 432x230. This will be `null` if the image has not been generated
     */
    public DesignAtVersionCgBuilder imageV432x230(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imageV432x230", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue the design belongs to.
     */
    public DesignAtVersionCgBuilder issue(Consumer<IssueCgBuilder> selection) {
        return $_field("issue", new IssueCgBuilder(), selection);
    }

    /**
     * Issue the design belongs to.
     */
    public DesignAtVersionCgBuilder issue(IssueCgBuilder selection) {
        return $_field("issue", selection);
    }

    /**
     * Issue the design belongs to.
     */
    public DesignAtVersionCgBuilder issue(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue the design belongs to.
     */
    public DesignAtVersionCgBuilder issue(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of user-created notes for the design.
     */
    public DesignAtVersionCgBuilder notesCount() {
        return $_field("notesCount");
    }

    /**
     * Total count of user-created notes for the design.
     */
    public DesignAtVersionCgBuilder notesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("notesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the design belongs to.
     */
    public DesignAtVersionCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the design belongs to.
     */
    public DesignAtVersionCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the design belongs to.
     */
    public DesignAtVersionCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the design belongs to.
     */
    public DesignAtVersionCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version the design-at-versions is pinned to.
     */
    public DesignAtVersionCgBuilder version(Consumer<DesignVersionCgBuilder> selection) {
        return $_field("version", new DesignVersionCgBuilder(), selection);
    }

    /**
     * Version the design-at-versions is pinned to.
     */
    public DesignAtVersionCgBuilder version(DesignVersionCgBuilder selection) {
        return $_field("version", selection);
    }

    /**
     * Version the design-at-versions is pinned to.
     */
    public DesignAtVersionCgBuilder version(Consumer<DesignVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new DesignVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version the design-at-versions is pinned to.
     */
    public DesignAtVersionCgBuilder version(DesignVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
