package com.moneyfarm.data.mappers.fees;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.StaticFeesData;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.publicApi.InvestmentAllocation;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StaticFeesMapper.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0003H\u0016J\f\u0010\u0012\u001a\u00020\u0013*\u00020\u0014H\u0002J\f\u0010\u0012\u001a\u00020\u0015*\u00020\u0016H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/data/mappers/fees/StaticFeesMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/legacy/StaticFeesData;", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "investmentStyleMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "investmentAllocationMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;)V", "getInvestmentStyleMapper", "()Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "getInvestmentAllocationMapper", "()Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "map", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$CalculationType;", "Lcom/moneyfarm/data/legacy/StaticFeesData$CalculationType;", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;", "Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class StaticFeesMapper implements Mapper<StaticFeesData, StaticFeesEntity> {
    private final InvestmentAllocationMapper investmentAllocationMapper;
    private final InvestmentStyleMapper investmentStyleMapper;

    /* compiled from: StaticFeesMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[StaticFeesData.CalculationType.values().length];
            try {
                iArr[StaticFeesData.CalculationType.Percentage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StaticFeesData.CalculationType.Fixed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[StaticFeesData.Frequency.values().length];
            try {
                iArr2[StaticFeesData.Frequency.Monthly.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StaticFeesMapper() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public StaticFeesMapper(InvestmentStyleMapper investmentStyleMapper, InvestmentAllocationMapper investmentAllocationMapper) {
        Intrinsics.checkNotNullParameter(investmentStyleMapper, "investmentStyleMapper");
        Intrinsics.checkNotNullParameter(investmentAllocationMapper, "investmentAllocationMapper");
        this.investmentStyleMapper = investmentStyleMapper;
        this.investmentAllocationMapper = investmentAllocationMapper;
    }

    public /* synthetic */ StaticFeesMapper(InvestmentStyleMapper investmentStyleMapper, InvestmentAllocationMapper investmentAllocationMapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new InvestmentStyleMapper() : investmentStyleMapper, (i & 2) != 0 ? new InvestmentAllocationMapper() : investmentAllocationMapper);
    }

    public final InvestmentAllocationMapper getInvestmentAllocationMapper() {
        return this.investmentAllocationMapper;
    }

    public final InvestmentStyleMapper getInvestmentStyleMapper() {
        return this.investmentStyleMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public StaticFeesEntity mapFrom(StaticFeesData from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StaticFeesData.Vat vat = from.getVat();
        StaticFeesEntity.Vat vat2 = new StaticFeesEntity.Vat(vat.getIncluded(), vat.getVatRate());
        List<StaticFeesData.Fee> fees = from.getFees();
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fees, 10));
        for (StaticFeesData.Fee fee : fees) {
            Set<InvestmentStyle> investmentStyle = fee.getInvestmentStyle();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(investmentStyle, i));
            Iterator<T> it = investmentStyle.iterator();
            while (it.hasNext()) {
                arrayList2.add(this.investmentStyleMapper.mapFrom((InvestmentStyle) it.next()));
            }
            Set set = CollectionsKt.toSet(arrayList2);
            Set<InvestmentAllocation> allocationStrategy = fee.getAllocationStrategy();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(allocationStrategy, i));
            Iterator<T> it2 = allocationStrategy.iterator();
            while (it2.hasNext()) {
                arrayList3.add(this.investmentAllocationMapper.mapFrom((InvestmentAllocation) it2.next()));
            }
            Set set2 = CollectionsKt.toSet(arrayList3);
            List<StaticFeesData.Bracket> brackets = fee.getBrackets();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(brackets, i));
            for (StaticFeesData.Bracket bracket : brackets) {
                arrayList4.add(new StaticFeesEntity.Bracket(bracket.getFromAmount(), bracket.getToAmount(), map(bracket.getTierFeeDetail().getTierFeeCalculationType()), map(bracket.getTierFeeDetail().getFrequency()), bracket.getTierFeeDetail().getRate()));
            }
            arrayList.add(new StaticFeesEntity.Fee(set, set2, arrayList4));
            i = 10;
        }
        ArrayList arrayList5 = arrayList;
        StaticFeesData.Custody.Fee fee2 = from.getCustody().getFee();
        StaticFeesEntity.CalculationType map = map(from.getCustody().getFeeCalculationType());
        StaticFeesEntity.Frequency map2 = map(fee2.getFrequency());
        Double rate = fee2.getRate();
        Double amount = fee2.getAmount();
        StaticFeesData.MinimumFlatAmount minimumFlatAmount = fee2.getMinimumFlatAmount();
        return new StaticFeesEntity(vat2, arrayList5, new StaticFeesEntity.Custody(map, map2, rate, amount, minimumFlatAmount != null ? new StaticFeesEntity.MinimumFlatAmount(map(minimumFlatAmount.getFrequency()), minimumFlatAmount.getAmount()) : null));
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public StaticFeesData mapTo(StaticFeesEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }

    private final StaticFeesEntity.CalculationType map(StaticFeesData.CalculationType calculationType) {
        int i = WhenMappings.$EnumSwitchMapping$0[calculationType.ordinal()];
        if (i == 1) {
            return StaticFeesEntity.CalculationType.Percentage;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return StaticFeesEntity.CalculationType.Fixed;
    }

    private final StaticFeesEntity.Frequency map(StaticFeesData.Frequency frequency) {
        if (WhenMappings.$EnumSwitchMapping$1[frequency.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        return StaticFeesEntity.Frequency.Monthly;
    }
}
