package com.moneyfarm.ui.charts.extensions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.ds.composables.models.HistoricalChartPoint;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExpectedPerformanceChartMapper.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"toHistoricalChartPoint", "Lcom/moneyfarm/ds/composables/models/HistoricalChartPoint;", "Ljava/math/BigDecimal;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ExpectedPerformanceChartMapperKt {
    public static final HistoricalChartPoint<BigDecimal> toHistoricalChartPoint(HistoryMarketPriceEntity historyMarketPriceEntity) {
        Intrinsics.checkNotNullParameter(historyMarketPriceEntity, "<this>");
        Long date = historyMarketPriceEntity.getDate();
        if (date == null) {
            return null;
        }
        LocalDate localDate = Instant.ofEpochMilli(date.longValue()).atZone(ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return new HistoricalChartPoint<>(localDate, historyMarketPriceEntity.getPrice());
    }
}
