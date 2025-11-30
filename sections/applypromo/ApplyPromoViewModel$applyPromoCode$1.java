package com.moneyfarm.sections.applypromo;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.promotions.ApplyPromoResponseEntity;
import com.moneyfarm.domain.repository.PromotionsRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.applypromo.ApplyPromoViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.models.UiModelCta;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ApplyPromoViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.applypromo.ApplyPromoViewModel$applyPromoCode$1", f = "ApplyPromoViewModel.kt", i = {2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {41, 43, 46, 62}, m = "invokeSuspend", n = {"this_$iv", "it$iv", g.h, "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-ApplyPromoViewModel$applyPromoCode$1$1", "this_$iv", "it$iv", g.h, "$i$f$onLeft", "$i$a$-also-Either$onLeft$1$iv", "$i$a$-onLeft-ApplyPromoViewModel$applyPromoCode$1$2"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$2", "L$3", "I$0", "I$1", "I$2"})
/* loaded from: classes10.dex */
public final class ApplyPromoViewModel$applyPromoCode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ ApplyPromoViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplyPromoViewModel$applyPromoCode$1(ApplyPromoViewModel applyPromoViewModel, Continuation<? super ApplyPromoViewModel$applyPromoCode$1> continuation) {
        super(2, continuation);
        this.this$0 = applyPromoViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ApplyPromoViewModel$applyPromoCode$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ApplyPromoViewModel$applyPromoCode$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x01b1, code lost:
    
        if (r3.emit(r8, r16) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x01b3, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x010c, code lost:
    
        if (r5.emit(r8, r16) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
    
        if (r2 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        if (r2.emit(com.moneyfarm.sections.applypromo.ApplyPromoViewModel.UiState.Loading.INSTANCE, r16) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0118  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        PromotionsRepository promotionsRepository;
        String str;
        Object postPromotionsApplyCode;
        Either either;
        Trackers trackers;
        String str2;
        MutableStateFlow mutableStateFlow2;
        Trackers trackers2;
        String str3;
        MutableStateFlow mutableStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._applyPromoFlow;
            this.label = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    postPromotionsApplyCode = obj;
                    either = (Either) postPromotionsApplyCode;
                    ApplyPromoViewModel applyPromoViewModel = this.this$0;
                    if (either.isRight()) {
                        ApplyPromoResponseEntity applyPromoResponseEntity = (ApplyPromoResponseEntity) ((Either.Right) either).getValue();
                        trackers = applyPromoViewModel.trackers;
                        str2 = applyPromoViewModel.promoCode;
                        trackers.trackEvent(new TrackableEvent.ApplyPromoCodeSuccess(str2));
                        mutableStateFlow2 = applyPromoViewModel._applyPromoFlow;
                        ApplyPromoViewModel.UiState.Result result = new ApplyPromoViewModel.UiState.Result(R.raw.ic_animated_confirmation, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13041getApplyPromoSuccessTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13040getApplyPromoSuccessDescriptionJxLJQgU(), new MfSParam[0]), new UiModelCta(ButtonSimple.Style.Primary.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13036getApplyPromoCtaPrimaryJxLJQgU(), new MfSParam[0]), ApplyPromoViewModel.ApplyPromoAction.Close.INSTANCE), null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$1 = either;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(applyPromoResponseEntity);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.label = 3;
                    }
                    ApplyPromoViewModel applyPromoViewModel2 = this.this$0;
                    if (either.isLeft()) {
                    }
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                either = (Either) this.L$1;
                ResultKt.throwOnFailure(obj);
                ApplyPromoViewModel applyPromoViewModel22 = this.this$0;
                if (either.isLeft()) {
                    MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
                    trackers2 = applyPromoViewModel22.trackers;
                    str3 = applyPromoViewModel22.promoCode;
                    trackers2.trackEvent(new TrackableEvent.ApplyPromoCodeFailure(str3));
                    mutableStateFlow3 = applyPromoViewModel22._applyPromoFlow;
                    ApplyPromoViewModel.UiState.Result result2 = new ApplyPromoViewModel.UiState.Result(R.raw.ic_animated_error, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13039getApplyPromoFailureTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13038getApplyPromoFailureDescriptionJxLJQgU(), new MfSParam[0]), new UiModelCta(ButtonSimple.Style.Primary.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13036getApplyPromoCtaPrimaryJxLJQgU(), new MfSParam[0]), ApplyPromoViewModel.ApplyPromoAction.Close.INSTANCE), new UiModelCta(ButtonSimple.Style.Secondary.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13037getApplyPromoCtaSecondaryJxLJQgU(), new MfSParam[0]), ApplyPromoViewModel.ApplyPromoAction.ContactUs.INSTANCE));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$1 = either;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.label = 4;
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        promotionsRepository = this.this$0.promotionsRepository;
        str = this.this$0.promoCode;
        this.label = 2;
        postPromotionsApplyCode = promotionsRepository.postPromotionsApplyCode(str, this);
    }
}
