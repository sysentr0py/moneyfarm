package com.moneyfarm.data.mappers.lifeinsurance;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceResponse;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceResponseMapper.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/mappers/lifeinsurance/LifeInsuranceResponseMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "statusMapper", "Lcom/moneyfarm/data/mappers/lifeinsurance/LifeInsuranceResponseStatusMapper;", "policyTypeMapper", "Lcom/moneyfarm/data/mappers/lifeinsurance/LifeInsuranceResponsePolicyTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/lifeinsurance/LifeInsuranceResponseStatusMapper;Lcom/moneyfarm/data/mappers/lifeinsurance/LifeInsuranceResponsePolicyTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class LifeInsuranceResponseMapper implements Mapper<LifeInsuranceResponse, LifeInsuranceEntity> {
    private final LifeInsuranceResponsePolicyTypeMapper policyTypeMapper;
    private final LifeInsuranceResponseStatusMapper statusMapper;

    public LifeInsuranceResponseMapper(LifeInsuranceResponseStatusMapper statusMapper, LifeInsuranceResponsePolicyTypeMapper policyTypeMapper) {
        Intrinsics.checkNotNullParameter(statusMapper, "statusMapper");
        Intrinsics.checkNotNullParameter(policyTypeMapper, "policyTypeMapper");
        this.statusMapper = statusMapper;
        this.policyTypeMapper = policyTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public LifeInsuranceEntity mapFrom(LifeInsuranceResponse from) {
        LifeInsuranceEntity.Proposal proposal;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        LifeInsuranceEntity.Status mapFrom = this.statusMapper.mapFrom(from.getStatus());
        LifeInsuranceResponse.Proposal proposal2 = from.getProposal();
        if (proposal2 != null) {
            String investmentLineDocumentId = proposal2.getInvestmentLineDocumentId();
            LifeInsuranceResponse.Proposal.PolicyType policyType = proposal2.getPolicyType();
            proposal = new LifeInsuranceEntity.Proposal(investmentLineDocumentId, policyType != null ? this.policyTypeMapper.mapFrom(policyType) : null, proposal2.getPortfolioModelId(), proposal2.getContributionOneOffAmount());
        } else {
            proposal = null;
        }
        LifeInsuranceResponse.Application application = from.getApplication();
        LifeInsuranceEntity.Application application2 = application != null ? new LifeInsuranceEntity.Application(application.getSignatureUrl(), application.getExpirationDate()) : null;
        LifeInsuranceResponse.Payment payment = from.getPayment();
        return new LifeInsuranceEntity(id, mapFrom, proposal, application2, payment != null ? new LifeInsuranceEntity.Payment(payment.getBankAccountId(), payment.getAmount(), payment.getReference()) : null);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public LifeInsuranceResponse mapTo(LifeInsuranceEntity to) {
        LifeInsuranceResponse.Proposal proposal;
        Intrinsics.checkNotNullParameter(to, "to");
        String id = to.getId();
        LifeInsuranceResponse.Status mapTo = this.statusMapper.mapTo(to.getStatus());
        LifeInsuranceEntity.Proposal proposal2 = to.getProposal();
        if (proposal2 != null) {
            String investmentLineDocumentId = proposal2.getInvestmentLineDocumentId();
            LifeInsuranceEntity.Proposal.PolicyType policyType = proposal2.getPolicyType();
            proposal = new LifeInsuranceResponse.Proposal(investmentLineDocumentId, policyType != null ? this.policyTypeMapper.mapTo(policyType) : null, proposal2.getPortfolioModelId(), proposal2.getContributionOneOffAmount());
        } else {
            proposal = null;
        }
        LifeInsuranceEntity.Application application = to.getApplication();
        LifeInsuranceResponse.Application application2 = application != null ? new LifeInsuranceResponse.Application(application.getSignatureUrl(), application.getExpirationDate()) : null;
        LifeInsuranceEntity.Payment payment = to.getPayment();
        return new LifeInsuranceResponse(id, mapTo, proposal, application2, payment != null ? new LifeInsuranceResponse.Payment(payment.getBankAccountId(), payment.getAmount(), payment.getReference()) : null);
    }
}
