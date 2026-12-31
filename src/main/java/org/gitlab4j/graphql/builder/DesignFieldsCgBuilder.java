package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DesignFieldsCgBuilder extends CgTypeBuilder<DesignFieldsCgBuilder> {

    public DesignFieldsCgBuilder() {
        super("DesignFields");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DesignFieldsCgBuilder $_addAllFields() {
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
     * Diff refs for the design.
     */
    public DesignFieldsCgBuilder diffRefs(Consumer<DiffRefsCgBuilder> selection) {
        return $_field("diffRefs", new DiffRefsCgBuilder(), selection);
    }

    /**
     * Diff refs for the design.
     */
    public DesignFieldsCgBuilder diffRefs(DiffRefsCgBuilder selection) {
        return $_field("diffRefs", selection);
    }

    /**
     * Diff refs for the design.
     */
    public DesignFieldsCgBuilder diffRefs(Consumer<DiffRefsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffRefs", new DiffRefsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Diff refs for the design.
     */
    public DesignFieldsCgBuilder diffRefs(DiffRefsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffRefs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How the design was changed in the current version.
     */
    public DesignFieldsCgBuilder event() {
        return $_field("event");
    }

    /**
     * How the design was changed in the current version.
     */
    public DesignFieldsCgBuilder event(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("event", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Filename of the design.
     */
    public DesignFieldsCgBuilder filename() {
        return $_field("filename");
    }

    /**
     * Filename of the design.
     */
    public DesignFieldsCgBuilder filename(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filename", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path to the design file.
     */
    public DesignFieldsCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path to the design file.
     */
    public DesignFieldsCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the design.
     */
    public DesignFieldsCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the design.
     */
    public DesignFieldsCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the full-sized image.
     */
    public DesignFieldsCgBuilder image() {
        return $_field("image");
    }

    /**
     * URL of the full-sized image.
     */
    public DesignFieldsCgBuilder image(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("image", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The URL of the design resized to fit within the bounds of 432x230. This will be `null` if the image has not been generated
     */
    public DesignFieldsCgBuilder imageV432x230() {
        return $_field("imageV432x230");
    }

    /**
     * The URL of the design resized to fit within the bounds of 432x230. This will be `null` if the image has not been generated
     */
    public DesignFieldsCgBuilder imageV432x230(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imageV432x230", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue the design belongs to.
     */
    public DesignFieldsCgBuilder issue(Consumer<IssueCgBuilder> selection) {
        return $_field("issue", new IssueCgBuilder(), selection);
    }

    /**
     * Issue the design belongs to.
     */
    public DesignFieldsCgBuilder issue(IssueCgBuilder selection) {
        return $_field("issue", selection);
    }

    /**
     * Issue the design belongs to.
     */
    public DesignFieldsCgBuilder issue(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue the design belongs to.
     */
    public DesignFieldsCgBuilder issue(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of user-created notes for the design.
     */
    public DesignFieldsCgBuilder notesCount() {
        return $_field("notesCount");
    }

    /**
     * Total count of user-created notes for the design.
     */
    public DesignFieldsCgBuilder notesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("notesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the design belongs to.
     */
    public DesignFieldsCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the design belongs to.
     */
    public DesignFieldsCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the design belongs to.
     */
    public DesignFieldsCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the design belongs to.
     */
    public DesignFieldsCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public DesignFieldsCgBuilder $_onDesign(Consumer<DesignCgBuilder> selection) {
        return $_on(new DesignCgBuilder(), selection);
    }

    public DesignFieldsCgBuilder $_onDesign(DesignCgBuilder selection) {
        return $_on(selection);
    }

    public DesignFieldsCgBuilder $_onDesignAtVersion(Consumer<DesignAtVersionCgBuilder> selection) {
        return $_on(new DesignAtVersionCgBuilder(), selection);
    }

    public DesignFieldsCgBuilder $_onDesignAtVersion(DesignAtVersionCgBuilder selection) {
        return $_on(selection);
    }
}
