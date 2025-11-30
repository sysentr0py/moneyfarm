package com.moneyfarm.data.mappers.pension;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.pension.FindCheckTransferRequest;
import com.moneyfarm.domain.entities.pension.FindCheckTransferRequestEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FindCheckTransferRequestMapper.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0013H\u0002¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/data/mappers/pension/FindCheckTransferRequestMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest;", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity;", "<init>", "()V", "mapFrom", "", "from", "mapTo", TypedValues.TransitionType.S_TO, "mapEmployerContribution", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerContribution;", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$EmployerContribution;", "mapPensionProviderDetails", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$PensionProviderDetails;", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$PensionProviderDetails;", "mapEmployerDetails", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerDetails;", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity$EmployerDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FindCheckTransferRequestMapper implements Mapper<FindCheckTransferRequest, FindCheckTransferRequestEntity> {

    /* compiled from: FindCheckTransferRequestMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FindCheckTransferRequestEntity.EmployerContribution.values().length];
            try {
                iArr[FindCheckTransferRequestEntity.EmployerContribution.YES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FindCheckTransferRequestEntity.EmployerContribution.NO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapFrom(FindCheckTransferRequest from) {
        Intrinsics.checkNotNullParameter(from, "from");
        throw new NotImplementedError("The FindCheckTransferRequestMapper doesn't support this mapping direction");
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public FindCheckTransferRequest mapTo(FindCheckTransferRequestEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        FindCheckTransferRequest.EmployerContribution mapEmployerContribution = mapEmployerContribution(to.isEmployerContributing());
        boolean isProviderNameManual = to.isProviderNameManual();
        FindCheckTransferRequestEntity.PensionProviderDetails pensionProviderDetails = to.getPensionProviderDetails();
        FindCheckTransferRequest.PensionProviderDetails mapPensionProviderDetails = pensionProviderDetails != null ? mapPensionProviderDetails(pensionProviderDetails) : null;
        FindCheckTransferRequestEntity.EmployerDetails employerDetails = to.getEmployerDetails();
        return new FindCheckTransferRequest(mapEmployerContribution, isProviderNameManual, mapPensionProviderDetails, employerDetails != null ? mapEmployerDetails(employerDetails) : null);
    }

    private final FindCheckTransferRequest.EmployerContribution mapEmployerContribution(FindCheckTransferRequestEntity.EmployerContribution from) {
        int i = WhenMappings.$EnumSwitchMapping$0[from.ordinal()];
        if (i == 1) {
            return FindCheckTransferRequest.EmployerContribution.YES;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return FindCheckTransferRequest.EmployerContribution.NO;
    }

    private final FindCheckTransferRequest.PensionProviderDetails mapPensionProviderDetails(FindCheckTransferRequestEntity.PensionProviderDetails from) {
        return new FindCheckTransferRequest.PensionProviderDetails(from.getPensionProvider(), from.getPolicyReference(), from.getEstimatedPensionValue());
    }

    private final FindCheckTransferRequest.EmployerDetails mapEmployerDetails(FindCheckTransferRequestEntity.EmployerDetails from) {
        return new FindCheckTransferRequest.EmployerDetails(from.getEmployerName(), from.getEmploymentLocation(), from.getEmploymentIndustry(), from.getEmploymentStartDate(), from.getEmploymentEndDate());
    }
}
