package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.PortfolioApplication;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioApplicationStatusMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioApplicationStatusMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/PortfolioApplication$Status;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$Status;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioApplicationStatusMapper implements Mapper<PortfolioApplication.Status, PortfolioApplicationEntity.Status> {

    /* compiled from: PortfolioApplicationStatusMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PortfolioApplication.Status.values().length];
            try {
                iArr[PortfolioApplication.Status.Draft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioApplication.Status.Confirmed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioApplication.Status.Converted.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PortfolioApplication.Status.Cancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PortfolioApplicationEntity.Status.values().length];
            try {
                iArr2[PortfolioApplicationEntity.Status.Undefined.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PortfolioApplicationEntity.Status.Draft.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PortfolioApplicationEntity.Status.Confirmed.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PortfolioApplicationEntity.Status.Converted.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PortfolioApplicationEntity.Status.Cancelled.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioApplicationEntity.Status mapFrom(PortfolioApplication.Status from) {
        int i = from == null ? -1 : WhenMappings.$EnumSwitchMapping$0[from.ordinal()];
        if (i == -1) {
            return PortfolioApplicationEntity.Status.Undefined;
        }
        if (i == 1) {
            return PortfolioApplicationEntity.Status.Draft;
        }
        if (i == 2) {
            return PortfolioApplicationEntity.Status.Confirmed;
        }
        if (i == 3) {
            return PortfolioApplicationEntity.Status.Converted;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return PortfolioApplicationEntity.Status.Cancelled;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioApplication.Status mapTo(PortfolioApplicationEntity.Status to) {
        Intrinsics.checkNotNullParameter(to, "to");
        int i = WhenMappings.$EnumSwitchMapping$1[to.ordinal()];
        if (i == 1) {
            return null;
        }
        if (i == 2) {
            return PortfolioApplication.Status.Draft;
        }
        if (i == 3) {
            return PortfolioApplication.Status.Confirmed;
        }
        if (i == 4) {
            return PortfolioApplication.Status.Converted;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return PortfolioApplication.Status.Cancelled;
    }
}
