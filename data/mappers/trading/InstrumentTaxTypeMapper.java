package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.InstrumentTaxType;
import com.moneyfarm.domain.entities.trading.InstrumentTaxTypeEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTaxTypeMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/InstrumentTaxTypeMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxType;", "Lcom/moneyfarm/domain/entities/trading/InstrumentTaxTypeEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentTaxTypeMapper implements Mapper<InstrumentTaxType, InstrumentTaxTypeEntity> {

    /* compiled from: InstrumentTaxTypeMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstrumentTaxType.values().length];
            try {
                iArr[InstrumentTaxType.WithholdingTaxAccruedInterest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstrumentTaxType.WithholdingTaxIssueDiscount.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InstrumentTaxTypeEntity mapFrom(InstrumentTaxType from) {
        Intrinsics.checkNotNullParameter(from, "from");
        int i = WhenMappings.$EnumSwitchMapping$0[from.ordinal()];
        if (i == 1) {
            return InstrumentTaxTypeEntity.WithholdingTaxAccruedInterest;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return InstrumentTaxTypeEntity.WithholdingTaxIssueDiscount;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InstrumentTaxType mapTo(InstrumentTaxTypeEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedOperationException("Mapping to API model is not currently supported.");
    }
}
