package com.moneyfarm.data.mappers.product;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.ManagementFees;
import com.moneyfarm.domain.entities.product.ManagementFeesEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ManagementFeesMapper.kt */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001J\u001c\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"com/moneyfarm/data/mappers/product/ManagementFeesMapper$bracketsMapper$1", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lkotlin/Pair;", "Lcom/moneyfarm/data/publicApi/ManagementFees$Bracket;", "", "Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity$BracketEntity;", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ManagementFeesMapper$bracketsMapper$1 implements Mapper<Pair<? extends ManagementFees.Bracket, ? extends Number>, ManagementFeesEntity.BracketEntity> {

    /* compiled from: ManagementFeesMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ManagementFees.Bracket.ValueType.values().length];
            try {
                iArr[ManagementFees.Bracket.ValueType.Percentage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ManagementFees.Bracket.ValueType.Fixed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public /* bridge */ /* synthetic */ ManagementFeesEntity.BracketEntity mapFrom(Pair<? extends ManagementFees.Bracket, ? extends Number> pair) {
        return mapFrom2((Pair<ManagementFees.Bracket, ? extends Number>) pair);
    }

    /* renamed from: mapFrom, reason: avoid collision after fix types in other method */
    public ManagementFeesEntity.BracketEntity mapFrom2(Pair<ManagementFees.Bracket, ? extends Number> from) {
        Double d;
        ManagementFeesEntity.BracketTypeEntity bracketTypeEntity;
        Intrinsics.checkNotNullParameter(from, "from");
        ManagementFees.Bracket component1 = from.component1();
        Number component2 = from.component2();
        Number to = component1.getTo();
        Number from2 = component1.getFrom();
        double fee = component1.getFee();
        double doubleValue = (component2.doubleValue() * component1.getFee()) + component1.getFee();
        Double discountedFee = component1.getDiscountedFee();
        Double discountedFee2 = component1.getDiscountedFee();
        if (discountedFee2 != null) {
            double doubleValue2 = discountedFee2.doubleValue();
            d = Double.valueOf(doubleValue2 + (component2.doubleValue() * doubleValue2));
        } else {
            d = null;
        }
        Double d2 = d;
        int i = WhenMappings.$EnumSwitchMapping$0[component1.getType().ordinal()];
        if (i == 1) {
            bracketTypeEntity = ManagementFeesEntity.BracketTypeEntity.Percentage;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            bracketTypeEntity = ManagementFeesEntity.BracketTypeEntity.Fixed;
        }
        return new ManagementFeesEntity.BracketEntity(bracketTypeEntity, fee, doubleValue, discountedFee, d2, from2, to);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Pair<ManagementFees.Bracket, Number> mapTo(ManagementFeesEntity.BracketEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not supported");
    }
}
