package com.moneyfarm.sections.instrument.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.Country;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentComponentUi.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/InstrumentInsight;", "", "Sector", "Geography", "Lcom/moneyfarm/sections/instrument/model/InstrumentInsight$Geography;", "Lcom/moneyfarm/sections/instrument/model/InstrumentInsight$Sector;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface InstrumentInsight {

    /* compiled from: InstrumentComponentUi.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/InstrumentInsight$Sector;", "Lcom/moneyfarm/sections/instrument/model/InstrumentInsight;", "code", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria$Sector;", "percentage", "", "<init>", "(Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria$Sector;D)V", "getCode", "()Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria$Sector;", "getPercentage", "()D", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Sector implements InstrumentInsight {
        public static final int $stable = 0;
        private final InstrumentCollectionEntity.GroupCriteria.Sector code;
        private final double percentage;

        public static /* synthetic */ Sector copy$default(Sector sector, InstrumentCollectionEntity.GroupCriteria.Sector sector2, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                sector2 = sector.code;
            }
            if ((i & 2) != 0) {
                d = sector.percentage;
            }
            return sector.copy(sector2, d);
        }

        /* renamed from: component1, reason: from getter */
        public final InstrumentCollectionEntity.GroupCriteria.Sector getCode() {
            return this.code;
        }

        /* renamed from: component2, reason: from getter */
        public final double getPercentage() {
            return this.percentage;
        }

        public final Sector copy(InstrumentCollectionEntity.GroupCriteria.Sector code, double percentage) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new Sector(code, percentage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sector)) {
                return false;
            }
            Sector sector = (Sector) other;
            return this.code == sector.code && Double.compare(this.percentage, sector.percentage) == 0;
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + Double.hashCode(this.percentage);
        }

        public String toString() {
            return "Sector(code=" + this.code + ", percentage=" + this.percentage + ")";
        }

        public Sector(InstrumentCollectionEntity.GroupCriteria.Sector code, double d) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
            this.percentage = d;
        }

        public final InstrumentCollectionEntity.GroupCriteria.Sector getCode() {
            return this.code;
        }

        public final double getPercentage() {
            return this.percentage;
        }
    }

    /* compiled from: InstrumentComponentUi.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/InstrumentInsight$Geography;", "Lcom/moneyfarm/sections/instrument/model/InstrumentInsight;", MediaCallbackResultReceiver.KEY_COUNTRY, "Lcom/moneyfarm/data/legacy/Country;", "percentage", "", "<init>", "(Lcom/moneyfarm/data/legacy/Country;D)V", "getCountry", "()Lcom/moneyfarm/data/legacy/Country;", "getPercentage", "()D", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Geography implements InstrumentInsight {
        public static final int $stable = 8;
        private final Country country;
        private final double percentage;

        public static /* synthetic */ Geography copy$default(Geography geography, Country country, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                country = geography.country;
            }
            if ((i & 2) != 0) {
                d = geography.percentage;
            }
            return geography.copy(country, d);
        }

        /* renamed from: component1, reason: from getter */
        public final Country getCountry() {
            return this.country;
        }

        /* renamed from: component2, reason: from getter */
        public final double getPercentage() {
            return this.percentage;
        }

        public final Geography copy(Country country, double percentage) {
            Intrinsics.checkNotNullParameter(country, "country");
            return new Geography(country, percentage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Geography)) {
                return false;
            }
            Geography geography = (Geography) other;
            return Intrinsics.areEqual(this.country, geography.country) && Double.compare(this.percentage, geography.percentage) == 0;
        }

        public int hashCode() {
            return (this.country.hashCode() * 31) + Double.hashCode(this.percentage);
        }

        public String toString() {
            return "Geography(country=" + this.country + ", percentage=" + this.percentage + ")";
        }

        public Geography(Country country, double d) {
            Intrinsics.checkNotNullParameter(country, "country");
            this.country = country;
            this.percentage = d;
        }

        public final Country getCountry() {
            return this.country;
        }

        public final double getPercentage() {
            return this.percentage;
        }
    }
}
