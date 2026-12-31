package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Enabled namespace for DevopsAdoption
 */
public class DevopsAdoptionEnabledNamespaceCgBuilder extends CgTypeBuilder<DevopsAdoptionEnabledNamespaceCgBuilder> {

    public DevopsAdoptionEnabledNamespaceCgBuilder() {
        super("DevopsAdoptionEnabledNamespace");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * Namespace where data should be displayed.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder displayNamespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("displayNamespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace where data should be displayed.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder displayNamespace(NamespaceCgBuilder selection) {
        return $_field("displayNamespace", selection);
    }

    /**
     * Namespace where data should be displayed.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder displayNamespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("displayNamespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace where data should be displayed.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder displayNamespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("displayNamespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the enabled namespace.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the enabled namespace.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metrics snapshot for previous month for the enabled namespace.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder latestSnapshot(Consumer<DevopsAdoptionSnapshotCgBuilder> selection) {
        return $_field("latestSnapshot", new DevopsAdoptionSnapshotCgBuilder(), selection);
    }

    /**
     * Metrics snapshot for previous month for the enabled namespace.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder latestSnapshot(DevopsAdoptionSnapshotCgBuilder selection) {
        return $_field("latestSnapshot", selection);
    }

    /**
     * Metrics snapshot for previous month for the enabled namespace.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder latestSnapshot(Consumer<DevopsAdoptionSnapshotCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestSnapshot", new DevopsAdoptionSnapshotCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metrics snapshot for previous month for the enabled namespace.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder latestSnapshot(DevopsAdoptionSnapshotCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestSnapshot", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace which should be calculated.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace which should be calculated.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace which should be calculated.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace which should be calculated.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Data snapshots of the namespace.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder snapshots(Consumer<DevopsAdoptionSnapshotConnectionCgBuilder> selection) {
        return $_field("snapshots", new DevopsAdoptionSnapshotConnectionCgBuilder(), selection);
    }

    /**
     * Data snapshots of the namespace.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder snapshots(DevopsAdoptionSnapshotConnectionCgBuilder selection) {
        return $_field("snapshots", selection);
    }

    /**
     * Data snapshots of the namespace.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder snapshots(Consumer<DevopsAdoptionSnapshotConnectionCgBuilder> selection, Consumer<SnapshotsArgs> options) {
        return $_field("snapshots", new DevopsAdoptionSnapshotConnectionCgBuilder(), selection, new SnapshotsArgs(), options);
    }

    /**
     * Data snapshots of the namespace.
     */
    public DevopsAdoptionEnabledNamespaceCgBuilder snapshots(DevopsAdoptionSnapshotConnectionCgBuilder selection, Consumer<SnapshotsArgs> options) {
        return $_field("snapshots", selection, new SnapshotsArgs(), options);
    }

    /**
     * Arguments of <code>snapshots</code>. The required ones are always parameters of the method.
     */
    public static class SnapshotsArgs extends CgFieldBuilder<SnapshotsArgs> {

        public SnapshotsArgs $_addAllArgs() {
            $_arg("endTimeBefore");
            $_arg("endTimeAfter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter to snapshots with month end before the provided date.
         */
        public SnapshotsArgs endTimeBefore() {
            return $_arg("endTimeBefore");
        }

        /**
         * Filter to snapshots with month end before the provided date.
         */
        public SnapshotsArgs endTimeBefore(Consumer<CgArgBuilder> options) {
            return $_arg("endTimeBefore", options);
        }

        /**
         * Filter to snapshots with month end after the provided date.
         */
        public SnapshotsArgs endTimeAfter() {
            return $_arg("endTimeAfter");
        }

        /**
         * Filter to snapshots with month end after the provided date.
         */
        public SnapshotsArgs endTimeAfter(Consumer<CgArgBuilder> options) {
            return $_arg("endTimeAfter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SnapshotsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SnapshotsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SnapshotsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SnapshotsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SnapshotsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SnapshotsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SnapshotsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SnapshotsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
