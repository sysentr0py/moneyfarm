package com.moneyfarm.data.mappers.pension;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.pension.FindCheckTransferResponse;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FindCheckTransferMapper.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0015H\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/data/mappers/pension/FindCheckTransferMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse;", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "mapStatus", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$Status;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$Status;", "mapEmployerContribution", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$EmployerContribution;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerContribution;", "mapPensionProviderDetails", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$PensionProviderDetails;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$PensionProviderDetails;", "mapEmployerDetails", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity$EmployerDetails;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FindCheckTransferMapper implements Mapper<FindCheckTransferResponse, FindCheckTransferEntity> {

    /* compiled from: FindCheckTransferMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FindCheckTransferResponse.Status.values().length];
            try {
                iArr[FindCheckTransferResponse.Status.DRAFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FindCheckTransferResponse.Status.CONFIRMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FindCheckTransferResponse.Status.PROCESSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FindCheckTransferResponse.Status.CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FindCheckTransferResponse.EmployerContribution.values().length];
            try {
                iArr2[FindCheckTransferResponse.EmployerContribution.YES.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[FindCheckTransferResponse.EmployerContribution.NO.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public FindCheckTransferEntity mapFrom(FindCheckTransferResponse from) {
        Intrinsics.checkNotNullParameter(from, "from");
        UUID fromString = UUID.fromString(from.getId());
        Intrinsics.checkNotNullExpressionValue(fromString, "fromString(...)");
        FindCheckTransferEntity.Status mapStatus = mapStatus(from.getStatus());
        String cancellationReason = from.getCancellationReason();
        FindCheckTransferEntity.EmployerContribution mapEmployerContribution = mapEmployerContribution(from.isEmployerContributing());
        boolean isProviderNameManual = from.isProviderNameManual();
        FindCheckTransferResponse.PensionProviderDetails pensionProviderDetails = from.getPensionProviderDetails();
        FindCheckTransferEntity.PensionProviderDetails mapPensionProviderDetails = pensionProviderDetails != null ? mapPensionProviderDetails(pensionProviderDetails) : null;
        FindCheckTransferResponse.EmployerDetails employerDetails = from.getEmployerDetails();
        return new FindCheckTransferEntity(fromString, mapStatus, cancellationReason, mapEmployerContribution, isProviderNameManual, mapPensionProviderDetails, employerDetails != null ? mapEmployerDetails(employerDetails) : null);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public FindCheckTransferResponse mapTo(FindCheckTransferEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("The FindCheckTransferMapper doesn't support this mapping direction");
    }

    private final FindCheckTransferEntity.Status mapStatus(FindCheckTransferResponse.Status from) {
        int i = WhenMappings.$EnumSwitchMapping$0[from.ordinal()];
        if (i == 1) {
            return FindCheckTransferEntity.Status.DRAFT;
        }
        if (i == 2) {
            return FindCheckTransferEntity.Status.CONFIRMED;
        }
        if (i == 3) {
            return FindCheckTransferEntity.Status.PROCESSING;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return FindCheckTransferEntity.Status.CANCELLED;
    }

    private final FindCheckTransferEntity.EmployerContribution mapEmployerContribution(FindCheckTransferResponse.EmployerContribution from) {
        int i = WhenMappings.$EnumSwitchMapping$1[from.ordinal()];
        if (i == 1) {
            return FindCheckTransferEntity.EmployerContribution.YES;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return FindCheckTransferEntity.EmployerContribution.NO;
    }

    private final FindCheckTransferEntity.PensionProviderDetails mapPensionProviderDetails(FindCheckTransferResponse.PensionProviderDetails from) {
        return new FindCheckTransferEntity.PensionProviderDetails(from.getPensionProvider(), from.getPolicyReference(), from.getEstimatedPensionValue());
    }

    private final FindCheckTransferEntity.EmployerDetails mapEmployerDetails(FindCheckTransferResponse.EmployerDetails from) {
        return new FindCheckTransferEntity.EmployerDetails(from.getEmployerName(), from.getEmploymentLocation(), from.getEmploymentIndustry(), from.getEmploymentStartDate(), from.getEmploymentEndDate());
    }
}
