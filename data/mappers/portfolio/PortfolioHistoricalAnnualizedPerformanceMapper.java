package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.caverock.androidsvg.SVGParser;
import com.moneyfarm.data.publicApi.HistoricalAnnualizedPerformance;
import com.moneyfarm.domain.entities.portfolio.HistoricalAnnualizedPerformanceEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PortfolioHistoricalAnnualizedPerformanceMapper.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\bH\u0002¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioHistoricalAnnualizedPerformanceMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/HistoricalAnnualizedPerformance;", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity;", "<init>", "()V", "asInt", "", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioHistoricalAnnualizedPerformanceMapper implements Mapper<HistoricalAnnualizedPerformance, HistoricalAnnualizedPerformanceEntity> {
    private final Integer asInt(String str) {
        String substring = str.substring(0, StringsKt.getLastIndex(str));
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return StringsKt.toIntOrNull(substring);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public HistoricalAnnualizedPerformanceEntity mapFrom(HistoricalAnnualizedPerformance from) {
        HistoricalAnnualizedPerformanceEntity.Period.Years years;
        Intrinsics.checkNotNullParameter(from, "from");
        String from2 = from.getFrom();
        String to = from.getTo();
        String lowerCase = from.getPeriod().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, SVGParser.XML_STYLESHEET_ATTR_MEDIA_ALL)) {
            years = HistoricalAnnualizedPerformanceEntity.Period.All.INSTANCE;
        } else {
            if (StringsKt.endsWith$default(lowerCase, "y", false, 2, (Object) null)) {
                Integer asInt = asInt(lowerCase);
                years = asInt != null ? new HistoricalAnnualizedPerformanceEntity.Period.Years(asInt.intValue()) : null;
            } else {
                years = null;
            }
        }
        if (years == null) {
            years = HistoricalAnnualizedPerformanceEntity.Period.All.INSTANCE;
        }
        return new HistoricalAnnualizedPerformanceEntity(from2, to, years, from.getValue());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public HistoricalAnnualizedPerformance mapTo(HistoricalAnnualizedPerformanceEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("The PortfolioHistoricalAnnualizedPerformanceMapper doesn't support this mapping direction");
    }
}
