package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a section of a summary of a security report
 */
public class SecurityReportSummarySectionCgBuilder extends CgTypeBuilder<SecurityReportSummarySectionCgBuilder> {

    public SecurityReportSummarySectionCgBuilder() {
        super("SecurityReportSummarySection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityReportSummarySectionCgBuilder $_addAllFields() {
        $_field("scannedResourcesCount");
        $_field("scannedResourcesCsvPath");
        $_field("vulnerabilitiesCount");
        return this;
    }

    /**
     * List of the first 20 scanned resources.
     */
    public SecurityReportSummarySectionCgBuilder scannedResources(Consumer<ScannedResourceConnectionCgBuilder> selection) {
        return $_field("scannedResources", new ScannedResourceConnectionCgBuilder(), selection);
    }

    /**
     * List of the first 20 scanned resources.
     */
    public SecurityReportSummarySectionCgBuilder scannedResources(ScannedResourceConnectionCgBuilder selection) {
        return $_field("scannedResources", selection);
    }

    /**
     * List of the first 20 scanned resources.
     */
    public SecurityReportSummarySectionCgBuilder scannedResources(Consumer<ScannedResourceConnectionCgBuilder> selection, Consumer<ScannedResourcesArgs> options) {
        return $_field("scannedResources", new ScannedResourceConnectionCgBuilder(), selection, new ScannedResourcesArgs(), options);
    }

    /**
     * List of the first 20 scanned resources.
     */
    public SecurityReportSummarySectionCgBuilder scannedResources(ScannedResourceConnectionCgBuilder selection, Consumer<ScannedResourcesArgs> options) {
        return $_field("scannedResources", selection, new ScannedResourcesArgs(), options);
    }

    /**
     * Total number of scanned resources.
     */
    public SecurityReportSummarySectionCgBuilder scannedResourcesCount() {
        return $_field("scannedResourcesCount");
    }

    /**
     * Total number of scanned resources.
     */
    public SecurityReportSummarySectionCgBuilder scannedResourcesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scannedResourcesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to download all the scanned resources in CSV format.
     */
    public SecurityReportSummarySectionCgBuilder scannedResourcesCsvPath() {
        return $_field("scannedResourcesCsvPath");
    }

    /**
     * Path to download all the scanned resources in CSV format.
     */
    public SecurityReportSummarySectionCgBuilder scannedResourcesCsvPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scannedResourcesCsvPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of security scans ran for the type.
     */
    public SecurityReportSummarySectionCgBuilder scans(Consumer<ScanConnectionCgBuilder> selection) {
        return $_field("scans", new ScanConnectionCgBuilder(), selection);
    }

    /**
     * List of security scans ran for the type.
     */
    public SecurityReportSummarySectionCgBuilder scans(ScanConnectionCgBuilder selection) {
        return $_field("scans", selection);
    }

    /**
     * List of security scans ran for the type.
     */
    public SecurityReportSummarySectionCgBuilder scans(Consumer<ScanConnectionCgBuilder> selection, Consumer<ScansArgs> options) {
        return $_field("scans", new ScanConnectionCgBuilder(), selection, new ScansArgs(), options);
    }

    /**
     * List of security scans ran for the type.
     */
    public SecurityReportSummarySectionCgBuilder scans(ScanConnectionCgBuilder selection, Consumer<ScansArgs> options) {
        return $_field("scans", selection, new ScansArgs(), options);
    }

    /**
     * Total number of vulnerabilities.
     */
    public SecurityReportSummarySectionCgBuilder vulnerabilitiesCount() {
        return $_field("vulnerabilitiesCount");
    }

    /**
     * Total number of vulnerabilities.
     */
    public SecurityReportSummarySectionCgBuilder vulnerabilitiesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilitiesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>scannedResources</code>. The required ones are always parameters of the method.
     */
    public static class ScannedResourcesArgs extends CgFieldBuilder<ScannedResourcesArgs> {

        public ScannedResourcesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ScannedResourcesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ScannedResourcesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ScannedResourcesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ScannedResourcesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ScannedResourcesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ScannedResourcesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ScannedResourcesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ScannedResourcesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>scans</code>. The required ones are always parameters of the method.
     */
    public static class ScansArgs extends CgFieldBuilder<ScansArgs> {

        public ScansArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ScansArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ScansArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ScansArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ScansArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ScansArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ScansArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ScansArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ScansArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
