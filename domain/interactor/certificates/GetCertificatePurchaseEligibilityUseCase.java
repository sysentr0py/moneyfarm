package com.moneyfarm.domain.interactor.certificates;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.PersonalDetailsStatusEntity;
import com.moneyfarm.domain.repository.UserRepository;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetCertificatePurchaseEligibilityUseCase.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0086B¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/interactor/certificates/GetCertificatePurchaseEligibilityUseCase;", "", "userRepository", "Lcom/moneyfarm/domain/repository/UserRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/UserRepository;)V", "invoke", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/interactor/certificates/GetCertificatePurchaseEligibilityUseCase$Eligibility;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Eligibility", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GetCertificatePurchaseEligibilityUseCase {
    private final UserRepository userRepository;

    public GetCertificatePurchaseEligibilityUseCase(UserRepository userRepository) {
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.userRepository = userRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Continuation<? super Either<? extends MfErrorEntity, ? extends Eligibility>> continuation) {
        GetCertificatePurchaseEligibilityUseCase$invoke$1 getCertificatePurchaseEligibilityUseCase$invoke$1;
        int i;
        Either either;
        Eligibility.NotEligible notEligible;
        if (continuation instanceof GetCertificatePurchaseEligibilityUseCase$invoke$1) {
            getCertificatePurchaseEligibilityUseCase$invoke$1 = (GetCertificatePurchaseEligibilityUseCase$invoke$1) continuation;
            if ((getCertificatePurchaseEligibilityUseCase$invoke$1.label & Integer.MIN_VALUE) != 0) {
                getCertificatePurchaseEligibilityUseCase$invoke$1.label -= Integer.MIN_VALUE;
                Object obj = getCertificatePurchaseEligibilityUseCase$invoke$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = getCertificatePurchaseEligibilityUseCase$invoke$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserRepository userRepository = this.userRepository;
                    getCertificatePurchaseEligibilityUseCase$invoke$1.label = 1;
                    obj = userRepository.getPersonalDetailsUpdateStatus(getCertificatePurchaseEligibilityUseCase$invoke$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    PersonalDetailsStatusEntity personalDetailsStatusEntity = (PersonalDetailsStatusEntity) ((Either.Right) either).getValue();
                    if (Intrinsics.areEqual(personalDetailsStatusEntity, PersonalDetailsStatusEntity.NotRequired.INSTANCE)) {
                        notEligible = Eligibility.Eligible.INSTANCE;
                    } else {
                        if (!(personalDetailsStatusEntity instanceof PersonalDetailsStatusEntity.RequiredFlow)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        notEligible = Eligibility.NotEligible.INSTANCE;
                    }
                    return new Either.Right(notEligible);
                }
                if (either instanceof Either.Left) {
                    return either;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        getCertificatePurchaseEligibilityUseCase$invoke$1 = new GetCertificatePurchaseEligibilityUseCase$invoke$1(this, continuation);
        Object obj2 = getCertificatePurchaseEligibilityUseCase$invoke$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = getCertificatePurchaseEligibilityUseCase$invoke$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }

    /* compiled from: GetCertificatePurchaseEligibilityUseCase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/interactor/certificates/GetCertificatePurchaseEligibilityUseCase$Eligibility;", "", "Eligible", "NotEligible", "Lcom/moneyfarm/domain/interactor/certificates/GetCertificatePurchaseEligibilityUseCase$Eligibility$Eligible;", "Lcom/moneyfarm/domain/interactor/certificates/GetCertificatePurchaseEligibilityUseCase$Eligibility$NotEligible;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface Eligibility {

        /* compiled from: GetCertificatePurchaseEligibilityUseCase.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/domain/interactor/certificates/GetCertificatePurchaseEligibilityUseCase$Eligibility$Eligible;", "Lcom/moneyfarm/domain/interactor/certificates/GetCertificatePurchaseEligibilityUseCase$Eligibility;", "<init>", "()V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Eligible implements Eligibility {
            public static final Eligible INSTANCE = new Eligible();

            private Eligible() {
            }
        }

        /* compiled from: GetCertificatePurchaseEligibilityUseCase.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/domain/interactor/certificates/GetCertificatePurchaseEligibilityUseCase$Eligibility$NotEligible;", "Lcom/moneyfarm/domain/interactor/certificates/GetCertificatePurchaseEligibilityUseCase$Eligibility;", "<init>", "()V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class NotEligible implements Eligibility {
            public static final NotEligible INSTANCE = new NotEligible();

            private NotEligible() {
            }
        }
    }
}
