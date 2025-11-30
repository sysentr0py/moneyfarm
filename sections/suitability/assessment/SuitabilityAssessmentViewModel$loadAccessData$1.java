package com.moneyfarm.sections.suitability.assessment;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.BuildConfig;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SuitabilityAssessmentViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentViewModel$loadAccessData$1", f = "SuitabilityAssessmentViewModel.kt", i = {1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {32, 40, 42}, m = "invokeSuspend", n = {SentryBaseEvent.JsonKeys.USER, "platform", "url", "token", "payload", "expireAt", SentryBaseEvent.JsonKeys.USER, "platform", "url", "token", "payload", "expireAt"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes11.dex */
public final class SuitabilityAssessmentViewModel$loadAccessData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ SuitabilityAssessmentViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuitabilityAssessmentViewModel$loadAccessData$1(SuitabilityAssessmentViewModel suitabilityAssessmentViewModel, Continuation<? super SuitabilityAssessmentViewModel$loadAccessData$1> continuation) {
        super(2, continuation);
        this.this$0 = suitabilityAssessmentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SuitabilityAssessmentViewModel$loadAccessData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SuitabilityAssessmentViewModel$loadAccessData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ea, code lost:
    
        if (r2.emit(new com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentState.ShowWebView(r8, r9, r10, r1.longValue(), com.moneyfarm.domain.entities.BookACallContext.KEY_DASHBOARD), r14) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0124, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0122, code lost:
    
        if (r3.emit(com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentState.Error.INSTANCE, r14) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004d, code lost:
    
        if (r15 == r0) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        Datamanager datamanager;
        Datamanager datamanager2;
        Datamanager datamanager3;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        PlatformEntity platform;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userDataSource = this.this$0.userDataSource;
            this.label = 1;
            obj = userDataSource.getUser(this);
        } else {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        UserEntity userEntity = (UserEntity) ((Either) obj).getOrNull();
        String name = (userEntity == null || (platform = userEntity.getPlatform()) == null) ? null : platform.name();
        String str = BuildConfig.WEB_APP_URL + name;
        datamanager = this.this$0.dataManager;
        String accessToken = datamanager.getAccessToken();
        datamanager2 = this.this$0.dataManager;
        String accessTokenPayload = datamanager2.getAccessTokenPayload();
        datamanager3 = this.this$0.dataManager;
        Long accessTokenExpireAt = datamanager3.getAccessTokenExpireAt();
        Long boxLong = accessTokenExpireAt != null ? Boxing.boxLong(accessTokenExpireAt.longValue() / 1000) : null;
        if (name == null || accessToken == null || accessTokenPayload == null || boxLong == null) {
            mutableStateFlow = this.this$0._state;
            this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
            this.L$1 = SpillingKt.nullOutSpilledVariable(name);
            this.L$2 = SpillingKt.nullOutSpilledVariable(str);
            this.L$3 = SpillingKt.nullOutSpilledVariable(accessToken);
            this.L$4 = SpillingKt.nullOutSpilledVariable(accessTokenPayload);
            this.L$5 = SpillingKt.nullOutSpilledVariable(boxLong);
            this.label = 3;
        } else {
            mutableStateFlow2 = this.this$0._state;
            this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
            this.L$1 = SpillingKt.nullOutSpilledVariable(name);
            this.L$2 = SpillingKt.nullOutSpilledVariable(str);
            this.L$3 = SpillingKt.nullOutSpilledVariable(accessToken);
            this.L$4 = SpillingKt.nullOutSpilledVariable(accessTokenPayload);
            this.L$5 = SpillingKt.nullOutSpilledVariable(boxLong);
            this.label = 2;
        }
    }
}
