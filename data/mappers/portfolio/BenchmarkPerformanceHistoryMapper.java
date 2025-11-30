package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.BenchmarkPerformanceHistory;
import com.moneyfarm.domain.entities.portfolio.BenchmarkPerformanceHistoryEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BenchmarkPerformanceHistoryMapper.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\fJ\u000e\u0010\n\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u000b¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/BenchmarkPerformanceHistoryMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/BenchmarkPerformanceHistory;", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "mapTimeFrameSize", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$TimeFrameSize;", "Lcom/moneyfarm/data/publicApi/BenchmarkPerformanceHistory$TimeFrameSize;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BenchmarkPerformanceHistoryMapper implements Mapper<BenchmarkPerformanceHistory, BenchmarkPerformanceHistoryEntity> {

    /* compiled from: BenchmarkPerformanceHistoryMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BenchmarkPerformanceHistory.TimeFrameSize.values().length];
            try {
                iArr[BenchmarkPerformanceHistory.TimeFrameSize.Year.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[BenchmarkPerformanceHistoryEntity.TimeFrameSize.values().length];
            try {
                iArr2[BenchmarkPerformanceHistoryEntity.TimeFrameSize.Year.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public BenchmarkPerformanceHistoryEntity mapFrom(BenchmarkPerformanceHistory from) {
        Intrinsics.checkNotNullParameter(from, "from");
        List<BenchmarkPerformanceHistory.Item> items = from.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (BenchmarkPerformanceHistory.Item item : items) {
            arrayList.add(new BenchmarkPerformanceHistoryEntity.Item(item.getFrom(), item.getTo(), item.getValue()));
        }
        return new BenchmarkPerformanceHistoryEntity(arrayList);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public BenchmarkPerformanceHistory mapTo(BenchmarkPerformanceHistoryEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("The BenchmarkPerformanceHistoryMapper doesn't support this mapping direction");
    }

    public final BenchmarkPerformanceHistoryEntity.TimeFrameSize mapTimeFrameSize(BenchmarkPerformanceHistory.TimeFrameSize from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (WhenMappings.$EnumSwitchMapping$0[from.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        return BenchmarkPerformanceHistoryEntity.TimeFrameSize.Year;
    }

    public final BenchmarkPerformanceHistory.TimeFrameSize mapTimeFrameSize(BenchmarkPerformanceHistoryEntity.TimeFrameSize to) {
        Intrinsics.checkNotNullParameter(to, "to");
        if (WhenMappings.$EnumSwitchMapping$1[to.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        return BenchmarkPerformanceHistory.TimeFrameSize.Year;
    }
}
