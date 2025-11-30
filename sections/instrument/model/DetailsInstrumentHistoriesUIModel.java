package com.moneyfarm.sections.instrument.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DetailsInstrumentHistoriesUIModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentHistoriesUIModel;", "", "priceUnit", "Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentHistoriesUIModel$PriceUnit;", "series", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "<init>", "(Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentHistoriesUIModel$PriceUnit;Ljava/util/List;)V", "getPriceUnit", "()Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentHistoriesUIModel$PriceUnit;", "getSeries", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "PriceUnit", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class DetailsInstrumentHistoriesUIModel {
    public static final int $stable = 8;
    private final PriceUnit priceUnit;
    private final List<HistoryMarketPriceEntity> series;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetailsInstrumentHistoriesUIModel copy$default(DetailsInstrumentHistoriesUIModel detailsInstrumentHistoriesUIModel, PriceUnit priceUnit, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            priceUnit = detailsInstrumentHistoriesUIModel.priceUnit;
        }
        if ((i & 2) != 0) {
            list = detailsInstrumentHistoriesUIModel.series;
        }
        return detailsInstrumentHistoriesUIModel.copy(priceUnit, list);
    }

    /* renamed from: component1, reason: from getter */
    public final PriceUnit getPriceUnit() {
        return this.priceUnit;
    }

    public final List<HistoryMarketPriceEntity> component2() {
        return this.series;
    }

    public final DetailsInstrumentHistoriesUIModel copy(PriceUnit priceUnit, List<HistoryMarketPriceEntity> series) {
        Intrinsics.checkNotNullParameter(priceUnit, "priceUnit");
        Intrinsics.checkNotNullParameter(series, "series");
        return new DetailsInstrumentHistoriesUIModel(priceUnit, series);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailsInstrumentHistoriesUIModel)) {
            return false;
        }
        DetailsInstrumentHistoriesUIModel detailsInstrumentHistoriesUIModel = (DetailsInstrumentHistoriesUIModel) other;
        return Intrinsics.areEqual(this.priceUnit, detailsInstrumentHistoriesUIModel.priceUnit) && Intrinsics.areEqual(this.series, detailsInstrumentHistoriesUIModel.series);
    }

    public int hashCode() {
        return (this.priceUnit.hashCode() * 31) + this.series.hashCode();
    }

    public String toString() {
        return "DetailsInstrumentHistoriesUIModel(priceUnit=" + this.priceUnit + ", series=" + this.series + ")";
    }

    public DetailsInstrumentHistoriesUIModel(PriceUnit priceUnit, List<HistoryMarketPriceEntity> series) {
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

    /* compiled from: DetailsInstrumentHistoriesUIModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentHistoriesUIModel$PriceUnit;", "", "Percentage", "CurrencyValue", "Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentHistoriesUIModel$PriceUnit$CurrencyValue;", "Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentHistoriesUIModel$PriceUnit$Percentage;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface PriceUnit {

        /* compiled from: DetailsInstrumentHistoriesUIModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentHistoriesUIModel$PriceUnit$Percentage;", "Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentHistoriesUIModel$PriceUnit;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Percentage implements PriceUnit {
            public static final int $stable = 0;
            public static final Percentage INSTANCE = new Percentage();

            private Percentage() {
            }
        }

        /* compiled from: DetailsInstrumentHistoriesUIModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentHistoriesUIModel$PriceUnit$CurrencyValue;", "Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentHistoriesUIModel$PriceUnit;", "currency", "", "<init>", "(Ljava/lang/String;)V", "getCurrency", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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
