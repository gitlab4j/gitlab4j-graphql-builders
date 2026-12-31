package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the contents of a Helm Chart.yml file
 */
public class PackageHelmMetadataTypeCgBuilder extends CgTypeBuilder<PackageHelmMetadataTypeCgBuilder> {

    public PackageHelmMetadataTypeCgBuilder() {
        super("PackageHelmMetadataType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageHelmMetadataTypeCgBuilder $_addAllFields() {
        $_field("annotations");
        $_field("apiVersion");
        $_field("appVersion");
        $_field("condition");
        $_field("deprecated");
        $_field("description");
        $_field("home");
        $_field("icon");
        $_field("keywords");
        $_field("kubeVersion");
        $_field("name");
        $_field("sources");
        $_field("tags");
        $_field("type");
        $_field("version");
        return this;
    }

    /**
     * Annotations for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder annotations() {
        return $_field("annotations");
    }

    /**
     * Annotations for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder annotations(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("annotations", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * API version of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder apiVersion() {
        return $_field("apiVersion");
    }

    /**
     * API version of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder apiVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("apiVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * App version of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder appVersion() {
        return $_field("appVersion");
    }

    /**
     * App version of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder appVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("appVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Condition for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder condition() {
        return $_field("condition");
    }

    /**
     * Condition for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder condition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("condition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependencies of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder dependencies(Consumer<PackageHelmDependencyTypeCgBuilder> selection) {
        return $_field("dependencies", new PackageHelmDependencyTypeCgBuilder(), selection);
    }

    /**
     * Dependencies of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder dependencies(PackageHelmDependencyTypeCgBuilder selection) {
        return $_field("dependencies", selection);
    }

    /**
     * Dependencies of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder dependencies(Consumer<PackageHelmDependencyTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencies", new PackageHelmDependencyTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependencies of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder dependencies(PackageHelmDependencyTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencies", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the chart is deprecated.
     */
    public PackageHelmMetadataTypeCgBuilder deprecated() {
        return $_field("deprecated");
    }

    /**
     * Indicates if the chart is deprecated.
     */
    public PackageHelmMetadataTypeCgBuilder deprecated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deprecated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the home page.
     */
    public PackageHelmMetadataTypeCgBuilder home() {
        return $_field("home");
    }

    /**
     * URL of the home page.
     */
    public PackageHelmMetadataTypeCgBuilder home(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("home", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to an SVG or PNG image for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder icon() {
        return $_field("icon");
    }

    /**
     * URL to an SVG or PNG image for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder icon(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("icon", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Keywords for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder keywords() {
        return $_field("keywords");
    }

    /**
     * Keywords for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder keywords(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("keywords", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Kubernetes versions for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder kubeVersion() {
        return $_field("kubeVersion");
    }

    /**
     * Kubernetes versions for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder kubeVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("kubeVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maintainers of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder maintainers(Consumer<PackageHelmMaintainerTypeCgBuilder> selection) {
        return $_field("maintainers", new PackageHelmMaintainerTypeCgBuilder(), selection);
    }

    /**
     * Maintainers of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder maintainers(PackageHelmMaintainerTypeCgBuilder selection) {
        return $_field("maintainers", selection);
    }

    /**
     * Maintainers of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder maintainers(Consumer<PackageHelmMaintainerTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maintainers", new PackageHelmMaintainerTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maintainers of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder maintainers(PackageHelmMaintainerTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maintainers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URLs of the source code for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder sources() {
        return $_field("sources");
    }

    /**
     * URLs of the source code for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder sources(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sources", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder tags() {
        return $_field("tags");
    }

    /**
     * Tags for the chart.
     */
    public PackageHelmMetadataTypeCgBuilder tags(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tags", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the chart.
     */
    public PackageHelmMetadataTypeCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
