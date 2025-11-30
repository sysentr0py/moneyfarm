package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.result.Credentials;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.service.MfLoginManager;
import com.moneyfarm.data.utils.ApiResult;
import java.util.List;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NetworkInterceptors.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/data/utils/ApiResult;", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.NetworkInterceptors$createAuthInterceptor$1$1", f = "NetworkInterceptors.kt", i = {0}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, m = "invokeSuspend", n = {"refreshToken"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class NetworkInterceptors$createAuthInterceptor$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ApiResult<? extends List<? extends Auth0Authenticator>>>, Object> {
    final /* synthetic */ MfLoginManager $authManager;
    final /* synthetic */ RefreshTokenRepository $refreshTokenRepository;
    Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkInterceptors$createAuthInterceptor$1$1(MfLoginManager mfLoginManager, RefreshTokenRepository refreshTokenRepository, Continuation<? super NetworkInterceptors$createAuthInterceptor$1$1> continuation) {
        super(2, continuation);
        this.$authManager = mfLoginManager;
        this.$refreshTokenRepository = refreshTokenRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkInterceptors$createAuthInterceptor$1$1(this.$authManager, this.$refreshTokenRepository, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super ApiResult<? extends List<? extends Auth0Authenticator>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super ApiResult<? extends List<Auth0Authenticator>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        return ((NetworkInterceptors$createAuthInterceptor$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String refreshToken;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Credentials authToken = this.$authManager.getAuthToken();
        if ((authToken == null || (refreshToken = authToken.getRefreshToken()) == null) && (refreshToken = this.$refreshTokenRepository.getRefreshToken()) == null) {
            refreshToken = "";
        }
        this.L$0 = SpillingKt.nullOutSpilledVariable(refreshToken);
        this.label = 1;
        Object refreshToken2 = this.$authManager.refreshToken(refreshToken, this);
        return refreshToken2 == coroutine_suspended ? coroutine_suspended : refreshToken2;
    }
}
