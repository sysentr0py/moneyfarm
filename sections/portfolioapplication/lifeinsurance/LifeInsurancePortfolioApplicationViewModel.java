package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.user.IdentificationDocumentEntity;
import com.moneyfarm.domain.entities.user.RequiredActionEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationViewModel;
import com.moneyfarm.utils.MfTimeUtil;
import defpackage.read;
import io.sentry.protocol.Request;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: LifeInsurancePortfolioApplicationViewModel.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 22\u00020\u0001:\u0003012B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u001c\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010#0!H\u0082@¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020\u001fJ\u000e\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\"J\u000e\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020*J\u000e\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u0017J\u001c\u0010-\u001a\u00020\u001f2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110/H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u00063"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel;", "Lcom/moneyfarm/MfViewModel;", "arguments", "Landroid/os/Bundle;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "lifeInsuranceRepository", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;)V", "applicationId", "", "getApplicationId", "()Ljava/lang/String;", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIState;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "currentLifeInsuranceEntity", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "getCurrentLifeInsuranceEntity", "()Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "currentUser", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "getCurrentUser", "()Lcom/moneyfarm/domain/entities/user/UserEntity;", "markQuestionnaireFormOpened", "", "verifyIdDocumentStatus", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIError;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reloadLifeInsurance", "goToError", "error", "receiveUpdatedPortfolioApplication", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "receiveUpdatedLifeInsuranceEntity", "entity", "updateUiStateIfSuccess", "update", "Lkotlin/Function1;", "ParentUIError", "ParentUIState", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsurancePortfolioApplicationViewModel extends MfViewModel {
    private final MutableStateFlow<LiveDataResult<ParentUIState>> _uiStateFlow;
    private final String applicationId;
    private final LifeInsuranceRepository lifeInsuranceRepository;
    private final UserDataSource userDataSource;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public LifeInsurancePortfolioApplicationViewModel(Bundle arguments, UserDataSource userDataSource, LifeInsuranceRepository lifeInsuranceRepository) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(lifeInsuranceRepository, "lifeInsuranceRepository");
        this.userDataSource = userDataSource;
        this.lifeInsuranceRepository = lifeInsuranceRepository;
        String string = arguments.getString("applicationId");
        if (string == null) {
            throw new IllegalArgumentException();
        }
        this.applicationId = string;
        this._uiStateFlow = StateFlowKt.MutableStateFlow(null);
        reloadLifeInsurance();
    }

    public final String getApplicationId() {
        return this.applicationId;
    }

    public final StateFlow<LiveDataResult<ParentUIState>> getUiStateFlow() {
        return FlowKt.asStateFlow(this._uiStateFlow);
    }

    public final LifeInsuranceEntity getCurrentLifeInsuranceEntity() {
        ParentUIState parentUIState;
        LiveDataResult<ParentUIState> value = this._uiStateFlow.getValue();
        LiveDataResult.Success success = value instanceof LiveDataResult.Success ? (LiveDataResult.Success) value : null;
        if (success == null || (parentUIState = (ParentUIState) success.getData()) == null) {
            return null;
        }
        return parentUIState.getEntity();
    }

    public final UserEntity getCurrentUser() {
        return this.userDataSource.cachedUser();
    }

    public final void markQuestionnaireFormOpened() {
        updateUiStateIfSuccess(new Function1() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LifeInsurancePortfolioApplicationViewModel.ParentUIState markQuestionnaireFormOpened$lambda$0;
                markQuestionnaireFormOpened$lambda$0 = LifeInsurancePortfolioApplicationViewModel.markQuestionnaireFormOpened$lambda$0((LifeInsurancePortfolioApplicationViewModel.ParentUIState) obj);
                return markQuestionnaireFormOpened$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParentUIState markQuestionnaireFormOpened$lambda$0(ParentUIState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ParentUIState.copy$default(it, null, null, true, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object verifyIdDocumentStatus(Continuation<? super Either<? extends MfErrorEntity, ? extends ParentUIError>> continuation) {
        LifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1 lifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1;
        int i;
        Either either;
        ParentUIError.DocumentInValidation documentInValidation;
        if (continuation instanceof LifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1) {
            lifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1 = (LifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1) continuation;
            if ((lifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1.label & Integer.MIN_VALUE) != 0) {
                lifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1.label -= Integer.MIN_VALUE;
                Object obj = lifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = lifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    List<? extends IdentificationDocumentEntity.Status> listOf = CollectionsKt.listOf((Object[]) new IdentificationDocumentEntity.Status[]{IdentificationDocumentEntity.Status.Validated, IdentificationDocumentEntity.Status.ToValidate});
                    List<? extends IdentificationDocumentEntity.Type> listOf2 = CollectionsKt.listOf((Object[]) new IdentificationDocumentEntity.Type[]{IdentificationDocumentEntity.Type.IdCard, IdentificationDocumentEntity.Type.DrivingLicense, IdentificationDocumentEntity.Type.Passport});
                    IdentificationDocumentEntity.RequestType requestType = IdentificationDocumentEntity.RequestType.DocumentUpdate;
                    lifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1.label = 1;
                    obj = userDataSource.getUserIdentificationDocuments(listOf, listOf2, requestType, lifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1);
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
                    List<IdentificationDocumentEntity> list = (List) ((Either.Right) either).getValue();
                    boolean z = list instanceof Collection;
                    if (!z || !list.isEmpty()) {
                        for (IdentificationDocumentEntity identificationDocumentEntity : list) {
                            if (identificationDocumentEntity.getStatus() == IdentificationDocumentEntity.Status.Validated && Companion.isNotExpired(identificationDocumentEntity)) {
                                documentInValidation = null;
                                break;
                            }
                        }
                    }
                    if (!z || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((IdentificationDocumentEntity) it.next()).getStatus() == IdentificationDocumentEntity.Status.ToValidate) {
                                documentInValidation = new ParentUIError.DocumentInValidation();
                                break;
                            }
                        }
                    }
                    documentInValidation = new ParentUIError.DocumentExpired();
                    return new Either.Right(documentInValidation);
                }
                if (either instanceof Either.Left) {
                    return either;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        lifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1 = new LifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1(this, continuation);
        Object obj2 = lifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = lifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }

    public final void reloadLifeInsurance() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsurancePortfolioApplicationViewModel$reloadLifeInsurance$1(this, null), 3, null);
    }

    public final void goToError(MfErrorEntity error) {
        Intrinsics.checkNotNullParameter(error, "error");
        MutableStateFlow<LiveDataResult<ParentUIState>> mutableStateFlow = this._uiStateFlow;
        do {
        } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), new LiveDataResult.Failure(error)));
    }

    public final void receiveUpdatedPortfolioApplication(final PortfolioApplicationEntity application) {
        Intrinsics.checkNotNullParameter(application, "application");
        updateUiStateIfSuccess(new Function1() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LifeInsurancePortfolioApplicationViewModel.ParentUIState receiveUpdatedPortfolioApplication$lambda$5;
                receiveUpdatedPortfolioApplication$lambda$5 = LifeInsurancePortfolioApplicationViewModel.receiveUpdatedPortfolioApplication$lambda$5(PortfolioApplicationEntity.this, (LifeInsurancePortfolioApplicationViewModel.ParentUIState) obj);
                return receiveUpdatedPortfolioApplication$lambda$5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParentUIState receiveUpdatedPortfolioApplication$lambda$5(PortfolioApplicationEntity portfolioApplicationEntity, ParentUIState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ParentUIState.copy$default(it, portfolioApplicationEntity, null, false, 6, null);
    }

    public final void receiveUpdatedLifeInsuranceEntity(final LifeInsuranceEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        updateUiStateIfSuccess(new Function1() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LifeInsurancePortfolioApplicationViewModel.ParentUIState receiveUpdatedLifeInsuranceEntity$lambda$6;
                receiveUpdatedLifeInsuranceEntity$lambda$6 = LifeInsurancePortfolioApplicationViewModel.receiveUpdatedLifeInsuranceEntity$lambda$6(LifeInsuranceEntity.this, (LifeInsurancePortfolioApplicationViewModel.ParentUIState) obj);
                return receiveUpdatedLifeInsuranceEntity$lambda$6;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParentUIState receiveUpdatedLifeInsuranceEntity$lambda$6(LifeInsuranceEntity lifeInsuranceEntity, ParentUIState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ParentUIState.copy$default(it, null, lifeInsuranceEntity, lifeInsuranceEntity.getStatus().compareTo(LifeInsuranceEntity.Status.ProposalFilled) >= 0, 1, null);
    }

    private final void updateUiStateIfSuccess(Function1<? super ParentUIState, ParentUIState> update) {
        LiveDataResult<ParentUIState> value;
        LiveDataResult.Success success;
        MutableStateFlow<LiveDataResult<ParentUIState>> mutableStateFlow = this._uiStateFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            if (success instanceof LiveDataResult.Success) {
                success = new LiveDataResult.Success(update.invoke(((LiveDataResult.Success) success).getData()));
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    /* compiled from: LifeInsurancePortfolioApplicationViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIError;", "", "<init>", "()V", "AmlError", "DocumentExpired", "DocumentInValidation", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIError$AmlError;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIError$DocumentExpired;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIError$DocumentInValidation;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class ParentUIError extends Throwable {
        public static final int $stable = 8;

        public /* synthetic */ ParentUIError(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ParentUIError() {
        }

        /* compiled from: LifeInsurancePortfolioApplicationViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIError$AmlError;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIError;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class AmlError extends ParentUIError {
            public static final int $stable = 8;

            public AmlError() {
                super(null);
            }
        }

        /* compiled from: LifeInsurancePortfolioApplicationViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIError$DocumentExpired;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIError;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class DocumentExpired extends ParentUIError {
            public static final int $stable = 8;

            public DocumentExpired() {
                super(null);
            }
        }

        /* compiled from: LifeInsurancePortfolioApplicationViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIError$DocumentInValidation;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIError;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class DocumentInValidation extends ParentUIError {
            public static final int $stable = 8;

            public DocumentInValidation() {
                super(null);
            }
        }
    }

    /* compiled from: LifeInsurancePortfolioApplicationViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIState;", "", "portfolioApplication", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "entity", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "questionnaireFormOpened", "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;Z)V", "getPortfolioApplication", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "getEntity", "()Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "getQuestionnaireFormOpened", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ParentUIState {
        public static final int $stable = 8;
        private final LifeInsuranceEntity entity;
        private final PortfolioApplicationEntity portfolioApplication;
        private final boolean questionnaireFormOpened;

        public static /* synthetic */ ParentUIState copy$default(ParentUIState parentUIState, PortfolioApplicationEntity portfolioApplicationEntity, LifeInsuranceEntity lifeInsuranceEntity, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                portfolioApplicationEntity = parentUIState.portfolioApplication;
            }
            if ((i & 2) != 0) {
                lifeInsuranceEntity = parentUIState.entity;
            }
            if ((i & 4) != 0) {
                z = parentUIState.questionnaireFormOpened;
            }
            return parentUIState.copy(portfolioApplicationEntity, lifeInsuranceEntity, z);
        }

        /* renamed from: component1, reason: from getter */
        public final PortfolioApplicationEntity getPortfolioApplication() {
            return this.portfolioApplication;
        }

        /* renamed from: component2, reason: from getter */
        public final LifeInsuranceEntity getEntity() {
            return this.entity;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getQuestionnaireFormOpened() {
            return this.questionnaireFormOpened;
        }

        public final ParentUIState copy(PortfolioApplicationEntity portfolioApplication, LifeInsuranceEntity entity, boolean questionnaireFormOpened) {
            Intrinsics.checkNotNullParameter(portfolioApplication, "portfolioApplication");
            return new ParentUIState(portfolioApplication, entity, questionnaireFormOpened);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParentUIState)) {
                return false;
            }
            ParentUIState parentUIState = (ParentUIState) other;
            return Intrinsics.areEqual(this.portfolioApplication, parentUIState.portfolioApplication) && Intrinsics.areEqual(this.entity, parentUIState.entity) && this.questionnaireFormOpened == parentUIState.questionnaireFormOpened;
        }

        public int hashCode() {
            int hashCode = this.portfolioApplication.hashCode() * 31;
            LifeInsuranceEntity lifeInsuranceEntity = this.entity;
            return ((hashCode + (lifeInsuranceEntity == null ? 0 : lifeInsuranceEntity.hashCode())) * 31) + Boolean.hashCode(this.questionnaireFormOpened);
        }

        public String toString() {
            return "ParentUIState(portfolioApplication=" + this.portfolioApplication + ", entity=" + this.entity + ", questionnaireFormOpened=" + this.questionnaireFormOpened + ")";
        }

        public ParentUIState(PortfolioApplicationEntity portfolioApplication, LifeInsuranceEntity lifeInsuranceEntity, boolean z) {
            Intrinsics.checkNotNullParameter(portfolioApplication, "portfolioApplication");
            this.portfolioApplication = portfolioApplication;
            this.entity = lifeInsuranceEntity;
            this.questionnaireFormOpened = z;
        }

        public final LifeInsuranceEntity getEntity() {
            return this.entity;
        }

        public final PortfolioApplicationEntity getPortfolioApplication() {
            return this.portfolioApplication;
        }

        public final boolean getQuestionnaireFormOpened() {
            return this.questionnaireFormOpened;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LifeInsurancePortfolioApplicationViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u00020\u0005*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0007R\u001e\u0010\b\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$Companion;", "", "<init>", "()V", "isNotExpired", "", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity;", "(Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity;)Z", "amlRequired", "", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity;", "getAmlRequired", "(Ljava/util/List;)Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isNotExpired(IdentificationDocumentEntity identificationDocumentEntity) {
            IdentificationDocumentEntity.Details details = identificationDocumentEntity.getDetails();
            Date parseDate = read.parseDate(details != null ? details.getExpirationDate() : null);
            return parseDate != null && MfTimeUtil.INSTANCE.getDaysFromExpiration(parseDate) > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean getAmlRequired(List<RequiredActionEntity> list) {
            List<RequiredActionEntity> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (CollectionsKt.listOf((Object[]) new RequiredActionEntity.ClaimType[]{RequiredActionEntity.ClaimType.Required, RequiredActionEntity.ClaimType.Warning}).contains(((RequiredActionEntity) it.next()).getClaimType())) {
                    return true;
                }
            }
            return false;
        }
    }
}
