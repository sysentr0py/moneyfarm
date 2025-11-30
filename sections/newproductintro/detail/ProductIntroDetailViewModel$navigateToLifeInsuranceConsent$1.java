package com.moneyfarm.sections.newproductintro.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel;
import com.onfido.android.sdk.capture.ui.OnfidoActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$navigateToLifeInsuranceConsent$1", f = "ProductIntroDetailViewModel.kt", i = {}, l = {OnfidoActivity.RESULT_EXIT_TOKEN_EXPIRED}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductIntroDetailViewModel$navigateToLifeInsuranceConsent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ProductIntroDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailViewModel$navigateToLifeInsuranceConsent$1(ProductIntroDetailViewModel productIntroDetailViewModel, Continuation<? super ProductIntroDetailViewModel$navigateToLifeInsuranceConsent$1> continuation) {
        super(2, continuation);
        this.this$0 = productIntroDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductIntroDetailViewModel$navigateToLifeInsuranceConsent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductIntroDetailViewModel$navigateToLifeInsuranceConsent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mLoadingFlow;
        Trackers trackers;
        LifeInsuranceRepository lifeInsuranceRepository;
        NavigationFlow navigationFlow;
        MutableStateFlow mLoadingFlow2;
        Object value;
        ProductIntroDetailViewModel.Companion companion;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mLoadingFlow = this.this$0.getMLoadingFlow();
            if (mLoadingFlow.compareAndSet(Boxing.boxBoolean(false), Boxing.boxBoolean(true))) {
                trackers = this.this$0.trackers;
                trackers.trackEvent(new TrackableEvent.InsuranceSubmissionStarted());
                lifeInsuranceRepository = this.this$0.lifeInsuranceRepository;
                this.label = 1;
                obj = lifeInsuranceRepository.getLifeInsuranceLegalRequirements(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LifeInsuranceLegalRequirementsEntity lifeInsuranceLegalRequirementsEntity = (LifeInsuranceLegalRequirementsEntity) ((Either) obj).getOrNull();
        if (lifeInsuranceLegalRequirementsEntity != null) {
            companion = ProductIntroDetailViewModel.Companion;
            if (companion.getRequiredConsentsGranted(lifeInsuranceLegalRequirementsEntity)) {
                this.this$0.createPortfolio(ProductIntroType.LIFE_INSURANCE);
                mLoadingFlow2 = this.this$0.getMLoadingFlow();
                do {
                    value = mLoadingFlow2.getValue();
                    ((Boolean) value).booleanValue();
                } while (!mLoadingFlow2.compareAndSet(value, Boxing.boxBoolean(false)));
                return Unit.INSTANCE;
            }
        }
        navigationFlow = this.this$0.getNavigationFlow();
        NavigationFlow.goToRoute$default(navigationFlow, new ProductIntroRoute.LifeInsuranceConsent(lifeInsuranceLegalRequirementsEntity != null ? Boxing.boxBoolean(lifeInsuranceLegalRequirementsEntity.getDigitalSellingAgreement()) : null, lifeInsuranceLegalRequirementsEntity != null ? Boxing.boxBoolean(lifeInsuranceLegalRequirementsEntity.getDocumentationTransmissionAgreement()) : null, lifeInsuranceLegalRequirementsEntity == null), null, 2, null);
        mLoadingFlow2 = this.this$0.getMLoadingFlow();
        do {
            value = mLoadingFlow2.getValue();
            ((Boolean) value).booleanValue();
        } while (!mLoadingFlow2.compareAndSet(value, Boxing.boxBoolean(false)));
        return Unit.INSTANCE;
    }
}
