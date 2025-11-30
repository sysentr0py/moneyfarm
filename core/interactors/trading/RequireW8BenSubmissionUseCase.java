package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.interactor.UseCase;
import com.moneyfarm.domain.repository.ForeignTaxFormRepository;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RequireW8BenSubmissionUseCase.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/RequireW8BenSubmissionUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "Lcom/moneyfarm/core/interactors/trading/RequestInstrumentTaxDocumentParams;", "", "foreignTaxFormRepository", "Lcom/moneyfarm/domain/repository/ForeignTaxFormRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/ForeignTaxFormRepository;)V", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Lcom/moneyfarm/core/interactors/trading/RequestInstrumentTaxDocumentParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RequireW8BenSubmissionUseCase implements UseCase<RequestInstrumentTaxDocumentParams, Boolean> {
    public static final int $stable = 8;
    private final ForeignTaxFormRepository foreignTaxFormRepository;

    public RequireW8BenSubmissionUseCase(ForeignTaxFormRepository foreignTaxFormRepository) {
        Intrinsics.checkNotNullParameter(foreignTaxFormRepository, "foreignTaxFormRepository");
        this.foreignTaxFormRepository = foreignTaxFormRepository;
    }

    @Override // com.moneyfarm.domain.interactor.UseCase
    public /* bridge */ /* synthetic */ Object execute(RequestInstrumentTaxDocumentParams requestInstrumentTaxDocumentParams, Continuation<? super Either<? extends MfErrorEntity, ? extends Boolean>> continuation) {
        return execute2(requestInstrumentTaxDocumentParams, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: execute, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute2(RequestInstrumentTaxDocumentParams requestInstrumentTaxDocumentParams, Continuation<? super Either<? extends MfErrorEntity, Boolean>> continuation) {
        RequireW8BenSubmissionUseCase$execute$1 requireW8BenSubmissionUseCase$execute$1;
        int i;
        Either either;
        if (continuation instanceof RequireW8BenSubmissionUseCase$execute$1) {
            requireW8BenSubmissionUseCase$execute$1 = (RequireW8BenSubmissionUseCase$execute$1) continuation;
            if ((requireW8BenSubmissionUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                requireW8BenSubmissionUseCase$execute$1.label -= Integer.MIN_VALUE;
                Object obj = requireW8BenSubmissionUseCase$execute$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = requireW8BenSubmissionUseCase$execute$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!FeatureProviders.INSTANCE.isEnabled(new Feature.W8BenForm())) {
                        return new Either.Right(Boxing.boxBoolean(false));
                    }
                    ForeignTaxFormRepository foreignTaxFormRepository = this.foreignTaxFormRepository;
                    String documentId = requestInstrumentTaxDocumentParams.getDocumentId();
                    requireW8BenSubmissionUseCase$execute$1.L$0 = requestInstrumentTaxDocumentParams;
                    requireW8BenSubmissionUseCase$execute$1.label = 1;
                    obj = foreignTaxFormRepository.instrumentIsEligible(documentId, requireW8BenSubmissionUseCase$execute$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    requestInstrumentTaxDocumentParams = (RequestInstrumentTaxDocumentParams) requireW8BenSubmissionUseCase$execute$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    return new Either.Right(Boxing.boxBoolean(((Boolean) ((Either.Right) either).getValue()).booleanValue()));
                }
                if (either instanceof Either.Left) {
                    return requestInstrumentTaxDocumentParams.isFxDocument() ? new Either.Left((MfErrorEntity) ((Either.Left) either).getValue()) : new Either.Right(Boxing.boxBoolean(false));
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        requireW8BenSubmissionUseCase$execute$1 = new RequireW8BenSubmissionUseCase$execute$1(this, continuation);
        Object obj2 = requireW8BenSubmissionUseCase$execute$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = requireW8BenSubmissionUseCase$execute$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }
}
