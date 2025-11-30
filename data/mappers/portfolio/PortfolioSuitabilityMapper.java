package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.Portfolio;
import com.moneyfarm.domain.entities.portfolio.PortfolioSuitabilityTypeEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioSuitabilityMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioSuitabilityMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioSuitabilityMapper implements Mapper<Portfolio.Suitability, PortfolioSuitabilityTypeEntity> {

    /* compiled from: PortfolioSuitabilityMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Portfolio.Suitability.values().length];
            try {
                iArr[Portfolio.Suitability.UnsuitableConservative.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Portfolio.Suitability.SuitableConservative.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Portfolio.Suitability.SuitableLowerRisk.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Portfolio.Suitability.SuitableRecommendedRisk.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Portfolio.Suitability.SuitableHigherRisk.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Portfolio.Suitability.SuitableAggressive.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Portfolio.Suitability.UnsuitableAggressive.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PortfolioSuitabilityTypeEntity.values().length];
            try {
                iArr2[PortfolioSuitabilityTypeEntity.UnsuitableConservative.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PortfolioSuitabilityTypeEntity.SuitableConservative.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PortfolioSuitabilityTypeEntity.SuitableLowerRisk.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[PortfolioSuitabilityTypeEntity.SuitableRecommendedRisk.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[PortfolioSuitabilityTypeEntity.SuitableHigherRisk.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[PortfolioSuitabilityTypeEntity.SuitableAggressive.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[PortfolioSuitabilityTypeEntity.UnsuitableAggressive.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioSuitabilityTypeEntity mapFrom(Portfolio.Suitability from) {
        Intrinsics.checkNotNullParameter(from, "from");
        switch (WhenMappings.$EnumSwitchMapping$0[from.ordinal()]) {
            case 1:
                return PortfolioSuitabilityTypeEntity.UnsuitableConservative;
            case 2:
                return PortfolioSuitabilityTypeEntity.SuitableConservative;
            case 3:
                return PortfolioSuitabilityTypeEntity.SuitableLowerRisk;
            case 4:
                return PortfolioSuitabilityTypeEntity.SuitableRecommendedRisk;
            case 5:
                return PortfolioSuitabilityTypeEntity.SuitableHigherRisk;
            case 6:
                return PortfolioSuitabilityTypeEntity.SuitableAggressive;
            case 7:
                return PortfolioSuitabilityTypeEntity.UnsuitableAggressive;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Portfolio.Suitability mapTo(PortfolioSuitabilityTypeEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        switch (WhenMappings.$EnumSwitchMapping$1[to.ordinal()]) {
            case 1:
                return Portfolio.Suitability.UnsuitableConservative;
            case 2:
                return Portfolio.Suitability.SuitableConservative;
            case 3:
                return Portfolio.Suitability.SuitableLowerRisk;
            case 4:
                return Portfolio.Suitability.SuitableRecommendedRisk;
            case 5:
                return Portfolio.Suitability.SuitableHigherRisk;
            case 6:
                return Portfolio.Suitability.SuitableAggressive;
            case 7:
                return Portfolio.Suitability.UnsuitableAggressive;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
