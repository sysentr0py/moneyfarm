package com.moneyfarm.data.mappers.portfolioInstrument;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.instruments.CorporateActionStatus;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionStatusMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionStatusMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionStatus;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Status;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CorporateActionStatusMapper implements Mapper<CorporateActionStatus, CorporateActionEntity.Status> {

    /* compiled from: CorporateActionStatusMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CorporateActionStatus.values().length];
            try {
                iArr[CorporateActionStatus.Upcoming.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CorporateActionStatus.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CorporateActionStatus.Complete.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CorporateActionEntity.Status.values().length];
            try {
                iArr2[CorporateActionEntity.Status.Upcoming.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CorporateActionEntity.Status.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CorporateActionEntity.Status.Complete.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public CorporateActionEntity.Status mapFrom(CorporateActionStatus from) {
        Intrinsics.checkNotNullParameter(from, "from");
        int i = WhenMappings.$EnumSwitchMapping$0[from.ordinal()];
        if (i == 1) {
            return CorporateActionEntity.Status.Upcoming;
        }
        if (i == 2) {
            return CorporateActionEntity.Status.Active;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return CorporateActionEntity.Status.Complete;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public CorporateActionStatus mapTo(CorporateActionEntity.Status to) {
        Intrinsics.checkNotNullParameter(to, "to");
        int i = WhenMappings.$EnumSwitchMapping$1[to.ordinal()];
        if (i == 1) {
            return CorporateActionStatus.Upcoming;
        }
        if (i == 2) {
            return CorporateActionStatus.Active;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return CorporateActionStatus.Complete;
    }
}
