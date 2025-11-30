package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.domain.entities.lifeinsurance.PatchLifeInsuranceEntity;
import com.moneyfarm.domain.entities.lifeinsurance.UpdateLifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: LifeInsuranceRepository.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ*\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u0003H¦@¢\u0006\u0002\u0010\u0012J\"\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u00032\u0006\u0010\u0014\u001a\u00020\u0015H¦@¢\u0006\u0002\u0010\u0016J\"\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\"\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\"\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001a0\u00032\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", "", "createLifeInsurance", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "portfolioApplicationId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLifeInsurance", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "patchLifeInsurance", "requestEntity", "Lcom/moneyfarm/domain/entities/lifeinsurance/PatchLifeInsuranceEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/lifeinsurance/PatchLifeInsuranceEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postFillLifeInsurance", "getLifeInsuranceLegalRequirements", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLegalRequirementsEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateLifeInsuranceLegalRequirements", "update", "Lcom/moneyfarm/domain/entities/lifeinsurance/UpdateLifeInsuranceLegalRequirementsEntity;", "(Lcom/moneyfarm/domain/entities/lifeinsurance/UpdateLifeInsuranceLegalRequirementsEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postAcceptLifeInsuranceProposal", "postSignLifeInsuranceApplication", "signBrokerageMandate", "Lcom/moneyfarm/domain/entities/Success;", "otp", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface LifeInsuranceRepository {
    Object createLifeInsurance(String str, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation);

    Object getLifeInsurance(String str, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation);

    Object getLifeInsuranceLegalRequirements(Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceLegalRequirementsEntity>> continuation);

    Object patchLifeInsurance(String str, PatchLifeInsuranceEntity patchLifeInsuranceEntity, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation);

    Object postAcceptLifeInsuranceProposal(String str, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation);

    Object postFillLifeInsurance(String str, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation);

    Object postSignLifeInsuranceApplication(String str, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation);

    Object signBrokerageMandate(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    Object updateLifeInsuranceLegalRequirements(UpdateLifeInsuranceLegalRequirementsEntity updateLifeInsuranceLegalRequirementsEntity, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceLegalRequirementsEntity>> continuation);
}
