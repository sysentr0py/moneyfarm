package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.caverock.androidsvg.SVGParser;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.publicApi.PortfolioPerformances;
import com.moneyfarm.domain.entities.portfolio.PerformanceTypeEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioPerformanceEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PortfolioPerformanceMapper.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\bH\u0002¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioPerformanceMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/PortfolioPerformances$Entry;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity;", "<init>", "()V", "asInt", "", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioPerformanceMapper implements Mapper<PortfolioPerformances.Entry, PortfolioPerformanceEntity> {

    /* compiled from: PortfolioPerformanceMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PerformanceType.values().length];
            try {
                iArr[PerformanceType.TimeWeighted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PerformanceType.MoneyWeighted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PerformanceTypeEntity.values().length];
            try {
                iArr2[PerformanceTypeEntity.TimeWeighted.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PerformanceTypeEntity.MoneyWeighted.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private final Integer asInt(String str) {
        String substring = str.substring(0, StringsKt.getLastIndex(str));
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return StringsKt.toIntOrNull(substring);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioPerformanceEntity mapFrom(PortfolioPerformances.Entry from) {
        PortfolioPerformanceEntity.Period period;
        PerformanceTypeEntity performanceTypeEntity;
        Intrinsics.checkNotNullParameter(from, "from");
        String lowerCase = from.getPeriod().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, SVGParser.XML_STYLESHEET_ATTR_MEDIA_ALL)) {
            period = PortfolioPerformanceEntity.Period.All.INSTANCE;
        } else if (Intrinsics.areEqual(lowerCase, "ytd")) {
            period = PortfolioPerformanceEntity.Period.YTD.INSTANCE;
        } else {
            if (StringsKt.endsWith$default(lowerCase, "d", false, 2, (Object) null)) {
                Integer asInt = asInt(lowerCase);
                period = asInt != null ? new PortfolioPerformanceEntity.Period.Days(asInt.intValue()) : null;
            } else if (StringsKt.endsWith$default(lowerCase, "w", false, 2, (Object) null)) {
                Integer asInt2 = asInt(lowerCase);
                period = asInt2 != null ? new PortfolioPerformanceEntity.Period.Weeks(asInt2.intValue()) : null;
            } else if (StringsKt.endsWith$default(lowerCase, "m", false, 2, (Object) null)) {
                Integer asInt3 = asInt(lowerCase);
                period = asInt3 != null ? new PortfolioPerformanceEntity.Period.Months(asInt3.intValue()) : null;
            } else if (StringsKt.endsWith$default(lowerCase, "y", false, 2, (Object) null)) {
                Integer asInt4 = asInt(lowerCase);
                period = asInt4 != null ? new PortfolioPerformanceEntity.Period.Years(asInt4.intValue()) : null;
            } else {
                period = null;
            }
        }
        if (period == null) {
            period = PortfolioPerformanceEntity.Period.All.INSTANCE;
        }
        PortfolioPerformanceEntity.Period period2 = period;
        int i = WhenMappings.$EnumSwitchMapping$0[from.getPerformanceType().ordinal()];
        if (i == 1) {
            performanceTypeEntity = PerformanceTypeEntity.TimeWeighted;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            performanceTypeEntity = PerformanceTypeEntity.MoneyWeighted;
        }
        return new PortfolioPerformanceEntity(period2, performanceTypeEntity, from.getStartDate(), from.getEndDate(), from.getValue());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioPerformances.Entry mapTo(PortfolioPerformanceEntity to) {
        PerformanceType performanceType;
        Intrinsics.checkNotNullParameter(to, "to");
        String key = to.getPeriod().getKey();
        int i = WhenMappings.$EnumSwitchMapping$1[to.getPerformanceType().ordinal()];
        if (i == 1) {
            performanceType = PerformanceType.TimeWeighted;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            performanceType = PerformanceType.MoneyWeighted;
        }
        return new PortfolioPerformances.Entry(key, performanceType, to.getStartDate(), to.getEndDate(), to.getValue());
    }
}
