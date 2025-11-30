package com.moneyfarm.data.mappers.portfolioInstrument;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.instruments.CorporateActionDecisionStatus;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionDecisionStatusMapper.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionDecisionStatusMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionDecisionStatus;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$DecisionStatus;", "<init>", "()V", "mapFrom", "from", "mapTo", "", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CorporateActionDecisionStatusMapper implements Mapper<CorporateActionDecisionStatus, CorporateActionEntity.DecisionStatus> {

    /* compiled from: CorporateActionDecisionStatusMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CorporateActionDecisionStatus.values().length];
            try {
                iArr[CorporateActionDecisionStatus.Approved.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CorporateActionDecisionStatus.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CorporateActionDecisionStatus.Completed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CorporateActionDecisionStatus.Confirmed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CorporateActionDecisionStatus.Preliminary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CorporateActionDecisionStatus.Withdrawn.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public CorporateActionEntity.DecisionStatus mapFrom(CorporateActionDecisionStatus from) {
        Intrinsics.checkNotNullParameter(from, "from");
        switch (WhenMappings.$EnumSwitchMapping$0[from.ordinal()]) {
            case 1:
                return CorporateActionEntity.DecisionStatus.Approved;
            case 2:
                return CorporateActionEntity.DecisionStatus.Cancelled;
            case 3:
                return CorporateActionEntity.DecisionStatus.Completed;
            case 4:
                return CorporateActionEntity.DecisionStatus.Confirmed;
            case 5:
                return CorporateActionEntity.DecisionStatus.Preliminary;
            case 6:
                return CorporateActionEntity.DecisionStatus.Withdrawn;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapTo(CorporateActionEntity.DecisionStatus to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }
}
