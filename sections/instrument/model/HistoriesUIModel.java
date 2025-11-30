package com.moneyfarm.sections.instrument.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HistoriesUIModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel;", "", "Failure", "Loading", "Histories", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Failure;", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Histories;", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Loading;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface HistoriesUIModel {

    /* compiled from: HistoriesUIModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Failure;", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel;", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)V", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Failure implements HistoriesUIModel {
        public static final int $stable = 8;
        private final MfErrorEntity error;

        public static /* synthetic */ Failure copy$default(Failure failure, MfErrorEntity mfErrorEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                mfErrorEntity = failure.error;
            }
            return failure.copy(mfErrorEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final MfErrorEntity getError() {
            return this.error;
        }

        public final Failure copy(MfErrorEntity error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failure(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && Intrinsics.areEqual(this.error, ((Failure) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failure(error=" + this.error + ")";
        }

        public Failure(MfErrorEntity error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final MfErrorEntity getError() {
            return this.error;
        }
    }

    /* compiled from: HistoriesUIModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Loading;", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Loading implements HistoriesUIModel {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -220995998;
        }

        public String toString() {
            return "Loading";
        }

        private Loading() {
        }
    }

    /* compiled from: HistoriesUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Histories;", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel;", "priceUnit", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Histories$PriceUnit;", "series", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "<init>", "(Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Histories$PriceUnit;Ljava/util/List;)V", "getPriceUnit", "()Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Histories$PriceUnit;", "getSeries", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "PriceUnit", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Histories implements HistoriesUIModel {
        public static final int $stable = 8;
        private final PriceUnit priceUnit;
        private final List<HistoryMarketPriceEntity> series;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Histories copy$default(Histories histories, PriceUnit priceUnit, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                priceUnit = histories.priceUnit;
            }
            if ((i & 2) != 0) {
                list = histories.series;
            }
            return histories.copy(priceUnit, list);
        }

        /* renamed from: component1, reason: from getter */
        public final PriceUnit getPriceUnit() {
            return this.priceUnit;
        }

        public final List<HistoryMarketPriceEntity> component2() {
            return this.series;
        }

        public final Histories copy(PriceUnit priceUnit, List<HistoryMarketPriceEntity> series) {
            Intrinsics.checkNotNullParameter(priceUnit, "priceUnit");
            Intrinsics.checkNotNullParameter(series, "series");
            return new Histories(priceUnit, series);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Histories)) {
                return false;
            }
            Histories histories = (Histories) other;
            return Intrinsics.areEqual(this.priceUnit, histories.priceUnit) && Intrinsics.areEqual(this.series, histories.series);
        }

        public int hashCode() {
            return (this.priceUnit.hashCode() * 31) + this.series.hashCode();
        }

        public String toString() {
            return "Histories(priceUnit=" + this.priceUnit + ", series=" + this.series + ")";
        }

        public Histories(PriceUnit priceUnit, List<HistoryMarketPriceEntity> series) {
            Intrinsics.checkNotNullParameter(priceUnit, "priceUnit");
            Intrinsics.checkNotNullParameter(series, "series");
            this.priceUnit = priceUnit;
            this.series = series;
        }

        public final PriceUnit getPriceUnit() {
            return this.priceUnit;
        }

        public final List<HistoryMarketPriceEntity> getSeries() {
            return this.series;
        }

        /* compiled from: HistoriesUIModel.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Histories$PriceUnit;", "", "Percentage", "CurrencyValue", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Histories$PriceUnit$CurrencyValue;", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Histories$PriceUnit$Percentage;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface PriceUnit {

            /* compiled from: HistoriesUIModel.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Histories$PriceUnit$Percentage;", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Histories$PriceUnit;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Percentage implements PriceUnit {
                public static final int $stable = 0;
                public static final Percentage INSTANCE = new Percentage();

                private Percentage() {
                }
            }

            /* compiled from: HistoriesUIModel.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Histories$PriceUnit$CurrencyValue;", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel$Histories$PriceUnit;", "currency", "", "<init>", "(Ljava/lang/String;)V", "getCurrency", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class CurrencyValue implements PriceUnit {
                public static final int $stable = 0;
                private final String currency;

                public static /* synthetic */ CurrencyValue copy$default(CurrencyValue currencyValue, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = currencyValue.currency;
                    }
                    return currencyValue.copy(str);
                }

                /* renamed from: component1, reason: from getter */
                public final String getCurrency() {
                    return this.currency;
                }

                public final CurrencyValue copy(String currency) {
                    return new CurrencyValue(currency);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof CurrencyValue) && Intrinsics.areEqual(this.currency, ((CurrencyValue) other).currency);
                }

                public int hashCode() {
                    String str = this.currency;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "CurrencyValue(currency=" + this.currency + ")";
                }

                public CurrencyValue(String str) {
                    this.currency = str;
                }

                public final String getCurrency() {
                    return this.currency;
                }
            }
        }
    }
}
