package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XODiscoveryHomeSideEffect.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect;", "", "OpenCollection", "OpenInstrument", "OpenSearch", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect$OpenCollection;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect$OpenInstrument;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect$OpenSearch;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface XODiscoveryHomeSideEffect {

    /* compiled from: XODiscoveryHomeSideEffect.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect$OpenCollection;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect;", "collectionId", "", "collectionTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCollectionId", "()Ljava/lang/String;", "getCollectionTitle", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OpenCollection implements XODiscoveryHomeSideEffect {
        public static final int $stable = 0;
        private final String collectionId;
        private final String collectionTitle;

        public static /* synthetic */ OpenCollection copy$default(OpenCollection openCollection, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openCollection.collectionId;
            }
            if ((i & 2) != 0) {
                str2 = openCollection.collectionTitle;
            }
            return openCollection.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCollectionId() {
            return this.collectionId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCollectionTitle() {
            return this.collectionTitle;
        }

        public final OpenCollection copy(String collectionId, String collectionTitle) {
            Intrinsics.checkNotNullParameter(collectionId, "collectionId");
            Intrinsics.checkNotNullParameter(collectionTitle, "collectionTitle");
            return new OpenCollection(collectionId, collectionTitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenCollection)) {
                return false;
            }
            OpenCollection openCollection = (OpenCollection) other;
            return Intrinsics.areEqual(this.collectionId, openCollection.collectionId) && Intrinsics.areEqual(this.collectionTitle, openCollection.collectionTitle);
        }

        public int hashCode() {
            return (this.collectionId.hashCode() * 31) + this.collectionTitle.hashCode();
        }

        public String toString() {
            return "OpenCollection(collectionId=" + this.collectionId + ", collectionTitle=" + this.collectionTitle + ")";
        }

        public OpenCollection(String collectionId, String collectionTitle) {
            Intrinsics.checkNotNullParameter(collectionId, "collectionId");
            Intrinsics.checkNotNullParameter(collectionTitle, "collectionTitle");
            this.collectionId = collectionId;
            this.collectionTitle = collectionTitle;
        }

        public final String getCollectionId() {
            return this.collectionId;
        }

        public final String getCollectionTitle() {
            return this.collectionTitle;
        }
    }

    /* compiled from: XODiscoveryHomeSideEffect.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect$OpenInstrument;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect;", "instrumentId", "", "<init>", "(Ljava/lang/String;)V", "getInstrumentId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OpenInstrument implements XODiscoveryHomeSideEffect {
        public static final int $stable = 0;
        private final String instrumentId;

        public static /* synthetic */ OpenInstrument copy$default(OpenInstrument openInstrument, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openInstrument.instrumentId;
            }
            return openInstrument.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final OpenInstrument copy(String instrumentId) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            return new OpenInstrument(instrumentId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenInstrument) && Intrinsics.areEqual(this.instrumentId, ((OpenInstrument) other).instrumentId);
        }

        public int hashCode() {
            return this.instrumentId.hashCode();
        }

        public String toString() {
            return "OpenInstrument(instrumentId=" + this.instrumentId + ")";
        }

        public OpenInstrument(String instrumentId) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            this.instrumentId = instrumentId;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }
    }

    /* compiled from: XODiscoveryHomeSideEffect.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect$OpenSearch;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OpenSearch implements XODiscoveryHomeSideEffect {
        public static final int $stable = 0;
        public static final OpenSearch INSTANCE = new OpenSearch();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenSearch)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 619298922;
        }

        public String toString() {
            return "OpenSearch";
        }

        private OpenSearch() {
        }
    }
}
